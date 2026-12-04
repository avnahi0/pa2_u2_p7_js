package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    // ================ READ - NATIVE QUERY =================
    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero", Pedido.class);

        myQuery.setParameter("numero", numero);
        List<?> resultados = myQuery.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of((Pedido) resultados.get(0));
    }

    @Override
    public List<Pedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos", Pedido.class);

        return (List<Pedido>) myQuery.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        query.setParameter("numero", numero);
        List<Pedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Pedido> readByProductNamed(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        query.setParameter("producto", producto);
        List<Pedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery(
                "Pedido.buscarPorNumeroNamedNative", Pedido.class);
        query.setParameter("numero", numero);
        List<Pedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery(
                "Pedido.buscarPorProductoNamedNative", Pedido.class);
        query.setParameter("producto", producto);
        List<Pedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager
                .createQuery("SELECT p FROM Pedido p WHERE p.numero = :numeroVariable", Pedido.class);
        query.setParameter("numeroVariable", numero);
        List<Pedido> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public List<Pedido> readAll(Integer arg0) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readAll'");
    }
}
