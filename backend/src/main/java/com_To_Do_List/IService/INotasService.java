package com_To_Do_List.IService;

import com_To_Do_List.Entity.Notas;

import java.util.List;
import java.util.Optional;

public interface INotasService {
    List<Notas> findAll(); // Devuelve una lista de clientes
    Optional<Notas> findById(Long id); // Devuelve un cliente por su id
    Notas save(Notas notas); // Guarda un notas
    void update(Notas notas, Long id); // Actualiza un notas
    void delete(Long id); // Elimina un cliente
}
