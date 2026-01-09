package dungeon_manager.back.dto;

public record GameEndDTO(
        boolean ended,
        boolean win,
        int stars
) {}
