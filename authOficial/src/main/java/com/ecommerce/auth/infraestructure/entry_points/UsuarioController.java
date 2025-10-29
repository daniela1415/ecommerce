package com.ecommerce.auth.infraestructure.entry_points;

import com.ecommerce.auth.domain.model.Usuario;
import com.ecommerce.auth.domain.usecase.UsuarioUseCase;
import com.ecommerce.auth.infraestructure.driver_adapter.jpa_repository.UsuarioData;
import com.ecommerce.auth.infraestructure.mapper.MapperUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//ENTRY POITNS= lo que expone, lo que van a consumir

@RestController//Indicar que la clase es un controlador
@RequestMapping ("/api/ecommerce/usuario") //Base de la URL del usuario, la que consume el cliente
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioUseCase usuarioUseCase;
    private final MapperUsuario mapperUsuario;

    //dentro del controlador se va utilizar todas las apis
    @PostMapping ("/save")//ruta especifica que ruta va consumir
    //API DE GUARDAR
    public ResponseEntity<Usuario> saveUsuario(@RequestBody UsuarioData usuarioData){//Etiqueta de mapeo,metodo que va utilizar
        //ResponseEntity es un objeto se compone de atributos,de constructores,etc., va englobar el usuario y
        //va devolver metada, httpstatuscode, siempre que utiliza apis devuelve un codigo (Ej: error400)
        Usuario usuario = mapperUsuario.toUsuario(usuarioData); //por medio del mapper pasar el usuario
        //Usecase paso las validaciones
        Usuario usuarioValidadoGuardado = usuarioUseCase.guardarUsuario(usuario); //Se debe pasar el caso de uso
        //deben tener 2 respuestas http
        if (usuarioValidadoGuardado.getId()!=null){
            return new ResponseEntity<>(usuarioValidadoGuardado,HttpStatus.OK);
        }
        return new ResponseEntity<>(usuarioValidadoGuardado, HttpStatus.CONFLICT);
    }
    @GetMapping("/{id}")
    //que pase el obj por la URL, y no por un body
    public ResponseEntity<Usuario> findByIdUsuario(@PathVariable Long id){

        Usuario usuarioValidadoEncontrado = usuarioUseCase.buscarPorIdUsuario(id);
        if (usuarioValidadoEncontrado.getId() != null){
            return new ResponseEntity<>(usuarioValidadoEncontrado, HttpStatus.OK);
        }
        return new ResponseEntity<>(usuarioValidadoEncontrado, HttpStatus.CONFLICT);
    }
    @DeleteMapping("/{id}")
    //que pase el obj por la URL, y no por un body
    public ResponseEntity<String> deleteByIdUsuario(@PathVariable Long id){
        try {
            usuarioUseCase.eliminarPorIdUsuario(id);
            return ResponseEntity.ok().body("Usario eliminado");
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping ("/update")
    public ResponseEntity<Usuario> updateUsuario(@RequestBody UsuarioData usuarioData){
        //llamar al caso de uso
        try{
            Usuario usuario = mapperUsuario.toUsuario(usuarioData);
            Usuario usuarioValidadActualizado = usuarioUseCase.actualizarUsuario(usuario);
            return new ResponseEntity<>(usuarioValidadActualizado, HttpStatus.OK); //new por medio del contructor el objeto
        }catch (Exception error){
            //Contructor=instanciar el objeto
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); //
        }
    }
    @PostMapping ("/login")
    public ResponseEntity <?> loginUsuario (@RequestBody UsuarioData usuarioData){

        try {
            String mensajeRespuesta = usuarioUseCase.loginUsuario(
                    usuarioData.getEmail(), usuarioData.getPassword());
            return new ResponseEntity<>(mensajeRespuesta, HttpStatus.OK);
        } catch (Exception error) {
            //si es error de usuario, siempre va a ser un 200
            return new ResponseEntity<>("Fallo en el logueo", HttpStatus.OK);
        }

    }

}
