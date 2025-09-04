package com.btg.fondos_prueba.domain.dto;

public record  ClientDto (
        String id,
        String name,
        String email,
        String phone,
        long balance,
        String preferenceNotification
) {}

