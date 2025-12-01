package cl.nohayexcusa.backend.service;

import cl.nohayexcusa.backend.dto.CartItemDto;
import cl.nohayexcusa.backend.dto.CheckoutRequest;
import cl.nohayexcusa.backend.model.Boleta;
import cl.nohayexcusa.backend.model.DetalleBoleta;
import cl.nohayexcusa.backend.model.Producto;
import cl.nohayexcusa.backend.model.User;
import cl.nohayexcusa.backend.repository.BoletaRepository;
import cl.nohayexcusa.backend.repository.DetalleBoletaRepository;
import cl.nohayexcusa.backend.repository.ProductoRepository;
import cl.nohayexcusa.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BoletaService {

    @Autowired
    private BoletaRepository boletaRepository;
    @Autowired
    private DetalleBoletaRepository detalleBoletaRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductoRepository productoRepository;

    @Transactional
    public Boleta generarBoleta(CheckoutRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }

        User user = userOpt.get();
        Boleta boleta = new Boleta(user, 0);
        boleta = boletaRepository.save(boleta);

        int total = 0;
        for (CartItemDto item : request.getItems()) {
            Optional<Producto> productOpt = productoRepository.findById(item.getProductoId());
            if (productOpt.isPresent()) {
                Producto producto = productOpt.get();

                if (producto.getStock() < item.getCantidad()) {
                    throw new RuntimeException("Stock insuficiente para: " + producto.getNombre());
                }

                producto.setStock(producto.getStock() - item.getCantidad());
                productoRepository.save(producto);

                int precioFinal = producto.getPrecio();
                if (producto.getDescuento() != null && producto.getDescuento() > 0) {
                    precioFinal = precioFinal - (precioFinal * producto.getDescuento() / 100);
                }

                int subtotal = precioFinal * item.getCantidad();
                total += subtotal;

                DetalleBoleta detalle = new DetalleBoleta(boleta, producto, item.getCantidad(), precioFinal);
                detalleBoletaRepository.save(detalle);
            }
        }

        boleta.setTotal(total);
        return boletaRepository.save(boleta);
    }

    public List<Boleta> obtenerTodas() {
        return boletaRepository.findAll();
    }
}