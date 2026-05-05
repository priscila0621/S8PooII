package ni.edu.uam.ejemplo_api.controllers;

import ni.edu.uam.ejemplo_api.models.Producto;
import org.springframework.web.bind.annotation.*;

        import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private List<Producto> listaProductos = new ArrayList<>();

    @GetMapping
    public List<Producto> getProductos() {
        return listaProductos;
    }

    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        listaProductos.add(producto);
        return producto;
    }
}