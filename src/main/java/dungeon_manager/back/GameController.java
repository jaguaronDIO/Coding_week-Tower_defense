package dungeon_manager.back;

import dungeon_manager.back.bdd.Database;
import dungeon_manager.back.bdd.LoginRequest;
import dungeon_manager.back.dto.*;
import dungeon_manager.back.posable.Objective;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.gameFactory.GameFactory;
import dungeon_manager.gameFactory.GameFactoryLevel1;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class GameController extends SQLException {

    private Game game;
    private Session session;
    private Database db;
    private int player_id;

    public GameController() throws SQLException {
        this.session = new Session();
        game = session.createGame();
        this.db = new Database();
        db.newConnection("dungeon.db");
        db.createTablePlayers();
        db.createTableGames();
//        this.player_id = -1;
    }

    // Return global info
    @GetMapping("/Global")
    public int[] getGlobal() {
        return new int[]{Global.mapNblines, Global.mapNbCol, Global.CaseHeight, Global.CaseWidth};
    }

    // Return current grid from game
    @GetMapping("/grid")
    public GridCellDTO[][] getGrid() {
        int rows = Global.mapNblines;
        int cols = Global.mapNbCol;

        GridCellDTO[][] grid = new GridCellDTO[rows][cols];

        for (int x = 0; x < rows; x++) {
            for (int y = 0; y < cols; y++) {
                Posable pos = game.getMap().getCase(x, y).getPos();
                String type = "";
                if (pos instanceof Objective) {
                    type = ((Objective) pos).getType().toUpperCase();
                }else{
                    type = (pos == null) ? "EMPTY" : pos.getClass().getSimpleName().toUpperCase();
                }
                grid[x][y] = new GridCellDTO(x, y, type);
            }
        }

        return grid;
    }

    // Return shop for a cell
    @GetMapping("/shop/{x}/{y}")
    public List<PosableDTO> getShop(@PathVariable int x, @PathVariable int y) {
        return game.getShoppy(x, y).stream()
                .map(p -> new PosableDTO(
                        p.getClass().getSimpleName(),
                        p.getName(),
                        p.getValue(),
                        p.getLevel(),
                        p.getMaxLevel()
                ))
                .toList();
    }

    // Buy item from shop
    @PostMapping("/shop/buy")
    public void buy(@RequestBody BuyRequest req) {
        Posable prototype = game.getShoppy(req.x(), req.y())
                .stream()
                .filter(p -> p.getClass().getSimpleName().equals(req.type()))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Invalid posable type"
                ));

        game.Purchase(req.x(), req.y(), prototype);
    }

    @PostMapping("/reset")
    public void reset() {
        game = session.createGame();
    }

    @GetMapping("/wave/state")
    public WaveStateDTO getWaveState() {
        return new WaveStateDTO(
                game.isInBattle(),
                game.isInWaves(),
                game.getNumWaves()
        );
    }

    @PostMapping("/wave/start")
    public void startWave() {
        game.goToWave();
    }

    @GetMapping("/heroes")
    public synchronized List<UnitDTO> getHeroes() {
        return game.getHeroes().stream()
                .map(hero -> {
                    int[] cell = hero.getPosition();
                    return new UnitDTO(
                            cell[0],
                            cell[1],
                            hero.getClass().getSimpleName().toUpperCase()
                    );
                })
                .toList();
    }

    @GetMapping("/monsters")
    public synchronized List<UnitDTO> getMonsters() {
        return game.getMonsters().stream()
                .map(monster -> {
                    int[] cell = monster.getPosition();
                    return new UnitDTO(
                            cell[0],
                            cell[1],
                            monster.getClass().getSimpleName().toUpperCase()
                    );
                })
                .toList();
    }

    @PostMapping("/updateGame")
    public synchronized void updateGame() {
        if (!(game.hasLost() || game.hasWon())){
            game.update();
        }
    }

    @GetMapping("/player/state")
    public PlayerStateDTO getPlayerState() {
        return new PlayerStateDTO(
                game.getShop().getMoney(),   // or game.getPlayer().getMoney()
                game.getPV()   // or game.getPlayer().getHealth()
        );
    }

    @PostMapping("/sell")
    public void sell(@RequestBody BuyRequest req) {
        game.Sell(req.x(), req.y());
    }

    @GetMapping("/getPrice/{x}/{y}")
    public int getPrice(@PathVariable int x, @PathVariable int y){
        if (game.getMap().getCase(x,y).getPos() != null){
            return game.getMap().getCase(x,y).getPos().sellValue();
        }
        return 0;
    }

    @GetMapping("/session")
    public SessionDTO getSession() {
        return new SessionDTO(
                session.getLevel(),
                session.getCurrentLevel(),
                session.getStars()
        );
    }

    @PostMapping("/session/select/{level}")
    public void selectLevel(@PathVariable int level) {
        session.setCurrentLevel(level);
        game = session.createGame();
    }

    @GetMapping("/game/end")
    public GameEndDTO getGameEnd() {
        if (game.hasWon()) {
            session.finish(game);
            return new GameEndDTO(true, true, game.getStar());
        }

        if (game.hasLost()) {
            session.finish(game);
            return new GameEndDTO(true, false, 0);
        }

        return new GameEndDTO(false, false, 0);
    }

    @GetMapping("/getPaths")
    public List<ArrayList<int[]>> getPaths(){

        if (game.getProtoHero() != null) {
            return game.getMovementManager().getPaths(game.getProtoHero(), game.getMap());
        } else{
            return null;
        }
    }

    @PostMapping("/upgrade/{x}/{y}")
    public void upgrade(@PathVariable int x, @PathVariable int y){
        game.upgrade(x,y);
    }

    @GetMapping("/getPlayerLvl")
    public int getPlayerLvl(){
        return session.getLevel();
    }

    @GetMapping("/GetValue/{x}/{y}")
    public int getValue(@PathVariable int x, @PathVariable int y){
        if (game.getMap().getCase(x,y).getPos() != null) {
            return game.getMap().getCase(x,y).getPos().getValue();
        }
        return 0;
    }

    @GetMapping("/canUpgrade/{x}/{y}")
    public boolean canUpgrade(@PathVariable int x, @PathVariable int y){
        if (game.getMap().getCase(x,y).getPos() != null) {
            return game.canUpgrade(x,y);
        }
        return false;
    }
    // Part bdd ---------------------------------------------------------------------------------------------------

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
            this.player_id = db.getIdPLayerFromUsername(request.getUsername());
            System.out.printf("Dans game controller %d\n", this.player_id);
            String serialized_session_filename = db.getLastSession(player_id);
            System.out.println(serialized_session_filename);
            try {
            FileInputStream file = new FileInputStream(serialized_session_filename);
            ObjectInputStream in = new ObjectInputStream(file);
            this.session = (Session) in.readObject();
            in.close();
            file.close();
            System.out.println("Session has been deserialized");

        } catch (IOException ex) {
            System.out.println("IOException is caught");
        } catch (ClassNotFoundException ex) {
            System.out.println("ClassNotFoundException is caught");
        }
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

        boolean isValid = db.addPlayer(db.getMaxIdPlayer() + 1, request.getUsername(), request.getPassword());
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

    @PostMapping("/gameFinished")
    public void gameFinished() throws Exception {
        //recup la session et la mettre en bdd serialisee
        int newSave = db.getMaxIdSession() + 1;
        String filename = String.valueOf(newSave) + ".ser";

        // Serialization
        try {
            FileOutputStream file = new FileOutputStream(filename);
            ObjectOutputStream out = new ObjectOutputStream(file);
            out.writeObject(session);
            out.close();
            file.close();
            System.out.println("Session has been serialized");
            //retirer l'ancienne si elle existe ! //BUG POSSIBLE : CRASH CAR SUPPRESSION SESSION EN COURS
            var ancient = db.getLastSessionId(this.player_id);
            db.deleteGame(ancient);
            // ajout a bdd
            System.out.println(this.player_id);
            db.addGame(newSave, filename,this.player_id);

        } catch (IOException ex) {
            System.out.println("IOException is caught");
        }
    }

}
