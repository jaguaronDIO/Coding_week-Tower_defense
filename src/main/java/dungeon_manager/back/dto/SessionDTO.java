package dungeon_manager.back.dto;

public record SessionDTO(
        int level,
        int currentLevel,
        int[] stars
) {}
