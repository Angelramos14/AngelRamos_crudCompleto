package SystemITR.AngelRamos2A.Departamentos.Repository;

import SystemITR.AngelRamos2A.Departamentos.Entity.DepartamentosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartamentosRepository extends JpaRepository<DepartamentosEntity, Long> {
    //Método propios
    Optional<DepartamentosEntity> findByAbreviatura(String abreviatura); //Metodo personalizado para buscar por abreviatura
}
