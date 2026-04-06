package cuentas;

/**
 * Permite realizar operaciones de ingreso y retirada de saldo.
 */
public class Ccuenta {

    /** Nombre del propietario. */
    private String nombre;

    /** Identificador de la cuenta. */
    private String cuenta;

    /** Saldo disponible. */
    private double saldo;

    /** Tipo de interés. */
    private double tipoInteres;

    public Ccuenta() {
    }

    /**
     * Constructor con parámetros para inicializar una cuenta bancaria.
     *
     * @param nom  Nombre.
     * @param cue  Número cuenta.
     * @param sal  Saldo.
     * @param tipo Tipo de interés.
     */
    public Ccuenta(String nom, String cue, double sal, double tipo) {
        nombre = nom;
        cuenta = cue;
        saldo = sal;
        tipoInteres = tipo;
    }

    /**
     * Da elombre del titular de la cuenta.
     */
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene número de cuenta bancaria.
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * Establece número de cuenta bancaria.
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Obtiene el saldo actual de cuenta.
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Establece saldo de cuenta.
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Obtiene tipo de interés de cuenta.
     */
    public double getTipoInteres() {
        return tipoInteres;
    }

    /**
     * Establece tipo de interés de la cuenta.
     */
    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }

    /**
     * Devuelve saldo actual de cuenta bancaria.
     */
    public double estado() {
        return saldo;
    }

    /**
     * Ingresa una cantidad de dinero en la cuenta.
     *
     * @param cantidad Cantidad a ingresar. Debe ser > cero.
     * @throws Exception Si la cantidad es negativa.
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }

    /**
     * Retira una cantidad de dinero de la cuenta.
     *
     * @param cantidad Cantidad a retirar.
     * @throws Exception Si la cantidad es negativa o si saldo es insuficiente.
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0)
            throw new Exception("No se puede retirar una cantidad negativa");
        if (estado() < cantidad)
            throw new Exception("No hay suficiente saldo");
        saldo = saldo - cantidad;
    }
}