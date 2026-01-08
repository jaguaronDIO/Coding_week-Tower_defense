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

    @GetMapping("/testGet")
    public String testGet() {
        return "Coucou";
    }

    @PostMapping("/testPost")
    public String testPost(@RequestBody String req) {
        if (req.equals("Tada !")){
            return "Wow !";
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }
}
