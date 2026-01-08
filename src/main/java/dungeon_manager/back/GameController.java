package dungeon_manager.back;
import org.apache.catalina.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.*;


import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class GameController {

    @GetMapping("/levels")
    public List<Integer> getLevels() {
        return List.of(1, 2, 3, 4, 5);
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest req) {
        if ("admin".equals(req.name()) && "1234".equals(req.password())) {
            return new User(req.name(), 5);
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }
}
