package com_To_Do_List.Controller;


import com_To_Do_List.Entity.Notas;
import com_To_Do_List.IService.INotasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("api/Nota")
public class NotaController {
    //Inyectar el servicio
    @Autowired
    private INotasService service;

    @GetMapping()
    public List<Notas> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Notas> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping()
    public Notas save(@RequestBody Notas notas) {
        return service.save(notas);
    }


    @PutMapping("/{id}")
    public void update(@RequestBody Notas notas, @PathVariable Long id) {
        service.update(notas, id);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
