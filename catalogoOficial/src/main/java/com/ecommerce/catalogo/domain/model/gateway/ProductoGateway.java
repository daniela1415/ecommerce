package com.ecommerce.catalogo.domain.model.gateway;

import com.ecommerce.catalogo.domain.model.Producto;

import java.util.List;


public interface ProductoGateway {
    Producto guardar(Producto producto); //Crea un nuevo producto y retorna el producto guardado

    void eliminarPorID(Long id); //Elimina un producto por el ID y retorna un vacío

    Producto consultarPorID(Long id); //Consulta un producto por su ID y, si existe, lo retorna

    Producto actualizarPorID(Producto producto); //Actualiza un producto existente y retorna el producto actualizado

    List<Producto> listarProductos(int page, int size); //Obtiene todos los productos disponibles de la BD, retorna una lista de
    //Recibe el número de la página y el tamaño de cada página
    //en el ProductoController se definió con un tamaño por página de 10 productos

}
