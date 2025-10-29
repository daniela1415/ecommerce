package com.ecommerce.auth.infraestructure.driver_adapter.jpa_repository;

import com.ecommerce.auth.domain.model.Usuario;
import com.ecommerce.auth.domain.model.gateway.UsuarioGateway;
import com.ecommerce.auth.infraestructure.mapper.MapperUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository //indica que la clase almacena, guarda, elimina en la base de datoS, tiene sql
@RequiredArgsConstructor
public class UsuarioDataGatewayImpl implements UsuarioGateway {

    //los final requieren un constructor
    private final MapperUsuario mapperUsuario;
    private final UsuarioDataJpaRepository repository;

    @Override
    public Usuario guardar(Usuario usuario) {
        UsuarioData usuarioData = mapperUsuario.toData(usuario);
        return mapperUsuario.toUsuario(repository.save(usuarioData));
    }

    @Override
    public void eliminarPorID(Long id) {
        try{
            repository.deleteById(id);
        }catch(Exception error){
            //devuelve un vacio
            throw new RuntimeException(error.getMessage());
        }
    }

    @Override
    public Usuario buscarPorID(Long id) {
        return repository.findById(id)
                .map(usuarioData -> mapperUsuario.toUsuario(usuarioData))
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public Usuario actualizarUsuario(Usuario usuario) {
        UsuarioData usuarioData = mapperUsuario.toData(usuario);
        if (!repository.existsById(usuario.getId())) {
         throw new RuntimeException("Usuario con id"+usuario.getId()+"no existe");
        }
        //save sabe que debe sobreescribir o crear, sirve para guardar y actualizar
        //por medio del ID
//        return repository.save()
        return mapperUsuario.toUsuario(repository.save(usuarioData));
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        return repository.findByEmail(email)
                .map(usuarioData -> mapperUsuario.toUsuario(usuarioData))
                .orElseThrow(() -> new RuntimeException("Fallo consulta de BD"));
    }
}
