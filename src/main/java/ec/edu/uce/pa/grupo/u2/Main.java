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

                // READ - NATIVE QUERY
                System.out.println("\n--- BUSCAR POR NUMERO NATIVE ---");

                Optional<Pedido> pedidoNative = this.pedidoService
                                .buscarPorNumeroNative("NUM001");

                if (pedidoNative.isPresent()) {
                        System.out.println("Pedido encontrado: " + pedidoNative.get().getProducto());
                } else {
                        System.out.println("Pedido no encontrado");
                }

                // READ ALL - NATIVE QUERY
                System.out.println("\n--- LISTAR TODO NATIVE ---");

                List<Pedido> pedidos = this.pedidoService.listarTodoNative();

                pedidos.forEach(System.out::println);

                // READ - NAMED QUERY
                System.out.println("\n--- BUSCAR POR NUMERO NAMED ---");

                Optional<Pedido> pedidoNamed = this.pedidoService
                                .buscarPorNumeroNamed("NUM001");

                if (pedidoNamed.isPresent()) {
                        System.out.println("Pedido encontrado: " + pedidoNamed.get().getProducto());
                } else {
                        System.out.println("Pedido no encontrado");
                }

                // READ POR PRODUCTO - NAMED QUERY
                System.out.println("\n--- BUSCAR POR PRODUCTO NAMED ---");

                Optional<Pedido> productoNamed = this.pedidoService
                                .buscarPorProductoNamed("Producto 1");

                if (productoNamed.isPresent()) {
                        System.out.println("Pedido encontrado: " + productoNamed.get().getProducto());
                } else {
                        System.out.println("Pedido no encontrado");
                }

                return 0;
        }
}
