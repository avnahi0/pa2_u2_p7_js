package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Factura;

public interface FacturaRepository {

    // Create
    public void create(Factura factura);

    // Read por id
    public Optional<Factura> read(Integer id);

    public Optional<Factura> readByNumber(String numero);

    public List<Factura> readAll();

    public Optional<Factura> readByNumberNative(String numero);

    public Optional<Factura> readByNumberNamed(String numero);

    public Optional<Factura> readByNumberNamedNative(String numero);

    public List<Factura> readAllNative();

    // Update
    public void update(Factura factura);

    // Delete
    public void delete(Integer id);

}
