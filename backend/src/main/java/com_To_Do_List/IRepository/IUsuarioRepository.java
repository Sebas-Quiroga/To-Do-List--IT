package com_To_Do_List.IRepository;

import com_To_Do_List.DTO.IUsuarioDto;
import com_To_Do_List.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario, Long> {

    @Query(value = "SELECT * FROM usuario WHERE email = :email AND password = :password ",nativeQuery = true)
    Optional<IUsuarioDto> getValidar(String email, String password);
}