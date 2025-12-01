package cl.nohayexcusa.backend.controller;

import cl.nohayexcusa.backend.model.User;
import cl.nohayexcusa.backend.repository.UserRepository;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/users")
@Api(value = "Gestión de Usuarios (Admin)")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    @ApiOperation(value = "Listar todos los usuarios registrados")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
}