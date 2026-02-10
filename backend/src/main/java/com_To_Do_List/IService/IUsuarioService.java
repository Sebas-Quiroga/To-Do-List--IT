package com_To_Do_List.IService;

import com_To_Do_List.Entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface IUsuarioService {
    List<Usuario> findAll(); // Devuelve una lista de facturas
    Optional<Usuario> findById(Long id); // Devuelve un factura por su id
    Usuario save(Usuario usuario); // Guarda un usuario
    void update(Usuario usuario, Long id); // Actualiza un usuario
    void delete(Long id); // Elimina un factura
    boolean getValidar(String email, String password);
}
