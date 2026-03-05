public class Clase1 {

    public int numero1;
    public int numero2;

    public static void main(String[] args) {

        Clase1 calc = new Clase1();

        calc.numero1 = 10;
        calc.numero2 = 20;

        int a = calc.numero1;
        int b = calc.numero2;

        int resultado = a + b;

        System.out.println("Resultado de la suma: " + resultado);

        int multiplicacion = a * b;
        System.out.println("Multiplicación: " + multiplicacion);
    }
}