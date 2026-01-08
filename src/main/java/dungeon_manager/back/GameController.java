package dungeon_manager.back;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class GameController {

    // Simple in-memory game state (one user for now)
    private static final int GRID_LENGTH = 10;
    private static final int GRID_WIDTH = 22;
    private final String[][] grid = new String[GRID_LENGTH][GRID_WIDTH]; // null, "WALL", "TURRET", etc.

    public GameController() {
        // Initialize grid with nulls
        for (int y = 0; y < GRID_LENGTH; y++) {
            for (int x = 0; x < GRID_WIDTH; x++) {
                grid[y][x] = null;
            }
        }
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

            if (x < 0 || x >= GRID_WIDTH || y < 0 || y >= GRID_LENGTH) {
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
