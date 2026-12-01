package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("\nHello, Quarkus!\n");

        Pedido pedido = new Pedido();
        pedido.setProducto("Producto 1");
        pedido.setPrecio(100.0);
        pedido.setFecha(LocalDateTime.now());
        pedido.setNumero("NUM001");
        pedido.setFecha(LocalDateTime.now());

        // READ NAMED QUERY
        pedidoService.guardar(pedido);

        Optional<Pedido> pedido1 = this.pedidoService.buscarPorNumeroNamed("NUM001");

        if (pedido1.isPresent()) {
            System.out.println(
                    "Pedido encontrado por número: " + pedido1.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

        Optional<Pedido> pedido2 = this.pedidoService.buscarPorProductoNamed("Producto 1");
        if (pedido2.isPresent()) {
            System.out.println(
                    "Pedido encontrado por producto: " + pedido2.get());
        } else {
            System.out.println("Pedido no encontrado por producto");
        }

        // READ NAMED NATIVE QUERY
        Optional<Pedido> pedido3 = this.pedidoService.buscarPorNumeroNamedNative("NUM001");
        if (pedido3.isPresent()) {
            System.out.println(
                    "Pedido encontrado por número (Named Native Query): " + pedido3.get());
        } else {
            System.out.println("Pedido no encontrado por número (Named Native Query)");
        }   

        Optional<Pedido> pedido4 = pedidoService.buscarPorProductoNamedNative("Producto 1");
        if (pedido4.isPresent()) {
            System.out.println(
                    "Pedido encontrado por producto (Named Native Query): " + pedido4.get());
        } else {
            System.out.println("Pedido no encontrado por producto (Named Native Query)");
        }

        return 0;

    }
}
