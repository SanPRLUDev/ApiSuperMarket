package com.example.PruebaTecnica.repository;

import com.example.PruebaTecnica.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
