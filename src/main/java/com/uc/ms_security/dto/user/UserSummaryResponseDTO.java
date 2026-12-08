package com.uc.ms_security.dto.user;

// Datos públicos de un usuario para el chat de ms_sports (HU-GH-01).
// photo es null cuando el usuario no tiene perfil o no tiene foto.
public record UserSummaryResponseDTO(
        Long id,
        String name,
        String email,
        Boolean active,
        String photo
) {
}
