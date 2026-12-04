package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository.interceptor;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.interceptor.InterceptorBinding;

@InterceptorBinding 
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention (RetentionPolicy.RUNTIME) 
public @interface MedirTiempo {

}
