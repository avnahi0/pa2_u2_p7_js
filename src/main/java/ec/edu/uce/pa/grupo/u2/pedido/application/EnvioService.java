package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EnvioService {

    @Inject
    private EnvioRepository envioRepository;

    public void guardar(Envio envio) {
        this.envioRepository.create(envio);
    }

    public Optional<Envio> buscarPorId(Integer id) {
        return this.envioRepository.read(id);
    }

    public Optional<Envio> buscarPorNumero(String numero) {
        return this.envioRepository.readByNumber(numero);
    }

    public List<Envio> listarTodos() {
        return this.envioRepository.readAll();
    }

    public Optional<Envio> buscarPorNumeroNative(String numero) {
        return this.envioRepository.readByNumberNative(numero);
    }

    public List<Envio> listarTodoNative() {
        return this.envioRepository.readAllNative();
    }

    public Optional<Envio> buscarPorNumeroNamed(String numero) {
        return this.envioRepository.readByNumberNamed(numero);
    }

    public Optional<Envio> buscarPorEstadoNamed(String estado) {
        return this.envioRepository.readByStatusNamed(estado);
    }

    public Optional<Envio> buscarPorNumeroNamedNative(String numero) {
        return this.envioRepository.readByNumberNamedNative(numero);
    }

    public Optional<Envio> buscarPorEstadoNamedNative(String estado) {
        return this.envioRepository.readByStatusNamedNative(estado);
    }

    public void actualizar(Envio envio) {
        this.envioRepository.update(envio);
    }

    public void eliminar(Integer id) {
        this.envioRepository.delete(id);
    }
}
