public class Calculadora {
    public static int sumar(int a, int b) { return a + b; }
    public static int restar(int a, int b) { return a - b; }
    public static int multiplicar(int a, int b) { return a * b; }

    public static double dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        System.out.println("Calculadora v3");
        int a = 10, b = 5;
        System.out.println(a + " + " + b + " = " + sumar(a, b));
        System.out.println(a + " - " + b + " = " + restar(a, b));
        System.out.println(a + " * " + b + " = " + multiplicar(a, b));
        System.out.println(a + " / " + b + " = " + dividir(a, b));
        try {
            dividir(a, 0);
        } catch (ArithmeticException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
}
