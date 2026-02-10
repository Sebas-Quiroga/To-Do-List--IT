
package com_To_Do_List.Entity;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
@Data

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;
    private String nacionalidad;
    private Date fechanacimiento;
    private String email;
    private String password;


}
