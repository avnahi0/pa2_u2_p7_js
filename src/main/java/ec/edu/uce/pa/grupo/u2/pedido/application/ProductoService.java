package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepository productoRepository;

    public void guardar(Producto producto) {
        this.productoRepository.create(producto);
    }

    public Optional<Producto> buscarPorId(Integer id) {
        return this.productoRepository.read(id);
    }

    public Optional<Producto> buscarPorNumero(String numero) {
        return this.productoRepository.readByNumber(numero);
    }

    public List<Producto> listarTodos() {
        return this.productoRepository.readAll();
    }

    public Optional<Producto> buscarPorNumeroNative(String numero) {
        return this.productoRepository.readByNumberNative(numero);
    }

    public List<Producto> listarTodoNative() {
        return this.productoRepository.readAllNative();
    }

    public Optional<Producto> buscarPorNumeroNamed(String numero) {
        return this.productoRepository.readByNumberNamed(numero);
    }

    public Optional<Producto> buscarPorNombreNamed(String nombre) {
        return this.productoRepository.readByNameNamed(nombre);
    }

    public Optional<Producto> buscarPorNumeroNamedNative(String numero) {
        return this.productoRepository.readByNumberNamedNative(numero);
    }

    public Optional<Producto> buscarPorNombreNamedNative(String nombre) {
        return this.productoRepository.readByNameNamedNative(nombre);
    }

    public void actualizar(Producto producto) {
        this.productoRepository.update(producto);
    }

    public void eliminar(Integer id) {
        this.productoRepository.delete(id);
    }
}
