package cl.nohayexcusa.backend.controller;

import cl.nohayexcusa.backend.dto.CheckoutRequest;
import cl.nohayexcusa.backend.model.Boleta;
import cl.nohayexcusa.backend.service.BoletaService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/boletas")
@Api(value = "Gestión de Ventas")
public class BoletaController {

    @Autowired
    private BoletaService boletaService;

    @PostMapping
    @ApiOperation(value = "Generar una nueva boleta (Compra)")
    public ResponseEntity<Boleta> crearBoleta(@RequestBody CheckoutRequest request) {
        Boleta nuevaBoleta = boletaService.generarBoleta(request);
        return ResponseEntity.ok(nuevaBoleta);
    }

    @GetMapping
    @ApiOperation(value = "Listar todas las boletas (Para Vendedor)")
    public ResponseEntity<List<Boleta>> listarBoletas() {
        return ResponseEntity.ok(boletaService.obtenerTodas());
    }
}