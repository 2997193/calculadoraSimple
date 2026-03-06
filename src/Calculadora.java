/**
 * Clase Calculadora donde se realiza una suma y una multiplicación, y se muestra el resultado
 * @author Youssef Lamine
 * @version 1.0
 */

public class Calculadora {

    private int numero1;
    private int numero2;

    public Calculadora(int numero1, int numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    /**
     * Metodo principal donde se ejecuta
     * @param args
     */
    public static void main(String[] args) {

        Calculadora calc = new Calculadora(10,20);

        calc.setNumero1(10);
        calc.setNumero2(20);

        int a = calc.getNumero1();
        int b = calc.getNumero2();

        int resultado = suma(calc, b);

        System.out.println("Resultado de la suma: " + resultado);

        int multiplicacion = a * b;
        System.out.println("Multiplicación: " + multiplicacion);
    }

    /**
     * Método que procesa los valores que recibe el contructor y los almacena tras hacer la suma en la cariable resultado, devuelve este resultado en tipo int.
     * @param calc
     * @param b
     * @return
     */
    public static int suma(Calculadora calc, int b) {
        int resultado = calc.getNumero1() + b;
        return resultado;
    }

    public int getNumero1() {
        return numero1;
    }

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;
    }
}