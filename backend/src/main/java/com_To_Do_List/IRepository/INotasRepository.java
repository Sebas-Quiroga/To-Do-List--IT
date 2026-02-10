package com_To_Do_List.IRepository;

import com_To_Do_List.Entity.Notas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface INotasRepository extends JpaRepository<Notas, Long> {

}
