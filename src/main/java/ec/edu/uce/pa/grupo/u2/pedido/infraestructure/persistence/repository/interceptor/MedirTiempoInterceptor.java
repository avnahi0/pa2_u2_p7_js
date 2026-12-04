package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository.interceptor;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Auditoria;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@MedirTiempo
public class MedirTiempoInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {
        Object resultado = context.proceed();

        long inicio = System.currentTimeMillis();
        long fin = System.currentTimeMillis();
        System.out.println("Tiempo de ejecución del método " + context.getMethod().getName() + ": " + (fin - inicio) + " ms");

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setTiempoEjecucion((fin - inicio));
        this.auditoriaRepository.crearAuditoria(auditoria);

        return resultado;
    }

}
