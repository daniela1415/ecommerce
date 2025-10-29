package com.ecommerce.auth.domain.usecase;

import com.ecommerce.auth.domain.model.Usuario;
import com.ecommerce.auth.domain.model.gateway.EncrypterGateway;
import com.ecommerce.auth.domain.model.gateway.UsuarioGateway;
import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


//logica de negocio
//try catch atrapa los errores del còdigo
@Slf4j
@RequiredArgsConstructor
//@Service //es la clase en el caso de uso
public class UsuarioUseCase {
//Guardar,eliminar, buscar (van a ser el caso de uso y sera la logica de negocio)
    // Que se hizo en la interfaces

    //no se puede contectar la BD en la infraestructura
    private final UsuarioGateway usuarioGateway;
    private final EncrypterGateway encrypterGateway; //encriptación


    public Usuario guardarUsuario(Usuario usuario) {

        //si da error, en los logs aparece ese mensaje
        if (usuario.getEmail() == null && usuario.getPassword() == null) {
            //Arrojar excepciones
            throw new NullPointerException("Ojo con eso manito - guardarUsuario");
        }
//        usuario.setPassword(encrypterGateway.encrypt(usuario.getPassword()));//encripta la contraseña
        String passwordEncrypt= encrypterGateway.encrypt(usuario.getPassword());
        usuario.setPassword(passwordEncrypt);
        return usuarioGateway.guardar(usuario);
    }

    public void eliminarPorIdUsuario(Long id){
        try{
            usuarioGateway.eliminarPorID(id);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public Usuario buscarPorIdUsuario(Long id){


        try {
            return usuarioGateway.buscarPorID(id);
        }catch(Exception e){
            System.out.println(e.getMessage());
            //instanciar objeto. Tipo objeto. Tipo Usuario

            //FORMA 1 DE RETORNAR
            Usuario usuarioVacio = new Usuario();
            return usuarioVacio;

            //FORMA 2 DE RETORNAR
            //return new Usuario();

        }
    }
    //logica de negocio
    public Usuario actualizarUsuario(Usuario usuario) {
        if(usuario.getId() == null) {//se hace por si no encuentra el usuario en la BD
            throw new IllegalArgumentException("El id es obligatorio para actualizar");
        }
        usuario.setPassword(encrypterGateway.encrypt(usuario.getPassword()));
        return usuarioGateway.actualizarUsuario(usuario);
    }
    public String loginUsuario (String email, String password){

        Usuario usuarioLogueo = usuarioGateway.buscarPorEmail(email);
        if (usuarioLogueo.getEmail() == null || usuarioLogueo.getPassword() == null) {
            return "Usuario no encontrado";
        }

        if (encrypterGateway.checkPass(password, usuarioLogueo.getPassword())) {
            return "Credenciales Válidas";
        } else  {
            return "Credenciales Inválidas";
        }
    }
}

