package com.example.NutreAppBack2.validations.mercadeo;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.repositories.mercadeo.ICuentaFidelizacionRepositorio;

@Component
public class CuentaFidelizacionValidacion {

    @Autowired
    private ICuentaFidelizacionRepositorio cuentaRepositorio;

    public void validarPuntosAcumulados(Integer puntosAcumulados) {
        if (puntosAcumulados == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Los puntos acumulados son obligatorios");
        }
        if (puntosAcumulados < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Los puntos acumulados no pueden ser negativos");
        }
    }

    public void validarFechaAfiliacion(LocalDate fechaAfiliacion) {
        if (fechaAfiliacion == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de afiliación es obligatoria");
        }
        if (fechaAfiliacion.isAfter(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de afiliación no puede ser futura");
        }
    }

    public void validarUsuarioSinCuenta(UUID idUsuario) {
        if (idUsuario == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El id del usuario es obligatorio");
        }
        if (cuentaRepositorio.existsByIdUsuario(idUsuario)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El usuario ya tiene una cuenta de fidelización");
        }
    }
}