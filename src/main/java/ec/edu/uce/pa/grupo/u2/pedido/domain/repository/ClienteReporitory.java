package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface ClienteReporitory {

    // CREATED
    public void create(Cliente cliente);

    // READ POR ID
    public Optional<Cliente> read(Integer id);

    // READ POR NUMERO (JPQL)
    public Optional<Cliente> readByNumber(String numero);

    // READ ALL (JPQL)
    public List<Cliente> readAll();

    // READ POR NUMERO (NATIVE QUERY)
    public Optional<Cliente> readByNumberNative(String numero);

    // READ ALL (NATIVE QUERY)
    public List<Cliente> readAllNative();

    // READ - NAMED QUERY
    public Optional<Cliente> readByNumberNamed(String numero);

    public Optional<Cliente> readByEmailNamed(String correo);

    // READ - NAMED NATIVE QUERY
    public Optional<Cliente> readByNumberNamedNative(String numero);

    public Optional<Cliente> readByEmailNamedNative(String correo);

    // UPDATE
    public void update(Cliente cliente);

    // DELETE
    public void delete(Integer id);

}
