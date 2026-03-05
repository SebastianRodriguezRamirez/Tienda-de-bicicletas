package com.sena.tienda.consola;

import com.sena.tienda.model.Bicicleta;
import com.sena.tienda.model.Cliente;
import com.sena.tienda.model.Venta;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * ============================================================
 * CLASE PEDAGÓGICA SENA: SistemaTienda
 * ============================================================
 * Demuestra la lógica con: while, switch, ArrayList.
 * Adaptada al diagrama de BD:
 *   - Cliente usa clienteId (Long autoincremental) como PK
 *   - Bicicleta usa idBicicleta como PK
 *   - Venta referencia al cliente completo
 * ============================================================
 */
public class SistemaTienda {

    // ========== LISTAS EN MEMORIA (ArrayList temporal) ==========
    private static ArrayList<Bicicleta> listaBicicletas = new ArrayList<>();
    private static ArrayList<Cliente>   listaClientes   = new ArrayList<>();
    private static ArrayList<Venta>     listaVentas     = new ArrayList<>();

    // Simuladores de PK autoincremental (igual que hace MySQL)
    private static long contadorBicicletas = 1;
    private static long contadorClientes   = 1;
    private static long contadorVentas     = 1;

    private static Scanner scanner = new Scanner(System.in);

    // ============================================================
    // MAIN
    // ============================================================
    public static void main(String[] args) {

        cargarDatosEjemplo();

        boolean continuar = true;

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║   SISTEMA TIENDA DE BICICLETAS SENA  ║");
        System.out.println("╚══════════════════════════════════════╝");

        // ========== BUCLE PRINCIPAL (while) ==========
        while (continuar) {

            System.out.println("\n┌─────────────── MENÚ PRINCIPAL ───────────────┐");
            System.out.println("│  1. Registrar Bicicleta                       │");
            System.out.println("│  2. Listar Bicicletas                         │");
            System.out.println("│  3. Buscar Bicicleta por Código               │");
            System.out.println("│  4. Registrar Cliente                         │");
            System.out.println("│  5. Listar Clientes                           │");
            System.out.println("│  6. Buscar Cliente por Documento              │");
            System.out.println("│  7. Registrar Venta                           │");
            System.out.println("│  8. Listar Ventas                             │");
            System.out.println("│  0. Salir                                     │");
            System.out.println("└───────────────────────────────────────────────┘");
            System.out.print("  Seleccione una opción: ");

            int opcion = leerEntero();

            // ========== SELECCIÓN DE OPCIÓN (switch) ==========
            switch (opcion) {
                case 1:  registrarBicicleta();      break;
                case 2:  listarBicicletas();        break;
                case 3:  buscarBicicletaCodigo();   break;
                case 4:  registrarCliente();        break;
                case 5:  listarClientes();          break;
                case 6:  buscarClienteDocumento();  break;
                case 7:  registrarVenta();          break;
                case 8:  listarVentas();            break;
                case 0:
                    System.out.println("\n👋 ¡Hasta pronto!");
                    continuar = false;
                    break;
                default:
                    System.out.println("⚠️  Opción no válida.");
            }
        }
        scanner.close();
    }

    // ============================================================
    // 1. REGISTRAR BICICLETA
    // ============================================================
    private static void registrarBicicleta() {
        System.out.println("\n--- REGISTRAR BICICLETA ---");

        System.out.print("Código único: ");
        String codigo = scanner.nextLine().trim();

        if (buscarBicicletaEnLista(codigo) != null) {
            System.out.println("❌ ERROR: Ya existe una bicicleta con ese código.");
            return;
        }

        System.out.print("Marca: ");   String marca  = scanner.nextLine().trim();
        System.out.print("Modelo: ");  String modelo = scanner.nextLine().trim();
        System.out.print("Tipo (MTB/Ruta/Urbana): "); String tipo = scanner.nextLine().trim();
        System.out.print("Precio: $"); double precio = leerDecimal();

        // Setters (encapsulamiento)
        Bicicleta b = new Bicicleta();
        b.setIdBicicleta(contadorBicicletas++);
        b.setCodigo(codigo);
        b.setMarca(marca);
        b.setModelo(modelo);
        b.setTipo(tipo);
        b.setPrecio(BigDecimal.valueOf(precio));

        listaBicicletas.add(b);
        System.out.println("✅ Bicicleta registrada. id_bicicleta=" + b.getIdBicicleta());
    }

