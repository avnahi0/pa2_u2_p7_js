package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoService {

    @Inject
    private PagoRepository pagoRepository;

    public void guardar(Pago pago) {
        this.pagoRepository.create(pago);
    }

    public Optional<Pago> buscarPorId(Integer id) {
        return this.pagoRepository.read(id);
    }

    public Optional<Pago> buscarPorNumero(String numero) {
        return this.pagoRepository.readByNumber(numero);
    }

    public List<Pago> listarTodos() {
        return this.pagoRepository.readAll();
    }

    public Optional<Pago> buscarPorNumeroNative(String numero) {
        return this.pagoRepository.readByNumberNative(numero);
    }

    public List<Pago> listarTodoNative() {
        return this.pagoRepository.readAllNative();
    }

    public Optional<Pago> buscarPorNumeroNamed(String numero) {
        return this.pagoRepository.readByNumberNamed(numero);
    }

    public Optional<Pago> buscarPorMetodoPagoNamed(String metodoPago) {
        return this.pagoRepository.readByPaymentMethodNamed(metodoPago);
    }

    public Optional<Pago> buscarPorNumeroNamedNative(String numero) {
        return this.pagoRepository.readByNumberNamedNative(numero);
    }

    public Optional<Pago> buscarPorMetodoPagoNamedNative(String metodoPago) {
        return this.pagoRepository.readByPaymentMethodNamedNative(metodoPago);
    }

    public void actualizar(Pago pago) {
        this.pagoRepository.update(pago);
    }

    public void eliminar(Integer id) {
        this.pagoRepository.delete(id);
    }

}
