package com_To_Do_List.Service;


import com_To_Do_List.DTO.IUsuarioDto;
import com_To_Do_List.Entity.Usuario;
import com_To_Do_List.IRepository.IUsuarioRepository;
import com_To_Do_List.IService.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements IUsuarioService {

    //Conectar con los datos - IRepository
    // Inyección de dependencia
    @Autowired
    private IUsuarioRepository repository;


    @Override
    public List<Usuario> findAll() {
       return repository.findAll();
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Usuario save(Usuario usuario) {
        return repository.save(usuario);
    }

    @Override
    public void update(Usuario usuario, Long id) {
        //Obtener el objeto usuario y el id
        //Verificar con el id, si exiten los datos
        Optional<Usuario> ps = repository.findById(id);

        //Cargar nuevo objeto
        if (!ps.isEmpty()){
            Usuario usuarioUpdate = ps.get();
            usuarioUpdate.setNombre(usuario.getNombre());
            usuarioUpdate.setApellido(usuario.getApellido());
            usuarioUpdate.setNacionalidad(usuario.getNacionalidad());
            usuarioUpdate.setFechanacimiento(usuario.getFechanacimiento());

            //Actualizar el objeto usuario
            repository.save(usuarioUpdate);
        }else{
            System.out.println("No existe el usuario");
        }
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
    @Override
    public boolean getValidar(String email, String password) {
        Optional<IUsuarioDto> usuarioOptional = repository.getValidar(email, password);
        return usuarioOptional.isPresent();
    }
}
