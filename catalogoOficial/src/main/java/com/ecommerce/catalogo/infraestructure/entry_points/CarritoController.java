package com.ecommerce.catalogo.infraestructure.entry_points;

import com.ecommerce.catalogo.domain.exception.CarritoNoFoundException;
import com.ecommerce.catalogo.domain.exception.UsuarioNoEncontradoException;
import com.ecommerce.catalogo.domain.model.Carrito;
import com.ecommerce.catalogo.domain.model.ItemCarrito;
import com.ecommerce.catalogo.domain.usecase.CarritoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ecommerce/carrito")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoUseCase carritoUseCase;

    @PostMapping("/agregar")
    public ResponseEntity<Carrito> agregarItem(@RequestParam Long usuarioId,
                                               @RequestBody ItemCarrito item) {
        try {
            Carrito carritoActualizado = carritoUseCase.agregarProductoAlCarrito(usuarioId, item);
            return ResponseEntity.ok(carritoActualizado);
        } catch (UsuarioNoEncontradoException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }


    @GetMapping
    public ResponseEntity<Carrito> verCarrito(@RequestParam Long usuarioId) {
        Carrito carrito = carritoUseCase.verCarrito(usuarioId);
        if (carrito == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(carrito);
    }

    @DeleteMapping("/vaciar/{carritoId}")
    public ResponseEntity<String> vaciarCarrito(@RequestParam Long carritoId) {
        try {
            carritoUseCase.vaciarCarrito(carritoId);
            return ResponseEntity.ok("Carrito vaciado correctamente");
        }catch (CarritoNoFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    // Eliminar un producto del carrito
    @PostMapping("/{usuarioId}/{productoId}")
    public ResponseEntity<Carrito> eliminarProducto(@PathVariable Long usuarioId,
                                                    @PathVariable Long productoId) {
        try{
            Carrito carrito = carritoUseCase.eliminarProductoDelCarrito(usuarioId, productoId);
            return ResponseEntity.ok(carrito);
        } catch (CarritoNoFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    // Actualizar cantidad de un producto en el carrito
    @PutMapping("/{usuarioId}/{productoId}")
    public ResponseEntity<?> actualizarCantidad(@PathVariable Long usuarioId,
                                                @PathVariable Long productoId,
                                                @RequestParam int cantidad) {
        try {
            ItemCarrito item = new ItemCarrito();
            item.setProductoId(productoId);
            item.setCantidad(cantidad);
            Carrito carrito = carritoUseCase.agregarProductoAlCarrito(usuarioId, item);
            return ResponseEntity.ok(carrito);
        } catch (CarritoNoFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }


    //Recibe el usuarioId
    @PostMapping("/vender")
    //String=mensaje que se le envia al cliente
    public ResponseEntity<String> venderCarrito(@RequestParam Long usuarioId) {
        //valida si el usuario no es nulo y sea mayor a cero, si es invalido devuelve un mensaje
        if (usuarioId == null || usuarioId <= 0) {
            return ResponseEntity.ok().body("El usuario no existe. No hay carrito");
        }

        try {
            //si todo esta bien devuelve un 200, que esta en CarritoUseCase
            String mensaje = carritoUseCase.venderCarrito(usuarioId);
            return ResponseEntity.ok(mensaje);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.OK).body("Error al vender carrito: " + e.getMessage());
        }
    }

}
