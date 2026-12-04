package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface EnvioRepository {

    // CREATED
    public void create(Envio envio);

    // READ POR ID
    public Optional<Envio> read(Integer id);

    // READ POR NUMERO (JPQL)
    public Optional<Envio> readByNumber(String numero);

    // READ ALL (JPQL)
    public List<Envio> readAll();

    // READ POR NUMERO (NATIVE QUERY)
    public Optional<Envio> readByNumberNative(String numero);

    // READ ALL (NATIVE QUERY)
    public List<Envio> readAllNative();

    // READ - NAMED QUERY
    public Optional<Envio> readByNumberNamed(String numero);

    public Optional<Envio> readByStatusNamed(String estado);

    // READ - NAMED NATIVE QUERY
    public Optional<Envio> readByNumberNamedNative(String numero);

    public Optional<Envio> readByStatusNamedNative(String estado);

    // UPDATE
    public void update(Envio envio);

    // DELETE
    public void delete(Integer id);

}
