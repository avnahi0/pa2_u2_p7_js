package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface EnvioRepository {

    // Create
    public void create(Envio envio);

    // Read por id
    public Optional<Envio> read(Integer id);

    public Optional<Envio> readByNumber(String numero);

    public List<Envio> readAll();

    // Update
    public void update(Envio envio);

    // Delete
    public void delete(Integer id);

}
