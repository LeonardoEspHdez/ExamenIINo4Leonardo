package exameniino4leonardo;

/**
 * @author Leonardo Esparza Hernández v1.0 Fecha: 31/10/2025 Clase ControlCedito
 * donde se declaran mis campos, mi constructor y mi método el cual voy a llamar
 * en el main principal.
 */
public class ControlCredito {

    // Declaración de mis campos.
    private int numeroCuenta;
    private double saldoInicial;
    private double cargos;
    private double credito;
    private double limiteCredito;
    private double nuevoSaldo;

    // Constructor donde asigno cada parámetro a su respactivo campo.
    public ControlCredito(int numeroCuenta, double saldoInicial, double cargos, double credito, double limiteCredito) {
        this.numeroCuenta = numeroCuenta;
        this.saldoInicial = saldoInicial;
        this.cargos = cargos;
        this.credito = credito;
        this.limiteCredito = limiteCredito;
    }

    /**
     * @return Método que no recibe ningún parámetro, calcula el nuevo saldo y
     * hace una comparación y luego retorna el mensaje correspondiente.
     */
    public String evaluarCredito() {
        nuevoSaldo = saldoInicial + cargos - credito;
        return (nuevoSaldo > limiteCredito ? "El cliente excedio el limite de credito" : "El cliente no excedio el limite de credito");
    }

}
