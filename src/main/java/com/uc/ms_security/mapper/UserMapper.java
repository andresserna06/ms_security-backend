package com.uc.ms_security.mapper;

import com.uc.ms_security.dto.user.CreateUserDTO;
import com.uc.ms_security.dto.user.UpdateUserDTO;
import com.uc.ms_security.dto.user.UserDetailResponseDTO;
import com.uc.ms_security.dto.user.UserResponseDTO;
import com.uc.ms_security.dto.user.UserRolesResponseDTO;
import com.uc.ms_security.dto.user.UserSummaryResponseDTO;
import com.uc.ms_security.dto.user.UserSessionsResponseDTO;
import com.uc.ms_security.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ProfileMapper profileMapper;
    private final SessionMapper sessionMapper;
    private final UserRoleMapper userRoleMapper;

    // Resumen público de un usuario (id, nombre, correo, activo y foto del perfil),
    // sin contraseña ni otras relaciones. Requiere el perfil cargado (@EntityGraph).
    public UserSummaryResponseDTO toSummaryResponseDTO(User user) {
        return new UserSummaryResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getActive(),
                user.getProfile() != null ? user.getProfile().getPhoto() : null);
    }

    public User toEntity(CreateUserDTO dto, String encodedPassword) {
        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(encodedPassword);
        user.setActive(true);

        return user;
    }

    public void updateBasicData(UpdateUserDTO dto, User user) {
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        if (dto.getActive() != null) {
            user.setActive(dto.getActive());
        }
    }

    public UserResponseDTO toResponseDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getActive()
        );
    }

    public UserDetailResponseDTO toDetailResponseDTO(User user) {
        return new UserDetailResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getActive(),
                profileMapper.toResponseDTO(user.getProfile())
        );
    }

    public List<UserDetailResponseDTO> toDetailResponseDTOList(List<User> users) {
        return users.stream()
                .map(this::toDetailResponseDTO)
                .toList();
    }

    // Mapeo para obtener usuario con sus sessiones 
    public UserSessionsResponseDTO toSessionsResponseDTO(User user) {
        return new UserSessionsResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getActive(),
                sessionMapper.toResponseDTOList(user.getSessions()) // Aca se genera un join de usuario con Sessions
        );
    }

    public List<UserResponseDTO> toResponseDTOList(List<User> users) {
        return users.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // Se esta creando un nuevo metodo - Va a haber un enpoint donde quiero ver los roles del usuario - Al usuario se le carga una lista de roles
    public UserRolesResponseDTO toRolesResponseDTO(
            User user) {

        return new UserRolesResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getActive(),
                userRoleMapper.toResponseDTOList(
                        user.getUserRoles()
                )
        );
    }
}
