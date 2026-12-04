package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class FacturaService {

    @Inject 
    private FacturaRepository facturaRepository;

    public void guardar(Factura Factura){

        this.facturaRepository.create(Factura);
        
    }

    public Optional<Factura> buscarPorId(Integer id){

        return this.facturaRepository.read(id);

    }

    
    public Optional<Factura> buscarPorNumero(String numero){

        return this.facturaRepository.readByNumber(numero);

    }

    public  List<Factura> buscarTodo(){
        return this.facturaRepository.readAll();
    }

    public Optional<Factura> buscarPorNumeroNative(String numero){
        return this.facturaRepository.readByNumberNative(numero);
    }

      public Optional<Factura> buscarPorNumeroNamed(String numero){
        return this.facturaRepository.readByNumberNamed(numero);
    }

        public Optional<Factura> buscarPorNumeroNamedNative(String numero){
        return this.facturaRepository.readByNumberNamedNative(numero);
    }



     public  List<Factura> buscarTodoNative(){
        return this.facturaRepository.readAllNative();
    }

    public void actualizar(Factura factura){
        this.facturaRepository.update(factura);
    }

    public void eliminarPorId(Integer id){
        this.facturaRepository.delete(id);
    }

}