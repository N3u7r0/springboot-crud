package com.crud.task.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity                     //le digo que esta class es una entidad, la cual va a crear una tabla en la db
@Table(name = "Task")       //le cambio el nombre para q no se llame igual q la clase
@Getter @Setter             //genera los metodos get y set solos (no llamo a @data xq no quiero lo otro)


public class TaskEntity {
    @Id                                                         //define el id como calve unica primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)         //usa el auto_increment de sql

    private Long id;
    private String tarea;
    private Boolean completa = false;
}

//conclusion; entity es el paso 1, xq mapea la tabla.... es un model q le dice como tiene que formar la tabla