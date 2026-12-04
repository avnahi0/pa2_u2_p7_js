package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class EnvioRepositoryImpl implements EnvioRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Envio envio) {
        this.entityManager.persist(envio);
    }

    @Override
    public Optional<Envio> read(Integer id) {
        Envio envio = this.entityManager.find(Envio.class, id);
        return Optional.ofNullable(envio);
    }

    @Override
    public void update(Envio envio) {
        this.entityManager.merge(envio);
    }

    @Override
    public void delete(Integer id) {
        Optional<Envio> envio = this.read(id);
        envio.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Envio> readByNumber(String numero) {
        TypedQuery<Envio> query = this.entityManager
                .createQuery("SELECT e FROM Envio e WHERE e.numero = :numeroVariable", Envio.class);
        query.setParameter("numeroVariable", numero);
        List<Envio> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public List<Envio> readAll() {
        TypedQuery<Envio> query = this.entityManager
                .createQuery("SELECT e FROM Envio e", Envio.class);
        return query.getResultList();
    }

    @Override
    public Optional<Envio> readByNumberNative(String numero) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM envios e WHERE e.envio_numero = :numero", Envio.class);
        query.setParameter("numero", numero);
        List<?> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of((Envio) resultados.get(0));
    }

    @Override
    public List<Envio> readAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM envios", Envio.class);
        return query.getResultList();
    }

    @Override
    public Optional<Envio> readByNumberNamed(String numero) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery("Envio.buscarPorNumero", Envio.class);
        query.setParameter("numero", numero);
        List<Envio> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Envio> readByStatusNamed(String estado) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery("Envio.buscarPorEstado", Envio.class);
        query.setParameter("estado", estado);
        List<Envio> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Envio> readByNumberNamedNative(String numero) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery(
                "Envio.buscarPorNumeroNamedNative", Envio.class);
        query.setParameter("numero", numero);
        List<Envio> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Envio> readByStatusNamedNative(String estado) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery(
                "Envio.buscarPorEstadoNamedNative", Envio.class);
        query.setParameter("estado", estado);
        List<Envio> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

}
