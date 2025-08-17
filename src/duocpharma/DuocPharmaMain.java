package duocpharma;

import duocpharma.entidades.Cliente;
import duocpharma.entidades.Medicamento;
import duocpharma.entidades.ProveedorFarmaceutico;
import duocpharma.entidades.SistemaInventarios;
import java.time.LocalDate;
import java.time.Month;

/**
 *
 * @author Gabote
 */
public class DuocPharmaMain {

    public static void main(String[] args) {

        Medicamento paracetamol = new Medicamento("M-001", "Paracetamol 500mg", "Analgésico", 5, LocalDate.of(2027, Month.MARCH, 13));
        Cliente gabriel = new Cliente("C-100", "Gabriel Serrano", null);
        ProveedorFarmaceutico acme = new ProveedorFarmaceutico("P-77", "ACME Pharma", null);
        SistemaInventarios sistema = new SistemaInventarios();

        // Marcar último suministro del proveedor (sin lógica, solo asignación)
        acme.setMedicamentoSuministrado(paracetamol.getNombre());

        // Registrar en el sistema “lo actual”
        sistema.registrarProveedor(acme);
        sistema.registrarMedicamento(paracetamol);
        sistema.registrarCliente(gabriel);

        // Compra (secuencial, sin validaciones)
        gabriel.realizarCompra(paracetamol);

        // Generar “informe” simple (solo muestra el estado actual)
        sistema.generarInformeVentas();

        // Devolución (solo borra la marca en el cliente)
        gabriel.devolverMedicamento(paracetamol);
        
        // Estado final rápido
        System.out.println("Stock de " + paracetamol.getNombre() + ": " + paracetamol.getStock());
        System.out.println("Último medicamento de " + gabriel.getNombre() + ": " + gabriel.getMedicamentoAdquirido());
        System.out.println("Último suministrado por " + acme.getNombre() + ": " + acme.getMedicamentoSuministrado());
    }

}
