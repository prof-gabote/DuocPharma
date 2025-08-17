package duocpharma.entidades;

/**
 *
 * @author Gabote
 */
public class SistemaInventarios {

    public String medicamentoActual;
    public String clienteActual;
    public String proveedorActual;

    public void registrarMedicamento(Medicamento medicamento) {
        this.medicamentoActual = medicamento.getNombre();
    }

    public void registrarCliente(Cliente cliente) {
        this.clienteActual = cliente.getNombre();
    }

    public void registrarProveedor(ProveedorFarmaceutico proveedor) {
        this.proveedorActual = proveedor.getNombre();
    }

    // generarInformeVentas(): aquí solo imprimimos el “estado actual”
    public void generarInformeVentas() {
        System.out.println("=== INFORME VENTAS (estado actual) ===");
        System.out.println("Medicamento actual: " + medicamentoActual);
        System.out.println("Cliente actual: " + clienteActual);
        System.out.println("Proveedor actual: " + proveedorActual);
        System.out.println("======================================");
    }
}
