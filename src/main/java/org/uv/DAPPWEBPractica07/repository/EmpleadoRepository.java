package org.uv.DAPPWEBPractica07.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.uv.DAPPWEBPractica07.models.Empleado;

// <>
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

}