package com_To_Do_List.Service;


import com_To_Do_List.Entity.Notas;
import com_To_Do_List.IRepository.INotasRepository;
import com_To_Do_List.IService.INotasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotasService implements INotasService {

    //Conectar con los datos - IRepository
    // Inyección de dependencia
    @Autowired
    private INotasRepository repository;


    @Override
    public List<Notas> findAll() {
       return repository.findAll();
    }

    @Override
    public Optional<Notas> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Notas save(Notas notas) {
        return repository.save(notas);
    }

    @Override
    public void update(Notas notas, Long id) {
        //Obtener el objeto notas y el id
        //Verificar con el id, si exiten los datos
        Optional<Notas> ps = repository.findById(id);

        //Cargar nuevo objeto
        if (!ps.isEmpty()){
            Notas notasUpdate = ps.get();
            notasUpdate.setTitulo(notas.getTitulo());
            notasUpdate.setDescripcion(notas.getDescripcion());
            notasUpdate.setCompletado(notas.getCompletado());

            //Actualizar el objeto notas
            repository.save(notasUpdate);
        }else{
            System.out.println("No existe el notas");
        }
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
