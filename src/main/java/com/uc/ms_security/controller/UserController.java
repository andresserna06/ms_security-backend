package com.uc.ms_security.controller;

import com.uc.ms_security.dto.user.CreateUserDTO;
import com.uc.ms_security.dto.user.UpdateUserDTO;
import com.uc.ms_security.dto.user.UserDetailResponseDTO;
import com.uc.ms_security.dto.user.UserResponseDTO;
import com.uc.ms_security.dto.user.UserRolesResponseDTO;
import com.uc.ms_security.dto.user.UserSelectorResponseDTO;
import com.uc.ms_security.dto.user.UserSessionsResponseDTO;
import com.uc.ms_security.dto.user.UserSummaryResponseDTO;
import com.uc.ms_security.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO create(@Valid @RequestBody CreateUserDTO dto) {
        return userService.create(dto);
    }

    @GetMapping
    public List<UserDetailResponseDTO> findAll() {
        return userService.findAll();
    }

    @GetMapping("/selector")
    public List<UserSelectorResponseDTO> findAllForSelector() {
        return userService.findAllForSelector();
    }

    // Usado por el chat de ms_sports para encontrar al destinatario por su correo.
    @GetMapping("/by-email")
    public UserSummaryResponseDTO findSummaryByEmail(
            @RequestParam(required = false) String email) {
        return userService.findSummaryByEmail(email);
    }

    // Usado por el chat de ms_sports para mostrar el nombre actualizado de los participantes.
    // Ejemplo: GET /api/users/summaries?ids=1,2,3
    @GetMapping("/summaries")
    public List<UserSummaryResponseDTO> findSummariesByIds(
            @RequestParam(required = false) List<Long> ids) {
        return userService.findSummariesByIds(ids);
    }

    @GetMapping("/{id}")
    public UserResponseDTO findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @GetMapping("/{id}/detail")
    public UserDetailResponseDTO findByIdAndProfile(@PathVariable Long id) {
        return userService.findByIdWithProfile(id);
    }

    @GetMapping("/{id}/detail-with-sessions")
    public UserSessionsResponseDTO findByIdAndSessions(@PathVariable Long id) {
        return userService.findByIdAndSessions(id);
    }

    @GetMapping("/{id}/detail-with-roles")
    public UserRolesResponseDTO findByIdAndRoles(
            @PathVariable Long id) {

        return userService.findByIdAndRoles(id);
    }

    @PutMapping("/{id}")
    public UserResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserDTO dto) {
        return userService.update(id, dto);
    }

    @PatchMapping("/{id}/deactivate")
    public UserResponseDTO deactivate(@PathVariable Long id) {
        return userService.deactivate(id);
    }

    @PatchMapping("/{id}/activate")
    public UserResponseDTO activate(@PathVariable Long id) {
        return userService.activate(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
