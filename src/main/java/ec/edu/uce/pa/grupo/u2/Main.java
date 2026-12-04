package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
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

        Pedido pedido = new Pedido();
        pedido.setNumero("PED-0001");
        pedido.setFecha(LocalDateTime.now());
        pedido.setPrecio(150.00);
        pedido.setProducto("Laptop");

        this.pedidoService.guardar(pedido);


        // READ (BUSCAR)
        Optional<Pedido> pedido1 = this.pedidoService.bucarPorId(200);
        if (pedido1.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido1.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        // READ BY NUMBER
        Optional<Pedido> pedidoByNumber = this.pedidoService.bucarPorNumero("PED-0001");
        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

        // ================ READ - NATIVE QUERY =================

        // Buscar por número
        Optional<Pedido> pedidoNat = this.pedidoService.buscarPorNumeroNative("PED-0001");

        if (pedidoNat.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNat.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        // Listar todos
        List<Pedido> listPedidoNat = this.pedidoService.listarTodoNative();
        listPedidoNat.forEach(System.out::println);

        // ================ CLIENTE - JPQL =================
        Cliente cliente = new Cliente();
        cliente.setNumero("CLI-0001");
        cliente.setNombre("Joselyn");
        cliente.setCorreo("avn.ahi@gmail.com");
        cliente.setTelefono("0994777562");
        this.clienteService.guardar(cliente);

        Optional<Cliente> clientePorId = this.clienteService.buscarPorId(cliente.getId());
        if (clientePorId.isPresent()) {
            System.out.println("Cliente encontrado: " + clientePorId.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Optional<Cliente> clientePorNumero = this.clienteService.buscarPorNumero("CLI-0001");
        if (clientePorNumero.isPresent()) {
            System.out.println("Cliente encontrado por número: " + clientePorNumero.get());
        } else {
            System.out.println("Cliente no encontrado por número");
        }

        List<Cliente> clientes = this.clienteService.listarTodos();
        clientes.forEach(System.out::println);

        // ================ DETALLE PEDIDO - JPQL =================
        DetallePedido detallePedido = new DetallePedido();
        detallePedido.setNumero("DET-0001");
        detallePedido.setCantidad(1);
        detallePedido.setPrecio(100.00);
        detallePedido.setProducto("Laptop");
        this.detallePedidoService.guardar(detallePedido);

        Optional<DetallePedido> detallePorId = this.detallePedidoService.buscarPorId(detallePedido.getId());
        if (detallePorId.isPresent()) {
            System.out.println("DetallePedido encontrado: " + detallePorId.get());
        } else {
            System.out.println("DetallePedido no encontrado");
        }

        Optional<DetallePedido> detallePorNumero = this.detallePedidoService.buscarPorNumero("DET-0001");
        if (detallePorNumero.isPresent()) {
            System.out.println("DetallePedido encontrado por número: " + detallePorNumero.get());
        } else {
            System.out.println("DetallePedido no encontrado por número");
        }

        List<DetallePedido> detalles = this.detallePedidoService.listarTodos();
        detalles.forEach(System.out::println);

        // ================ ENVIO - JPQL =================
        Envio envio = new Envio();
        envio.setNumero("ENV-0001");
        envio.setPais("Ecuador");
        envio.setCiudad("Quito");
        envio.setDireccion("La Joya N° 2 - Lote 13");
        envio.setEstado("EN PROCESO");
        this.envioService.guardar(envio);

        Optional<Envio> envioPorId = this.envioService.buscarPorId(envio.getId());
        if (envioPorId.isPresent()) {
            System.out.println("Envio encontrado: " + envioPorId.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        Optional<Envio> envioPorNumero = this.envioService.buscarPorNumero("ENV-0001");
        if (envioPorNumero.isPresent()) {
            System.out.println("Envio encontrado por número: " + envioPorNumero.get());
        } else {
            System.out.println("Envio no encontrado por número");
        }

        List<Envio> envios = this.envioService.listarTodos();
        envios.forEach(System.out::println);

        // ================ PAGO - JPQL =================
        Pago pago = new Pago();
        pago.setNumero("PAG-0001");
        pago.setMetodoPago("EFECTIVO");
        pago.setMonto(150.00);
        this.pagoService.guardar(pago);

        Optional<Pago> pagoPorId = this.pagoService.buscarPorId(pago.getId());
        if (pagoPorId.isPresent()) {
            System.out.println("Pago encontrado: " + pagoPorId.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        Optional<Pago> pagoPorNumero = this.pagoService.buscarPorNumero("PAG-0001");
        if (pagoPorNumero.isPresent()) {
            System.out.println("Pago encontrado por número: " + pagoPorNumero.get());
        } else {
            System.out.println("Pago no encontrado por número");
        }

        List<Pago> pagos = this.pagoService.listarTodos();
        pagos.forEach(System.out::println);

        // ================ PRODUCTO - JPQL =================
        Producto producto = new Producto();
        producto.setNumero("PROD-0001");
        producto.setNombre("Laptop");
        producto.setDescripcion("Laptop de prueba");
        producto.setPrecio(150.00);
        this.productoService.guardar(producto);

        Optional<Producto> productoPorId = this.productoService.buscarPorId(producto.getId());
        if (productoPorId.isPresent()) {
            System.out.println("Producto encontrado: " + productoPorId.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        Optional<Producto> productoPorNumero = this.productoService.buscarPorNumero("PROD-0001");
        if (productoPorNumero.isPresent()) {
            System.out.println("Producto encontrado por número: " + productoPorNumero.get());
        } else {
            System.out.println("Producto no encontrado por número");
        }

        List<Producto> productos = this.productoService.listarTodos();
        productos.forEach(System.out::println);

        // ================ CLIENTE - NATIVE QUERY =================
        Optional<Cliente> clienteNative = this.clienteService.buscarPorNumeroNative("CLI-0001");
        clienteNative.ifPresentOrElse(
                valor -> System.out.println("Cliente encontrado con Native Query: " + valor),
                () -> System.out.println("Cliente no encontrado con Native Query"));
        this.clienteService.listarTodoNative().forEach(System.out::println);

        // ================ DETALLE PEDIDO - NATIVE QUERY =================
        Optional<DetallePedido> detalleNative = this.detallePedidoService.buscarPorNumeroNative("DET-0001");
        detalleNative.ifPresentOrElse(
                valor -> System.out.println("DetallePedido encontrado con Native Query: " + valor),
                () -> System.out.println("DetallePedido no encontrado con Native Query"));
        this.detallePedidoService.listarTodoNative().forEach(System.out::println);

        // ================ ENVIO - NATIVE QUERY =================
        Optional<Envio> envioNative = this.envioService.buscarPorNumeroNative("ENV-0001");
        envioNative.ifPresentOrElse(
                valor -> System.out.println("Envio encontrado con Native Query: " + valor),
                () -> System.out.println("Envio no encontrado con Native Query"));
        this.envioService.listarTodoNative().forEach(System.out::println);

        // ================ PAGO - NATIVE QUERY =================
        Optional<Pago> pagoNative = this.pagoService.buscarPorNumeroNative("PAG-0001");
        pagoNative.ifPresentOrElse(
                valor -> System.out.println("Pago encontrado con Native Query: " + valor),
                () -> System.out.println("Pago no encontrado con Native Query"));
        this.pagoService.listarTodoNative().forEach(System.out::println);

        // ================ PRODUCTO - NATIVE QUERY =================
        Optional<Producto> productoNative = this.productoService.buscarPorNumeroNative("PROD-0001");
        productoNative.ifPresentOrElse(
                valor -> System.out.println("Producto encontrado con Native Query: " + valor),
                () -> System.out.println("Producto no encontrado con Native Query"));
        this.productoService.listarTodoNative().forEach(System.out::println);

        return 0;

    }
}
