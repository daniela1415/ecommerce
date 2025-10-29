package com.ecommerce.catalogo.infraestructure.entry_points;

import com.ecommerce.catalogo.domain.model.Producto;
import com.ecommerce.catalogo.domain.usecase.ProductoUseCase;
import com.ecommerce.catalogo.infraestructure.driver_adapters.jpa_repository.producto.ProductoData;
import com.ecommerce.catalogo.infraestructure.mapper.MapperProducto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Indica que la clase es un controller Rest que retorna JSON
@RequestMapping("/apí/ecommerce/producto")
@RequiredArgsConstructor
public class ProductoController {


    private final ProductoUseCase productoUseCase; //Se utiliza la lógica de negocio
    private final MapperProducto mapperProducto;


    @PostMapping("/save")
    public ResponseEntity<Producto> saveProducto(@RequestBody ProductoData productodata) {
        Producto producto = mapperProducto.toProducto(productodata); //Mapea el ProductoData a Producto
        Producto productoValidadoGuardado = productoUseCase.guardarProducto(producto); //Ejecuta la lógica de negocio para guardar

        if (productoValidadoGuardado.getId() != null) {
            return ResponseEntity.ok(productoValidadoGuardado); //Valida si se guardó bien por medio del ID.
            //Si no es nulo, devuelve un 200 con el producto guardado
        }
        return new  ResponseEntity<>(productoValidadoGuardado, HttpStatus.CONFLICT);
        //Si el id es nulo, devuelve un 409
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProducto(@PathVariable Long id) {
        try{
            productoUseCase.eliminarProducto(id);
            //Si elimina bien, devuelve un 200 con un mensaje de producto eliminado
            return new  ResponseEntity<>("Producto eliminado", HttpStatus.OK);
        }catch (Exception e){
            //Si hay error, atrapa excepcion y retorna un 404
            return new  ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> findByIdProducto(@PathVariable Long id) {
        //Ejecuta lógica de negocio para buscar por ID
        Producto productoValidadoEncontrado = productoUseCase.consultarProducto(id);
        if (productoValidadoEncontrado.getId() != null) {
            return new  ResponseEntity<>(productoValidadoEncontrado, HttpStatus.OK);
            //Si existe, retorna 200 con el producto
        }
        //Si no existe, retorna un 404 con un producto vacío
        return new  ResponseEntity<>(productoValidadoEncontrado, HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update")
    public ResponseEntity<Producto> updateProducto(@RequestBody ProductoData productodata) {
        try {
            //Convierte productoData a producto
            Producto producto = mapperProducto.toProducto(productodata);
            //Usa la lógica de negocio para actualizar
            Producto productoValidadoActualizado = productoUseCase.actualizarProducto(producto);
            //Si todoo esta bien, retorna 200 con el producto actualizado
            return new  ResponseEntity<>(productoValidadoActualizado, HttpStatus.OK);
        } catch (Exception e) {
            //si hay error, atrapa excepcion y retorna un conflict sin cuerpo
            return  ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }


    @GetMapping("/productos")
    public ResponseEntity<List<Producto>> findAllProductos(
            @RequestParam(defaultValue = "0") int page, //la pagina por defecto es 0
            @RequestParam(defaultValue = "10")int size)  //El tamaño por defecto es de 10
    {

        //Ejecuta lógica de negocio para obtener los productos paginados
        List<Producto> productos = productoUseCase.consultarProductos(page, size);
        if (productos.isEmpty()) {
            return new  ResponseEntity<>(HttpStatus.CONFLICT); //Si no hay productos, retorna 409
        }
        return new  ResponseEntity<>(productos, HttpStatus.OK); //Si hay productos, retorna la lista paginada con un 200
    }

}