    // ============================================================
    // 2. LISTAR BICICLETAS (ArrayList + for-each)
    // ============================================================
    private static void listarBicicletas() {
        System.out.println("\n--- BICICLETAS (" + listaBicicletas.size() + ") ---");
        if (listaBicicletas.isEmpty()) { System.out.println("⚠️  Sin registros."); return; }

        System.out.printf("%-5s %-10s %-12s %-15s %-8s %14s%n",
                "ID", "CÓDIGO", "MARCA", "MODELO", "TIPO", "PRECIO");
        System.out.println("─".repeat(70));

        for (Bicicleta b : listaBicicletas) {
            System.out.printf("%-5d %-10s %-12s %-15s %-8s %,14.2f%n",
                    b.getIdBicicleta(), b.getCodigo(), b.getMarca(),
                    b.getModelo(), b.getTipo(), b.getPrecio().doubleValue());
        }
    }

    // ============================================================
    // 3. BUSCAR BICICLETA POR CÓDIGO
    // ============================================================
    private static void buscarBicicletaCodigo() {
        System.out.print("\nCódigo a buscar: ");
        String codigo = scanner.nextLine().trim();
        Bicicleta b = buscarBicicletaEnLista(codigo);

        if (b != null) {
            System.out.println("✅ Encontrada:");
            System.out.println("   id_bicicleta : " + b.getIdBicicleta());
            System.out.println("   Código       : " + b.getCodigo());
            System.out.println("   Marca        : " + b.getMarca());
            System.out.println("   Modelo       : " + b.getModelo());
            System.out.println("   Tipo         : " + b.getTipo());
            System.out.printf( "   Precio       : $%,.2f%n", b.getPrecio().doubleValue());
        } else {
            System.out.println("❌ No se encontró: " + codigo);
        }
    }

    // ============================================================
    // 4. REGISTRAR CLIENTE
    // ============================================================
    private static void registrarCliente() {
        System.out.println("\n--- REGISTRAR CLIENTE ---");

        System.out.print("Documento (cédula/NIT): ");
        String documento = scanner.nextLine().trim();

        if (buscarClienteDocumentoEnLista(documento) != null) {
            System.out.println("❌ ERROR: Ya existe un cliente con ese documento.");
            return;
        }

        System.out.print("Nombre completo: "); String nombre   = scanner.nextLine().trim();
        System.out.print("Teléfono: ");        String telefono = scanner.nextLine().trim();

        // Setters (encapsulamiento — clienteId lo asigna automáticamente MySQL en BD real)
        Cliente c = new Cliente();
        c.setClienteId(contadorClientes++);
        c.setDocumento(documento);
        c.setNombre(nombre);
        c.setTelefono(telefono);

        listaClientes.add(c);
        System.out.println("✅ Cliente registrado. cliente_id=" + c.getClienteId());
    }

    // ============================================================
    // 5. LISTAR CLIENTES
    // ============================================================
    private static void listarClientes() {
        System.out.println("\n--- CLIENTES (" + listaClientes.size() + ") ---");
        if (listaClientes.isEmpty()) { System.out.println("⚠️  Sin registros."); return; }

        System.out.printf("%-5s %-15s %-28s %-15s%n",
                "ID", "DOCUMENTO", "NOMBRE", "TELÉFONO");
        System.out.println("─".repeat(65));

        for (Cliente c : listaClientes) {
            System.out.printf("%-5d %-15s %-28s %-15s%n",
                    c.getClienteId(), c.getDocumento(), c.getNombre(), c.getTelefono());
        }
    }

    // ============================================================
    // 6. BUSCAR CLIENTE POR DOCUMENTO
    // ============================================================
    private static void buscarClienteDocumento() {
        System.out.print("\nDocumento a buscar: ");
        String doc = scanner.nextLine().trim();
        Cliente c = buscarClienteDocumentoEnLista(doc);

        if (c != null) {
            System.out.println("✅ Encontrado:");
            System.out.println("   cliente_id : " + c.getClienteId());
            System.out.println("   Documento  : " + c.getDocumento());
            System.out.println("   Nombre     : " + c.getNombre());
            System.out.println("   Teléfono   : " + c.getTelefono());
        } else {
            System.out.println("❌ No se encontró documento: " + doc);
        }
    }

