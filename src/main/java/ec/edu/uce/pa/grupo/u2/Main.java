package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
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
        pedido.setPrecio(10.0);
        pedido.setFecha(LocalDateTime.now());
        pedido.setNumero("NUM001");

        // READ NAMED QUERY
        pedidoService.guardar(pedido);

        // buscarPorNumeroNamed
        Optional<Pedido> pedidoPorNumero = pedidoService.buscarPorNumeroNamed("NUM001");

        if (pedidoPorNumero.isPresent()) {
            Pedido pedido1 = pedidoPorNumero.get();
            System.out.println(
                    "Pedido encontrado por número: " + pedido1.getNumero() + ", Producto: " + pedido1.getProducto());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

        // buscarPorProductoNamed
        Optional<Pedido> pedidoPorProducto = pedidoService.buscarPorProductoNamed("Producto 1");
        if (pedidoPorProducto.isPresent()) {

            Pedido pedido2 = pedidoPorProducto.get();
            System.out.println(
                    "Pedido encontrado por producto: " + pedido2.getProducto() + ", Precio: " + pedido2.getPrecio());
        } else {
            System.out.println("Pedido no encontrado por producto");
        }

        return 0;

    }
}
