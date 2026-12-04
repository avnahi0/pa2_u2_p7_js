package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Optional<Producto> read(Integer id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        Optional<Producto> producto = this.read(id);
        producto.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Producto> readByNumber(String numero) {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT p FROM Producto p WHERE p.numero = :numeroVariable", Producto.class);
        query.setParameter("numeroVariable", numero);
        List<Producto> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT p FROM Producto p", Producto.class);
        return query.getResultList();
    }

    @Override
    public Optional<Producto> readByNumberNative(String numero) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM productos p WHERE p.prod_numero = :numero", Producto.class);
        query.setParameter("numero", numero);
        List<?> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of((Producto) resultados.get(0));
    }

    @Override
    public List<Producto> readAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM productos", Producto.class);
        return query.getResultList();
    }

    @Override
    public Optional<Producto> readByNumberNamed(String numero) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorNumero", Producto.class);
        query.setParameter("numero", numero);
        List<Producto> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Producto> readByNameNamed(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        query.setParameter("nombre", nombre);
        List<Producto> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Producto> readByNumberNamedNative(String numero) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery(
                "Producto.buscarPorNumeroNamedNative", Producto.class);
        query.setParameter("numero", numero);
        List<Producto> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Producto> readByNameNamedNative(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery(
                "Producto.buscarPorNombreNamedNative", Producto.class);
        query.setParameter("nombre", nombre);
        List<Producto> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

}
