package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PagoRepositoryImpl implements PagoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pago pago) {
        this.entityManager.persist(pago);
    }

    @Override
    public Optional<Pago> read(Integer id) {
        Pago pago = this.entityManager.find(Pago.class, id);
        return Optional.ofNullable(pago);
    }

    @Override
    public void update(Pago pago) {
        this.entityManager.merge(pago);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pago> pago = this.read(id);
        pago.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pago> readByNumber(String numero) {
        TypedQuery<Pago> query = this.entityManager
                .createQuery("SELECT p FROM Pago p WHERE p.numero = :numeroVariable", Pago.class);
        query.setParameter("numeroVariable", numero);
        List<Pago> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public List<Pago> readAll() {
        TypedQuery<Pago> query = this.entityManager
                .createQuery("SELECT p FROM Pago p", Pago.class);
        return query.getResultList();
    }

    @Override
    public Optional<Pago> readByNumberNative(String numero) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos p WHERE p.pago_numero = :numero", Pago.class);
        query.setParameter("numero", numero);
        List<?> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of((Pago) resultados.get(0));
    }

    @Override
    public List<Pago> readAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM pagos", Pago.class);
        return query.getResultList();
    }

    @Override
    public Optional<Pago> readByNumberNamed(String numero) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorNumero", Pago.class);
        query.setParameter("numero", numero);
        List<Pago> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Pago> readByPaymentMethodNamed(String metodoPago) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorMetodo", Pago.class);
        query.setParameter("metodoPago", metodoPago);
        List<Pago> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Pago> readByNumberNamedNative(String numero) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery(
                "Pago.buscarPorNumeroNamedNative", Pago.class);
        query.setParameter("numero", numero);
        List<Pago> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Pago> readByPaymentMethodNamedNative(String metodoPago) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery(
                "Pago.buscarPorMetodoNamedNative", Pago.class);
        query.setParameter("metodoPago", metodoPago);
        List<Pago> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }
}
