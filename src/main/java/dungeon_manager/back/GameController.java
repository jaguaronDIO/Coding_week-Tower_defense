package dungeon_manager.back;

import dungeon_manager.back.dto.BuyRequest;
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
    private final String[][] grid = new String[Global.mapNblines][Global.mapNbCol]; // null, "WALL", "TURRET", etc.


    public GameController() {
        // Initialize grid with nulls
        GameFactory gameFactory = new GameFactoryLevel1();
        game = gameFactory.createGame();
        for (int y = 0; y < Global.mapNblines; y++) {
            for (int x = 0; x < Global.mapNbCol; x++) {
                grid[y][x] = null;
            }
        }
    }

    @GetMapping("/Global")
    public int[] getGlobal(){
        return new int[]{Global.mapNblines, Global.mapNbCol, Global.CaseHeight,Global.CaseWidth};
    }

    @GetMapping("/grid")
    public String[][] getGrid() {
        return grid; // Spring auto-converts 2D array to JSON
    }

    // Place an element on the grid
    @PostMapping("/grid/place")
    public Map<String, Object> placeCell(@RequestBody Map<String, Object> body) {
        try {
            int x = (Integer) body.get("x");
            int y = (Integer) body.get("y");
            String type = (String) body.get("type"); // "WALL", "TURRET", "TRAP"

            if (x < 0 || x >= Global.mapNbCol || y < 0 || y >= Global.mapNblines) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid coordinates");
            }

            grid[y][x] = type;

            Map<String, Object> response = new HashMap<>();
            response.put("x", x);
            response.put("y", y);
            response.put("type", type);
            response.put("success", true);
            return response;

        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request body");
        }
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
