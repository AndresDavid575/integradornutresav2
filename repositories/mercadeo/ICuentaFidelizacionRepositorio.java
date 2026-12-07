package com.example.NutreAppBack2.repositories.mercadeo;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.NutreAppBack2.models.mercadeo.CuentaFidelizacion;
import com.example.NutreAppBack2.models.mercadeo.helpers.NivelFidelizacion;

@Repository
public interface ICuentaFidelizacionRepositorio
        extends JpaRepository<CuentaFidelizacion, UUID> {

    Optional<CuentaFidelizacion> findByIdUsuario(UUID idUsuario);

    List<CuentaFidelizacion> findByNivel(NivelFidelizacion nivel);

    List<CuentaFidelizacion> findByPuntosAcumuladosGreaterThanEqual(Integer puntos);

    boolean existsByIdUsuario(UUID idUsuario);
}
