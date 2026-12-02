import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Circulo circulo = new Circulo("rojo", 5);
        Rectangulo rectangulo = new Rectangulo("azul", 4, 6);
        Triangulo triangulo = new Triangulo("verde", 3, 4, 5);

        System.out.println("=== Figuras creadas ===");
        System.out.println(circulo.obtenerDescripcion());
        System.out.println(rectangulo.obtenerDescripcion());
        System.out.println(triangulo.obtenerDescripcion());

        System.out.println("\n=== Cálculos individuales ===");
        System.out.println("Círculo de radio " + circulo.getRadio()
                + " -> Área: " + formatear(circulo.calcularArea())
                + " | Perímetro: " + formatear(circulo.calcularPerimetro()));
        System.out.println("Rectángulo de " + rectangulo.getBase() + " x " + rectangulo.getAltura()
                + " -> Área: " + formatear(rectangulo.calcularArea())
                + " | Perímetro: " + formatear(rectangulo.calcularPerimetro()));
        System.out.println("Triángulo de lados " + triangulo.getLado1() + ", " + triangulo.getLado2()
                + " y " + triangulo.getLado3()
                + " -> Área: " + formatear(triangulo.calcularArea())
                + " | Perímetro: " + formatear(triangulo.calcularPerimetro()));

        System.out.println("\n=== Procesamiento polimórfico ===");
        FiguraGeometrica[] figuras = {circulo, rectangulo, triangulo};
        double areaTotal = 0;
        double perimetroTotal = 0;
        for (FiguraGeometrica figura : figuras) {
            System.out.println(figura.obtenerDescripcion());
            areaTotal += figura.calcularArea();
            perimetroTotal += figura.calcularPerimetro();
        }
        System.out.println("Área total: " + formatear(areaTotal));
        System.out.println("Perímetro total: " + formatear(perimetroTotal));

        System.out.println("\n=== Figuras inválidas ===");
        try {
            new Circulo("negro", -2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Rectangulo("gris", 0, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Triangulo("rosa", 1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Circulo("", 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String formatear(double valor) {
        return String.format(Locale.US, "%.2f", valor);
    }
}