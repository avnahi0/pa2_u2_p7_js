package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Auditoria;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional 
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    private EntityManager entityManager;

    @Override
    public void crearAuditoria(Auditoria auditoria) {

        this.entityManager.persist(auditoria);
    }
}
