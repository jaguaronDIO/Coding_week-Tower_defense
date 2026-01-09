package dungeon_manager.back.bdd;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DatabaseController {
    private Database db;

    public DatabaseController() throws SQLException {
        this.db = new Database();
        db.newConnection("dungeon_connexion.db");
        db.createTablePlayers();
    }

    @PostMapping("/")
    public Database initializeDatabase(){
        Database db = new Database();
        return db;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) throws Exception {

        boolean isValid = db.checkConnexionPlayer(request.getUsername(), request.getPassword());
        System.out.println(isValid);

        if (isValid) {
            return ResponseEntity.ok(Map.of(
                "success", true,
                "username", request.getUsername()
            ));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
            Map.of("message", "Identifiants incorrects")
        );
    }
    @PostMapping("/create_account")
    public ResponseEntity<?> create_account(@RequestBody LoginRequest request) throws Exception {

        boolean isValid = db.addPlayer(db.getMaxIdPlayer() + 1, request.getUsername(), request.getPassword(), "bele");
        System.out.println(isValid);

        if (isValid) {
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "username", request.getUsername()
            ));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                Map.of("message", "Identifiants incorrects")
        );
    }

    /*@PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody String rawBody) {
        System.out.println("RAW BODY = " + rawBody);
        return ResponseEntity.ok(Map.of("ok", true));
    }*/

}
