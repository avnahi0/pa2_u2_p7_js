package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.DetallePedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class DetallePedidoImpl implements DetallePedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(DetallePedido detallePedido) {
        this.entityManager.persist(detallePedido);
    }

    @Override
    public Optional<DetallePedido> read(Integer id) {
        DetallePedido detallePedido = this.entityManager.find(DetallePedido.class, id);
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public void update(DetallePedido detallePedido) {
        this.entityManager.merge(detallePedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<DetallePedido> detallePedido = this.read(id);
        detallePedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<DetallePedido> readByNumber(String numero) {
        TypedQuery<DetallePedido> query = this.entityManager
                .createQuery("SELECT d FROM DetallePedido d WHERE d.numero = :numeroVariable", DetallePedido.class);
        query.setParameter("numeroVariable", numero);
        List<DetallePedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public List<DetallePedido> readAll() {
        TypedQuery<DetallePedido> query = this.entityManager
                .createQuery("SELECT d FROM DetallePedido d", DetallePedido.class);
        return query.getResultList();
    }

    @Override
    public Optional<DetallePedido> readByNumberNative(String numero) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM detallePedidos d WHERE d.dtpd_numero = :numero", DetallePedido.class);
        query.setParameter("numero", numero);
        List<?> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of((DetallePedido) resultados.get(0));
    }

    @Override
    public List<DetallePedido> readAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM detallePedidos", DetallePedido.class);
        return query.getResultList();
    }

    @Override
    public Optional<DetallePedido> readByNumberNamed(String numero) {
        TypedQuery<DetallePedido> query = this.entityManager.createNamedQuery(
                "DetallePedido.buscarPorNumero", DetallePedido.class);
        query.setParameter("numero", numero);
        List<DetallePedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<DetallePedido> readByProductNamed(String producto) {
        TypedQuery<DetallePedido> query = this.entityManager.createNamedQuery(
                "DetallePedido.buscarPorProducto", DetallePedido.class);
        query.setParameter("producto", producto);
        List<DetallePedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<DetallePedido> readByNumberNamedNative(String numero) {
        TypedQuery<DetallePedido> query = this.entityManager.createNamedQuery(
                "DetallePedido.buscarPorNumeroNamedNative", DetallePedido.class);
        query.setParameter("numero", numero);
        List<DetallePedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<DetallePedido> readByProductNamedNative(String producto) {
        TypedQuery<DetallePedido> query = this.entityManager.createNamedQuery(
                "DetallePedido.buscarPorProductoNamedNative", DetallePedido.class);
        query.setParameter("producto", producto);
        List<DetallePedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

}
