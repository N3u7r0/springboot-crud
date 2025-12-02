package com.crud.task.repository;

import com.crud.task.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository   //le digo que es un repositorio ( es el q se comunica con la db)


public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

    // Es una interfaz xq  hereda los crud de jpa {findAll(), findById(),etc}

    // JpaRepository<TaskEntity, Long>:
    //   - TaskEntity: indica "modelo/tabla" sobre la que trabaja
    //   - Long: indica el tipo de dato de laprimary key

    // Si necesito otra consulta personalizada la codeo aca ej: List<TaskEntity> findByCompleta(Boolean completa);

}

//conclusion; repository es el paso 2, porque es el q tiene los crud de jpa para aceder a la tabla.
