package dungeon_manager.back.dto;

public record WaveStateDTO(
        boolean inBattle,
        boolean inWaves,
        int currentWave
) {}
