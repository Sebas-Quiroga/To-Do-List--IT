package com_To_Do_List.Entity;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "libro")
public class Notas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

   private String titulo;
    private String descripcion;
    private boolean completado;

}
