package ec.edu.uce.pa.grupo.u2.pedido.infraestructure;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class FacturaRepositoryImpl implements FacturaRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(Factura factura) {
        this.entityManager.persist(factura);

      }

    @Override
    public Optional <Factura> read(Integer id) {
        Factura factura = this.entityManager.find(Factura.class, id); 
        return Optional.ofNullable(factura);
        }

    @Override
    public void update(Factura factura) {
        this.entityManager.merge(factura);
        }

    @Override
    public void delete(Integer id) {
        Optional<Factura> factura = this.read(id);
        factura.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Factura> readByNumber(String numero) {
    
        TypedQuery <Factura> query = this.entityManager.createQuery("SELECT f FROM Factura f WHERE f.numero = :numeroVariable", Factura.class); 
        query.setParameter("numeroVariable", numero);
        return Optional.ofNullable(query.getSingleResult());
    }

    @Override
    public List<Factura> readAll() {
        TypedQuery<Factura> query = this.entityManager.createQuery("SELECT p FROM Pedido p", Factura.class );
        return query.getResultList();


         }

    @Override
    public Optional<Factura> readByNumberNative(String numero) {
  
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM facturas f WHERE f.fac_numero= :numero", Factura.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((Factura)myQuery.getSingleResult());

    }



    @Override
    public List<Factura> readAllNative() {

        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM facturas d", Factura.class);
        return myQuery.getResultList();

    }

    @Override
    public Optional<Factura> readByNumberNamed(String numero) {
    TypedQuery<Factura> myQuery = this.entityManager.createNamedQuery("Factura.buscarPorNumero", Factura.class);
        myQuery.setParameter("numero", numero);
         Factura factura = null;
      if(!myQuery.getResultList().isEmpty()){
       factura = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(factura);

}

    @Override
    public Optional<Factura> readByNumberNamedNative(String numero) {
      TypedQuery<Factura> myQuery = this.entityManager.createNamedQuery("Factura.buscarPorNumeroNative", Factura.class);
        myQuery.setParameter("numero", numero);
         Factura factura = null;
      if(!myQuery.getResultList().isEmpty()){
       factura = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(factura); }

}