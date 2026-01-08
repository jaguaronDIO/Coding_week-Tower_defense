package dungeon_manager.back;

import dungeon_manager.back.dto.BuyRequest;
import dungeon_manager.back.dto.GridCellDTO;
import dungeon_manager.back.dto.PosableDTO;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.gameFactory.GameFactory;
import dungeon_manager.gameFactory.GameFactoryLevel1;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class GameController {
    private Game game;

    public GameController() {
        // Initialize grid with nulls
        GameFactory gameFactory = new GameFactoryLevel1();
        game = gameFactory.createGame();
    }

    @GetMapping("/Global")
    public int[] getGlobal(){
        return new int[]{Global.mapNblines, Global.mapNbCol, Global.CaseHeight,Global.CaseWidth};
    }

    @GetMapping("/grid")
    public GridCellDTO[][] getGrid() {

        int rows = Global.mapNblines;
        int cols = Global.mapNbCol;

        GridCellDTO[][] grid = new GridCellDTO[rows][cols];

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {

                Posable pos = game.getMap().getCase(y, x).getPos();

                String type = (pos == null)
                        ? "EMPTY"
                        : pos.getClass().getSimpleName().toUpperCase();

                grid[y][x] = new GridCellDTO(x, y, type);
            }
        }

        return grid;
    }

    @GetMapping("/shop/{x}/{y}")
    public List<PosableDTO> getShop(@PathVariable int x, @PathVariable int y) {
        return game.getCaseShop(x, y).stream()
                .map(p -> new PosableDTO(
                        p.getClass().getSimpleName(), // ID
                        p.getName(),
                        p.getValue(),
                        p.getLevel(),
                        p.getMaxLevel()
                ))
                .toList();
    }

    @PostMapping("/shop/buy")
    public void buy(@RequestBody BuyRequest req) {

        // find prototype in shop
        Posable prototype = game.getCaseShop(req.x(), req.y())
                .stream()
                .filter(p -> p.getClass().getSimpleName().equals(req.type()))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Invalid posable type"
                ));

        game.Purchase(req.x(), req.y(), prototype);
    }




    // Test endpoint
    @GetMapping("/testGet")
    public String testGet() {
        return "Coucou";
    }

    @PostMapping("/testPost")
    public String testPost(@RequestBody String req) {
        if (req.equals("Tada !")) {
            return "Wow !";
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }
}
