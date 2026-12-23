
package org.example.rest_api_devoir.controller;

import org.example.rest_api_devoir.service.UserService;
import org.example.rest_api_devoir.model.User;

import org.example.rest_api_devoir.dto.UserCreateDto;
import org.example.rest_api_devoir.dto.UserUpdateDto;
import org.example.rest_api_devoir.dto.UserFullDTO;
import org.example.rest_api_devoir.dto.UserPreviewDTO;

import org.example.rest_api_devoir.mapper.UserMapper;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    // Injection par constructeur
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 1. GET /users : Liste paginée
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<User> userPage = userService.getAllUsers(page, limit);

        Page<UserPreviewDTO> dtoPage =
                userPage.map(UserMapper::toPreviewDto);

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("data", dtoPage.getContent());
        response.put("total", dtoPage.getTotalElements());
        response.put("page", page);
        response.put("limit", limit);

        return ResponseEntity.ok(response);
    }

    // 2. GET /users/{id} : Consulter un utilisateur
    @GetMapping("/{id}")
    public ResponseEntity<UserFullDTO> getUserById(
            @PathVariable String id) {

        User user = userService.getUserById(id);

        UserFullDTO userDto = UserMapper.toFullDto(user);

        return ResponseEntity.ok(userDto);
    }

    // 3. POST /users : Créer un utilisateur
    @PostMapping
    public ResponseEntity<UserFullDTO> createUser(
            @Valid @RequestBody UserCreateDto dto) {

        UserFullDTO createdUser = userService.createUser(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdUser);
    }

    // 4. PATCH /users/{id} : Modifier partiellement
    @PatchMapping("/{id}")
    public ResponseEntity<UserFullDTO> updateUser(
            @PathVariable String id,
            @Valid @RequestBody UserUpdateDto dto) {

        UserFullDTO updatedUser = userService.updateUser(id, dto);

        return ResponseEntity.ok(updatedUser);
    }


    // 5. DELETE /users/{id} : Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteUser(
            @PathVariable String id) {

        String deletedId = userService.deleteUser(id);

        Map<String, String> response = new LinkedHashMap<>();
        response.put("id", deletedId);

        return ResponseEntity.ok(response);
    }

}
