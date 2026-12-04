package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface ClienteReporitory {

    // Create
    public void create(Cliente cliente);

    // Read por id
    public Optional<Cliente> read(Integer id);

    public Optional<Cliente> readByNumber(String numero);

    public List<Cliente> readAll();

    // Update
    public void update(Cliente cliente);

    // Delete
    public void delete(Integer id);

}
