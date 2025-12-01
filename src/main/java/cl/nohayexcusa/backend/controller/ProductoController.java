package cl.nohayexcusa.backend.controller;

import cl.nohayexcusa.backend.model.Producto;
import cl.nohayexcusa.backend.service.ProductoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/productos")
@Api(value = "Sistema de Gestión de Productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    @ApiOperation(value = "Ver una lista de productos disponibles", response = List.class)
    public List<Producto> getAllProductos() {
        return productoService.getAllProductos();
    }

    @GetMapping("/{id}")
    @ApiOperation(value = "Obtener un producto por Id")
    public Producto getProductoById(@PathVariable Long id) {
        return productoService.getProductoById(id);
    }

    @PostMapping
    @ApiOperation(value = "Agregar un nuevo producto")
    public Producto createProducto(@RequestBody Producto producto) {
        return productoService.saveProducto(producto);
    }

    @PutMapping("/{id}")
    @ApiOperation(value = "Actualizar un producto existente")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
        Producto existingProduct = productoService.getProductoById(id);
        if (existingProduct != null) {
            existingProduct.setNombre(producto.getNombre());
            existingProduct.setPrecio(producto.getPrecio());
            existingProduct.setImagen(producto.getImagen());
            existingProduct.setStock(producto.getStock());
            existingProduct.setDescuento(producto.getDescuento());
            existingProduct.setCategoria(producto.getCategoria());
            return productoService.saveProducto(existingProduct);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    @ApiOperation(value = "Eliminar un producto")
    public void deleteProducto(@PathVariable Long id) {
        productoService.deleteProducto(id);
    }
}