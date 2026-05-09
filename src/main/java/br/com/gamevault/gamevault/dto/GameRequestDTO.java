package br.com.gamevault.gamevault.dto;

public record GameRequestDTO(
        String title,
        String genre,
        String platform,
        Integer releaseYear,
        String developerName
) {}