    // ============================================================
    // 7. REGISTRAR VENTA (validaciones con if)
    // ============================================================
    private static void registrarVenta() {
        System.out.println("\n--- REGISTRAR VENTA ---");

        // --- Validación cliente por cliente_id ---
        System.out.print("cliente_id del cliente: ");
        long clienteId = leerLong();

        Cliente cliente = buscarClientePorIdEnLista(clienteId);
        if (cliente == null) {
            System.out.println("❌ ERROR: No existe cliente con cliente_id=" + clienteId);
            return;
        }

        // --- Validación bicicleta por código ---
        System.out.print("Código de la bicicleta: ");
        String codigo = scanner.nextLine().trim();

        Bicicleta bicicleta = buscarBicicletaEnLista(codigo);
        if (bicicleta == null) {
            System.out.println("❌ ERROR: No existe bicicleta con código '" + codigo + "'");
            return;
        }

        // --- Validación de cantidad ---
        System.out.print("Cantidad: ");
        int cantidad = leerEntero();

        if (cantidad <= 0) {
            System.out.println("❌ ERROR: La cantidad debe ser mayor a cero.");
            return;
        }

        // Simulación de stock (en BD real se consulta la tabla Inventario)
        int stockSimulado = 10;
        if (cantidad > stockSimulado) {
            System.out.println("❌ ERROR: Stock insuficiente. Disponible: "
                    + stockSimulado + " | Solicitado: " + cantidad);
            return;
        }

        // --- Cálculo: subtotal = precio × cantidad ---
        BigDecimal total = bicicleta.getPrecio().multiply(BigDecimal.valueOf(cantidad));

        Venta venta = new Venta(cliente);
        venta.setIdVenta(contadorVentas++);
        venta.setTotal(total);

        listaVentas.add(venta);

        System.out.println("\n✅ Venta registrada exitosamente.");
        System.out.println("   id_venta   : " + venta.getIdVenta());
        System.out.println("   Cliente    : " + cliente.getNombre()
                + " (id=" + cliente.getClienteId() + ")");
        System.out.println("   Bicicleta  : " + bicicleta.getMarca() + " " + bicicleta.getModelo());
        System.out.println("   Cantidad   : " + cantidad);
        System.out.printf( "   Total      : $%,.2f%n", total.doubleValue());
    }

    // ============================================================
    // 8. LISTAR VENTAS
    // ============================================================
    private static void listarVentas() {
        System.out.println("\n--- VENTAS (" + listaVentas.size() + ") ---");
        if (listaVentas.isEmpty()) { System.out.println("⚠️  Sin registros."); return; }

        System.out.printf("%-8s %-28s %-22s %15s%n",
                "ID_VENTA", "CLIENTE", "FECHA", "TOTAL");
        System.out.println("─".repeat(78));

        for (Venta v : listaVentas) {
            System.out.printf("%-8d %-28s %-22s %,15.2f%n",
                    v.getIdVenta(),
                    v.getCliente().getNombre(),
                    v.getFecha().toString().substring(0, 19),
                    v.getTotal().doubleValue());
        }
    }

    // ============================================================
    // MÉTODOS AUXILIARES DE BÚSQUEDA EN ArrayList
    // ============================================================

    private static Bicicleta buscarBicicletaEnLista(String codigo) {
        for (Bicicleta b : listaBicicletas) {
            if (b.getCodigo().equalsIgnoreCase(codigo)) return b;
        }
        return null;
    }

    private static Cliente buscarClienteDocumentoEnLista(String documento) {
        for (Cliente c : listaClientes) {
            if (c.getDocumento().equals(documento)) return c;
        }
        return null;
    }

    private static Cliente buscarClientePorIdEnLista(long id) {
        for (Cliente c : listaClientes) {
            if (c.getClienteId() == id) return c;
        }
        return null;
    }

    // ============================================================
    // DATOS DE EJEMPLO
    // ============================================================
    private static void cargarDatosEjemplo() {
        Bicicleta b1 = new Bicicleta("BIC-001","Marlin 5","Trek",new BigDecimal("1500000"),"MTB");
        b1.setIdBicicleta(contadorBicicletas++);
        Bicicleta b2 = new Bicicleta("BIC-002","Talon 3","Giant",new BigDecimal("1200000"),"MTB");
        b2.setIdBicicleta(contadorBicicletas++);
        listaBicicletas.add(b1);
        listaBicicletas.add(b2);

        Cliente c1 = new Cliente("1234567890","Ana García","3001234567");
        c1.setClienteId(contadorClientes++);
        Cliente c2 = new Cliente("9876543210","Carlos Martínez","3109876543");
        c2.setClienteId(contadorClientes++);
        listaClientes.add(c1);
        listaClientes.add(c2);

        System.out.println("📦 Datos de ejemplo cargados.");
    }

    // ============================================================
    // UTILIDADES
    // ============================================================
    private static int leerEntero() {
        while (true) {
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("⚠️  Número entero: "); }
        }
    }

    private static long leerLong() {
        while (true) {
            try { return Long.parseLong(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("⚠️  Número válido: "); }
        }
    }

    private static double leerDecimal() {
        while (true) {
            try { return Double.parseDouble(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("⚠️  Número decimal: "); }
        }
    }
}