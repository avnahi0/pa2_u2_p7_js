package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.application.ClienteService;
import ec.edu.uce.pa.grupo.u2.pedido.application.DetallePedidoService;
import ec.edu.uce.pa.grupo.u2.pedido.application.EnvioService;
import ec.edu.uce.pa.grupo.u2.pedido.application.PagoService;
import ec.edu.uce.pa.grupo.u2.pedido.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedido.application.ProductoService;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private DetallePedidoService detallePedidoService;

    @Inject
    private EnvioService envioService;

    @Inject
    private PagoService pagoService;

    @Inject
    private ProductoService productoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("\nHello, Quarkus!\n");

        // PEDIDO
        // CREATE (INSERT)
        Pedido pedido = new Pedido();
        pedido.setNumero("PED-0001");
        pedido.setProducto("Producto de prueba2");
        pedido.setPrecio(100.00);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);

        // READ (BUSCAR POR ID)
        Optional<Pedido> pedido1 = this.pedidoService.buscarPorId(pedido.getId());
        System.out.println("Pedido encontrado: " + pedido1.orElse(null) + "\n");

        // READ BY NUMBER
        Optional<Pedido> pedidoPorNumero = this.pedidoService.buscarPorNumero("PED-0001");
        System.out.println("Pedido encontrado por número: " + pedidoPorNumero.orElse(null) + "\n");

        // READ ALL
        System.out.println("Lista de pedidos: " + this.pedidoService.listarTodos() + "\n");

        // UPDATE (ACTUALIZAR)
        if (pedido1.isPresent()) {
            Pedido pedidoActualizar = pedido1.get();
            pedidoActualizar.setPrecio(200.00);
            this.pedidoService.actualizar(pedidoActualizar);
        }

        Optional<Pedido> pedido2 = this.pedidoService.buscarPorId(pedido.getId());
        System.out.println("Pedido actualizado: " + pedido2.orElse(null) + "\n");

        // DELETE (ELIMINAR)
        this.pedidoService.eliminar(pedido.getId());
        System.out.println("Pedido eliminado (id=" + pedido.getId() + "): "
                + this.pedidoService.buscarPorId(pedido.getId()).orElse(null) + "\n");


        // CLIENTE
        // CREATE (INSERT)
        Cliente cliente = new Cliente();
        cliente.setNumero("CLI-0001");
        cliente.setNombre("Joselyn");
        cliente.setCorreo("avn.ahi@gmail.com");
        cliente.setTelefono("0994777562");
        this.clienteService.guardar(cliente);

        // READ (BUSCAR POR ID)
        Optional<Cliente> cliente1 = this.clienteService.buscarPorId(cliente.getId());
        System.out.println("Cliente encontrado: " + cliente1.orElse(null) + "\n");

        // READ BY NUMBER
        Optional<Cliente> clientePorNumero = this.clienteService.buscarPorNumero("CLI-0001");
        System.out.println("Cliente encontrado por número: " + clientePorNumero.orElse(null) + "\n");

        // READ ALL
        System.out.println("Lista de clientes: " + this.clienteService.listarTodos() + "\n");

        // UPDATE (ACTUALIZAR)
        if (cliente1.isPresent()) {
            Cliente clienteActualizar = cliente1.get();
            clienteActualizar.setNombre("Joselyn Anahi");
            this.clienteService.actualizar(clienteActualizar);
        }

        Optional<Cliente> cliente2 = this.clienteService.buscarPorId(cliente.getId());
        System.out.println("Cliente actualizado: " + cliente2.orElse(null) + "\n");

        // DELETE (ELIMINAR)
        this.clienteService.eliminar(cliente.getId());
        System.out.println("Cliente eliminado (id=" + cliente.getId() + "): "
                + this.clienteService.buscarPorId(cliente.getId()).orElse(null) + "\n");


        // DETALLE PEDIDO
        // CREATE (INSERT)
        DetallePedido detallePedido = new DetallePedido();
        detallePedido.setNumero("DET-0001");
        detallePedido.setCantidad(1);
        detallePedido.setPrecio(100.00);
        detallePedido.setProducto("Producto de prueba");
        this.detallePedidoService.guardar(detallePedido);

        // READ (BUSCAR POR ID)
        Optional<DetallePedido> detallePedido1 = this.detallePedidoService.buscarPorId(detallePedido.getId());
        System.out.println("Detalle pedido encontrado: " + detallePedido1.orElse(null) + "\n");

        // READ BY NUMBER
        Optional<DetallePedido> detallePorNumero = this.detallePedidoService.buscarPorNumero("DET-0001");
        System.out.println("Detalle pedido encontrado por número: " + detallePorNumero.orElse(null) + "\n");

        // READ ALL
        System.out.println("Lista de detalles: " + this.detallePedidoService.listarTodos() + "\n");

        // UPDATE (ACTUALIZAR)
        if (detallePedido1.isPresent()) {
            DetallePedido detalleActualizar = detallePedido1.get();
            detalleActualizar.setCantidad(2);
            this.detallePedidoService.actualizar(detalleActualizar);
        }

        Optional<DetallePedido> detallePedido2 = this.detallePedidoService.buscarPorId(detallePedido.getId());
        System.out.println("Detalle pedido actualizado: " + detallePedido2.orElse(null) + "\n");

        // DELETE (ELIMINAR)
        this.detallePedidoService.eliminar(detallePedido.getId());
        System.out.println("Detalle pedido eliminado (id=" + detallePedido.getId() + "): "
                + this.detallePedidoService.buscarPorId(detallePedido.getId()).orElse(null) + "\n");


        // ENVIO
        // CREATE (INSERT)
        Envio envio = new Envio();
        envio.setNumero("ENV-0001");
        envio.setPais("Ecuador");
        envio.setCiudad("Quito");
        envio.setDireccion("La Joya N° 2 - Lote 13");
        envio.setEstado("EN PROCESO");
        this.envioService.guardar(envio);

        // READ (BUSCAR POR ID)
        Optional<Envio> envio1 = this.envioService.buscarPorId(envio.getId());
        System.out.println("Envio encontrado: " + envio1.orElse(null) + "\n");

        // READ BY NUMBER
        Optional<Envio> envioPorNumero = this.envioService.buscarPorNumero("ENV-0001");
        System.out.println("Envio encontrado por número: " + envioPorNumero.orElse(null) + "\n");

        // READ ALL
        System.out.println("Lista de envios: " + this.envioService.listarTodos() + "\n");

        // UPDATE (ACTUALIZAR)
        if (envio1.isPresent()) {
            Envio envioActualizar = envio1.get();
            envioActualizar.setEstado("ENTREGADO");
            this.envioService.actualizar(envioActualizar);
        }

        Optional<Envio> envio2 = this.envioService.buscarPorId(envio.getId());
        System.out.println("Envio actualizado: " + envio2.orElse(null) + "\n");

        // DELETE (ELIMINAR)
        this.envioService.eliminar(envio.getId());
        System.out.println("Envio eliminado (id=" + envio.getId() + "): "
                + this.envioService.buscarPorId(envio.getId()).orElse(null) + "\n");


        // PAGO
        // CREATE (INSERT)
        Pago pago = new Pago();
        pago.setNumero("PAG-0001");
        pago.setMetodoPago("EFECTIVO");
        pago.setMonto(100.00);
        this.pagoService.guardar(pago);

        // READ (BUSCAR POR ID)
        Optional<Pago> pago1 = this.pagoService.buscarPorId(pago.getId());
        System.out.println("Pago encontrado: " + pago1.orElse(null) + "\n");

        // READ BY NUMBER
        Optional<Pago> pagoPorNumero = this.pagoService.buscarPorNumero("PAG-0001");
        System.out.println("Pago encontrado por número: " + pagoPorNumero.orElse(null) + "\n");

        // READ ALL
        System.out.println("Lista de pagos: " + this.pagoService.listarTodos() + "\n");

        // UPDATE (ACTUALIZAR)
        if (pago1.isPresent()) {
            Pago pagoActualizar = pago1.get();
            pagoActualizar.setMonto(200.00);
            this.pagoService.actualizar(pagoActualizar);
        }

        Optional<Pago> pago2 = this.pagoService.buscarPorId(pago.getId());
        System.out.println("Pago actualizado: " + pago2.orElse(null) + "\n");

        // DELETE (ELIMINAR)
        this.pagoService.eliminar(pago.getId());
        System.out.println("Pago eliminado (id=" + pago.getId() + "): "
                + this.pagoService.buscarPorId(pago.getId()).orElse(null) + "\n");


        // PRODUCTO
        // CREATE (INSERT)
        Producto producto = new Producto();
        producto.setNumero("PROD-0001");
        producto.setNombre("Producto de Prueba");
        producto.setDescripcion("Primer producto en la base de datos");
        producto.setPrecio(100.00);
        this.productoService.guardar(producto);

        // READ (BUSCAR POR ID)
        Optional<Producto> producto1 = this.productoService.buscarPorId(producto.getId());
        System.out.println("Producto encontrado: " + producto1.orElse(null) + "\n");

        // READ BY NUMBER
        Optional<Producto> productoPorNumero = this.productoService.buscarPorNumero("PROD-0001");
        System.out.println("Producto encontrado por número: " + productoPorNumero.orElse(null) + "\n");

        // READ ALL
        System.out.println("Lista de productos: " + this.productoService.listarTodos() + "\n");

        // UPDATE (ACTUALIZAR)
        if (producto1.isPresent()) {
            Producto productoActualizar = producto1.get();
            productoActualizar.setPrecio(200.00);
            this.productoService.actualizar(productoActualizar);
        }

        Optional<Producto> producto2 = this.productoService.buscarPorId(producto.getId());
        System.out.println("Producto actualizado: " + producto2.orElse(null) + "\n");

        // DELETE (ELIMINAR)
        this.productoService.eliminar(producto.getId());
        System.out.println("Producto eliminado (id=" + producto.getId() + "): "
                + this.productoService.buscarPorId(producto.getId()).orElse(null) + "\n");

        return 0;
    }
}