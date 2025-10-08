public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce el primer número: ");
        double n1 = Double.parseDouble(System.console().readLine());
        System.out.print("Introduce el segundo número: ");
        double n2 = Double.parseDouble(System.console().readLine());

        System.out.printf("%.3f + %.3f = %.4f %n", n1, n2, (n1 + n2));
        System.out.printf("%.3f - %.3f = %.4f %n", n1, n2, (n1 - n2));
        System.out.printf("%.3f * %.3f = %.4f %n", n1, n2, (n1 * n2));
        System.out.printf("%.3f / %.3f = %.4f %n", n1, n2, (n1 / n2));

    }
}
