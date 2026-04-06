package cuentas;

/**
 * Clase principal del proyecto Deposito.
 */
public class Main {

    /**
     * Metodo principal. Crea una cuenta y hace las operaciones.
     *
     * @param args Argumentos linea comandos.
     */
    public static void main(String[] args) {
        Ccuenta cuenta1;
        cuenta1 = new Ccuenta("Antonio Lopez", "1000-2365-85-1230456789", 2500, 0);
        operativa_cuenta(cuenta1, 2300);
    }

    /**
     * Realiza operaciones de consulta, retirada o ingreso sobre una cuenta.
     *
     * @param cuenta1  Objeto CCuenta en el que se hacen las operaciones.
     * @param cantidad Cantidad utilizada en operaciones.
     */
    public static void operativa_cuenta(Ccuenta cuenta1, float cantidad) {
        double saldoActual;
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es " + saldoActual);

        try {
            cuenta1.retirar(cantidad);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }

        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(cantidad);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }
    }
}