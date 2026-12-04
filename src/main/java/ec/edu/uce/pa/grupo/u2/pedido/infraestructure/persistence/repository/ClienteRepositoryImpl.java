package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.ClienteReporitory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteReporitory {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Optional<Cliente> read(Integer id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        return Optional.ofNullable(cliente);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        Optional<Cliente> cliente = this.read(id);
        cliente.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Cliente> readByNumber(String numero) {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("SELECT c FROM Cliente c WHERE c.numero = :numeroVariable", Cliente.class);
        query.setParameter("numeroVariable", numero);
        List<Cliente> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }

    @Override
    public Optional<Cliente> readByNumberNative(String numero) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes c WHERE c.clie_numero = :numero", Cliente.class);
        query.setParameter("numero", numero);
        List<?> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of((Cliente) resultados.get(0));
    }

    @Override
    public List<Cliente> readAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM clientes", Cliente.class);
        return query.getResultList();
    }

    @Override
    public Optional<Cliente> readByNumberNamed(String numero) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorNumero", Cliente.class);
        query.setParameter("numero", numero);
        List<Cliente> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Cliente> readByEmailNamed(String correo) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorCorreo", Cliente.class);
        query.setParameter("correo", correo);
        List<Cliente> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Cliente> readByNumberNamedNative(String numero) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery(
                "Cliente.buscarPorNumeroNamedNative", Cliente.class);
        query.setParameter("numero", numero);
        List<Cliente> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

    @Override
    public Optional<Cliente> readByEmailNamedNative(String correo) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery(
                "Cliente.buscarPorCorreoNamedNative", Cliente.class);
        query.setParameter("correo", correo);
        List<Cliente> resultados = query.getResultList();
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }

}
