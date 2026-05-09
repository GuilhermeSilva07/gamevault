package br.com.gamevault.gamevault.dto;

import br.com.gamevault.gamevault.model.Developer;

public record DeveloperResponseDTO(
        Long id,
        String name,
        String country,
        String size
) {
    public static DeveloperResponseDTO fromEntity(Developer developer) {
        return new DeveloperResponseDTO(
                developer.getId(),
                developer.getName(),
                developer.getCountry(),
                developer.getSize().getLabel()
        );
    }
}