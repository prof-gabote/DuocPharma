package duocpharma.entidades;

/**
 *
 * @author Gabote
 */
public class Cliente {

    private String numeroCliente;
    private String nombre;
    private String medicamentoAdquirido;

    public Cliente() {
    }

    public Cliente(String numeroCliente, String nombre, String medicamentoAdquirido) {
        this.numeroCliente = numeroCliente;
        this.nombre = nombre;
        this.medicamentoAdquirido = medicamentoAdquirido;
    }

    public String getNumeroCliente() {
        return numeroCliente;
    }

    public void setNumeroCliente(String numeroCliente) {
        this.numeroCliente = numeroCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMedicamentoAdquirido() {
        return medicamentoAdquirido;
    }

    public void setMedicamentoAdquirido(String medicamentoAdquirido) {
        this.medicamentoAdquirido = medicamentoAdquirido;
    }

    @Override
    public String toString() {
        return "Cliente{" + "numeroCliente=" + numeroCliente + ", nombre=" + nombre + ", medicamentoAdquirido=" + medicamentoAdquirido + '}';
    }

    public void realizarCompra(Medicamento medicamento) {
        this.medicamentoAdquirido = medicamento.getNombre();
        medicamento.vender(this);
    }

    public void devolverMedicamento(Medicamento medicamento) {
        this.medicamentoAdquirido = null;
        medicamento.devolver(this);
    }
}
