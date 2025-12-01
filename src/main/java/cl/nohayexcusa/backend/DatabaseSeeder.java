package cl.nohayexcusa.backend;

import cl.nohayexcusa.backend.model.Categoria;
import cl.nohayexcusa.backend.model.Producto;
import cl.nohayexcusa.backend.model.Rol;
import cl.nohayexcusa.backend.model.User;
import cl.nohayexcusa.backend.repository.CategoriaRepository;
import cl.nohayexcusa.backend.repository.ProductoRepository;
import cl.nohayexcusa.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public void run(String... args) throws Exception {
        
        if (categoriaRepository.count() == 0) {
            categoriaRepository.save(new Categoria("Suplementos"));
            categoriaRepository.save(new Categoria("Accesorios"));
            categoriaRepository.save(new Categoria("Ropa"));
            System.out.println("---- Categorías creadas ----");
        }

        List<Categoria> categorias = categoriaRepository.findAll();
        Map<String, Categoria> mapaCategorias = categorias.stream()
            .collect(Collectors.toMap(Categoria::getNombre, c -> c));

        if (productoRepository.count() == 0) {
            List<Producto> productos = List.of(
                new Producto("Proteína en Polvo", 25000, "/images/protein.jpg", 50, 0, mapaCategorias.get("Suplementos")),
                new Producto("Bandas de Resistencia", 15000, "/images/banda.jpg", 100, 10, mapaCategorias.get("Accesorios")),
                new Producto("Mancuernas Ajustables", 50000, "/images/mancuernas.jpg", 20, 0, mapaCategorias.get("Accesorios")),
                new Producto("Ropa Deportiva", 30000, "/images/ropa.jpg", 80, 5, mapaCategorias.get("Ropa"))
            );
            productoRepository.saveAll(productos);
            System.out.println("---- Productos creados exitosamente ----");
        }

        if (userRepository.count() == 0) {
            List<User> users = List.of(
                new User("admin@nohayexcusa.cl", "123456", "Admin General", Rol.ADMINISTRADOR.name()),
                new User("vendedor@nohayexcusa.cl", "123456", "Vendedor Tienda", Rol.VENDEDOR.name()),
                new User("cliente@nohayexcusa.cl", "123456", "Cliente Fiel", Rol.CLIENTE.name())
            );
            userRepository.saveAll(users);
            System.out.println("---- Usuarios creados ----");
        }
    }
}