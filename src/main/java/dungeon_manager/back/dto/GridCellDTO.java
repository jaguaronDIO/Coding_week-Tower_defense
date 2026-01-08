package dungeon_manager.back.dto;

public record GridCellDTO(
        int x,
        int y,
        String type // "EMPTY", "WALL", "TURRET", "TRAP"
) {}