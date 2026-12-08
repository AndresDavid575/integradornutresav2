package com.example.NutreAppBack2.services.mercadeo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.models.mercadeo.CuentaFidelizacion;
import com.example.NutreAppBack2.models.mercadeo.helpers.NivelFidelizacion;
import com.example.NutreAppBack2.repositories.mercadeo.ICuentaFidelizacionRepositorio;
import com.example.NutreAppBack2.validations.mercadeo.CuentaFidelizacionValidacion;

@Service
public class CuentaFidelizacionServicio {

    @Autowired
    private ICuentaFidelizacionRepositorio cuentaRepositorio;

    @Autowired
    private CuentaFidelizacionValidacion cuentaValidacion;

    // Valida las 3 reglas y guarda
    public CuentaFidelizacion guardar(CuentaFidelizacion datos) {
        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Los datos de la cuenta son obligatorios");
        }
        cuentaValidacion.validarPuntosAcumulados(datos.getPuntosAcumulados());
        cuentaValidacion.validarFechaAfiliacion(datos.getFechaAfiliacion());
        cuentaValidacion.validarUsuarioSinCuenta(datos.getIdUsuario());
        return cuentaRepositorio.save(datos);
    }

    // Lo devuelve o lanza 404
    public CuentaFidelizacion buscarPorId(UUID id) {
        return cuentaRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe una cuenta de fidelización con ese id"));
    }

    public List<CuentaFidelizacion> buscarTodos() {
        return cuentaRepositorio.findAll();
    }

    // 1) busca (404), 2) valida y cambia solo lo permitido, 3) guarda
    public CuentaFidelizacion modificar(UUID id, CuentaFidelizacion datos) {
        CuentaFidelizacion existente = buscarPorId(id);

        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Los datos de la cuenta son obligatorios");
        }
        cuentaValidacion.validarPuntosAcumulados(datos.getPuntosAcumulados());
        cuentaValidacion.validarFechaAfiliacion(datos.getFechaAfiliacion());

        // Nunca se cambia el id ni el idUsuario
        existente.setPuntosAcumulados(datos.getPuntosAcumulados());
        existente.setNivel(datos.getNivel());
        existente.setFechaAfiliacion(datos.getFechaAfiliacion());

        return cuentaRepositorio.save(existente);
    }

    // 404 si no existe; si existe, lo borra
    public boolean eliminar(UUID id) {
        if (!cuentaRepositorio.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "No existe una cuenta de fidelización con ese id");
        }
        cuentaRepositorio.deleteById(id);
        return true;
    }

    // Una por cada consulta del repositorio
    public Optional<CuentaFidelizacion> buscarPorIdUsuario(UUID idUsuario) {
        return cuentaRepositorio.findByIdUsuario(idUsuario);
    }

    public List<CuentaFidelizacion> buscarPorNivel(NivelFidelizacion nivel) {
        return cuentaRepositorio.findByNivel(nivel);
    }

    public List<CuentaFidelizacion> buscarPorPuntosAcumuladosGreaterThanEqual(Integer puntos) {
        return cuentaRepositorio.findByPuntosAcumuladosGreaterThanEqual(puntos);
    }
}