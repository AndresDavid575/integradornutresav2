package com.example.NutreAppBack2.controllers.mercadeo;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.models.mercadeo.CuentaFidelizacion;
import com.example.NutreAppBack2.models.mercadeo.helpers.NivelFidelizacion;
import com.example.NutreAppBack2.services.mercadeo.CuentaFidelizacionServicio;

@RestController
@RequestMapping("/api/cuentas-fidelizacion")
public class CuentaFidelizacionControlador {

    @Autowired
    private CuentaFidelizacionServicio cuentaServicio;

    // POST -> 201
    @PostMapping
    public ResponseEntity<CuentaFidelizacion> crear(@RequestBody CuentaFidelizacion datos) {
        CuentaFidelizacion creada = cuentaServicio.guardar(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // GET lista -> 200
    @GetMapping
    public ResponseEntity<List<CuentaFidelizacion>> listar() {
        return ResponseEntity.ok(cuentaServicio.buscarTodos());
    }

    // GET por id -> 200 (404 lo lanza el servicio)
    @GetMapping("/{id}")
    public ResponseEntity<CuentaFidelizacion> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(cuentaServicio.buscarPorId(id));
    }

    // PUT -> 200
    @PutMapping("/{id}")
    public ResponseEntity<CuentaFidelizacion> modificar(@PathVariable UUID id,
            @RequestBody CuentaFidelizacion datos) {
        return ResponseEntity.ok(cuentaServicio.modificar(id, datos));
    }

    // DELETE -> 204
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        cuentaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // GET /buscar/usuario?idUsuario=... -> 200
    @GetMapping("/buscar/usuario")
    public ResponseEntity<CuentaFidelizacion> buscarPorUsuario(@RequestParam UUID idUsuario) {
        Optional<CuentaFidelizacion> cuenta = cuentaServicio.buscarPorIdUsuario(idUsuario);
        return ResponseEntity.ok(cuenta.orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "El usuario no tiene cuenta de fidelización")));
    }

    // GET /buscar/nivel?nivel=... -> 200
    @GetMapping("/buscar/nivel")
    public ResponseEntity<List<CuentaFidelizacion>> buscarPorNivel(@RequestParam NivelFidelizacion nivel) {
        return ResponseEntity.ok(cuentaServicio.buscarPorNivel(nivel));
    }

    // GET /buscar/puntos-acumulados?puntos=... -> 200
    @GetMapping("/buscar/puntos-acumulados")
    public ResponseEntity<List<CuentaFidelizacion>> buscarPorPuntos(@RequestParam Integer puntos) {
        return ResponseEntity.ok(cuentaServicio.buscarPorPuntosAcumuladosGreaterThanEqual(puntos));
    }
}