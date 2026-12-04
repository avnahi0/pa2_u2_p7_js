package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.ClienteReporitory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteReporitory clienteReporitory;

    public void guardar(Cliente cliente) {
        this.clienteReporitory.create(cliente);
    }

    public Optional<Cliente> buscarPorId(Integer id) {
        return this.clienteReporitory.read(id);
    }

    public Optional<Cliente> buscarPorNumero(String numero) {
        return this.clienteReporitory.readByNumber(numero);
    }

    public List<Cliente> listarTodos() {
        return this.clienteReporitory.readAll();
    }

    public Optional<Cliente> buscarPorNumeroNative(String numero) {
        return this.clienteReporitory.readByNumberNative(numero);
    }

    public List<Cliente> listarTodoNative() {
        return this.clienteReporitory.readAllNative();
    }

    public Optional<Cliente> buscarPorNumeroNamed(String numero) {
        return this.clienteReporitory.readByNumberNamed(numero);
    }

    public Optional<Cliente> buscarPorCorreoNamed(String correo) {
        return this.clienteReporitory.readByEmailNamed(correo);
    }

    public Optional<Cliente> buscarPorNumeroNamedNative(String numero) {
        return this.clienteReporitory.readByNumberNamedNative(numero);
    }

    public Optional<Cliente> buscarPorCorreoNamedNative(String correo) {
        return this.clienteReporitory.readByEmailNamedNative(correo);
    }

    public void actualizar(Cliente cliente) {
        this.clienteReporitory.update(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteReporitory.delete(id);
    }

}
