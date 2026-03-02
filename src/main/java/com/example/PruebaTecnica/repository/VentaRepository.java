package com.example.PruebaTecnica.repository;

import com.example.PruebaTecnica.model.Producto;
import com.example.PruebaTecnica.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}
