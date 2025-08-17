/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duocpharma;

import duocpharma.entidades.Cliente;
import duocpharma.entidades.Medicamento;
import duocpharma.entidades.ProveedorFarmaceutico;
import duocpharma.entidades.SistemaInventarios;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author Gabote
 */
public class DuocPharmaMainMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Entidades iniciales (vacías)
        Medicamento medicamento = new Medicamento("M-001", "Paracetamol 500mg", "Analgésico", 5, LocalDate.now());
        Cliente cliente = new Cliente("C-100", "Cliente Demo", null);
        ProveedorFarmaceutico proveedor = new ProveedorFarmaceutico("P-77", "Proveedor Demo", null);
        SistemaInventarios sistema = new SistemaInventarios();

        // Registrar en sistema
        sistema.registrarMedicamento(medicamento);
        sistema.registrarCliente(cliente);
        sistema.registrarProveedor(proveedor);

        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=== MENU SISTEMA INVENTARIO ===");
            System.out.println("1. Realizar compra");
            System.out.println("2. Devolver medicamento");
            System.out.println("3. Mostrar informe ventas");
            System.out.println("4. Mostrar stock actual");
            System.out.println("5. Registrar nuevo medicamento");
            System.out.println("6. Registrar nuevo cliente");
            System.out.println("7. Registrar nuevo proveedor");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            if (opcion == 1) {
                cliente.realizarCompra(medicamento);
                System.out.println(cliente.getNombre() + " compró " + medicamento.getNombre());
            } else if (opcion == 2) {
                cliente.devolverMedicamento(medicamento);
                System.out.println(cliente.getNombre() + " devolvió su último medicamento.");
            } else if (opcion == 3) {
                sistema.generarInformeVentas();
            } else if (opcion == 4) {
                System.out.println("Stock de " + medicamento.getNombre() + ": " + medicamento.getStock());
            } else if (opcion == 5) {
                // Registrar nuevo medicamento (sobrescribe el anterior)
                System.out.print("Código: ");
                String cod = sc.nextLine();
                System.out.print("Nombre: ");
                String nom = sc.nextLine();
                System.out.print("Tipo: ");
                String tipo = sc.nextLine();
                System.out.print("Stock: ");
                int st = sc.nextInt();
                sc.nextLine(); // limpiar buffer
                medicamento = new Medicamento(cod, nom, tipo, st, LocalDate.now());
                sistema.registrarMedicamento(medicamento);
                System.out.println("Medicamento registrado: " + medicamento.getNombre());
            } else if (opcion == 6) {
                // Registrar nuevo cliente (sobrescribe el anterior)
                System.out.print("Número Cliente: ");
                String numC = sc.nextLine();
                System.out.print("Nombre Cliente: ");
                String nomC = sc.nextLine();
                cliente = new Cliente(numC, nomC, null);
                sistema.registrarCliente(cliente);
                System.out.println("Cliente registrado: " + cliente.getNombre());
            } else if (opcion == 7) {
                // Registrar nuevo proveedor (sobrescribe el anterior)
                System.out.print("Código Proveedor: ");
                String codP = sc.nextLine();
                System.out.print("Nombre Proveedor: ");
                String nomP = sc.nextLine();
                proveedor = new ProveedorFarmaceutico(codP, nomP, null);
                sistema.registrarProveedor(proveedor);
                System.out.println("Proveedor registrado: " + proveedor.getNombre());
            } else if (opcion == 0) {
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }

}
