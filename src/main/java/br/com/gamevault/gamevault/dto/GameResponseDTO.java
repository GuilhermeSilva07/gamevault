package br.com.gamevault.gamevault.dto;

import br.com.gamevault.gamevault.model.Game;

public record GameResponseDTO(
        Long id,
        String title,
        String genre,
        String platform,
        Integer releaseYear,
        String developerName
) {
    public static GameResponseDTO fromEntity(Game game) {
        return new GameResponseDTO(
                game.getId(),
                game.getTitle(),
                game.getGenre().getLabel(),
                game.getPlatform(),
                game.getReleaseYear(),
                game.getDeveloper().getName()
        );
    }
}