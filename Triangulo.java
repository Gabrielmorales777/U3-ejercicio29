public class Triangulo extends FiguraGeometrica {

    private final double lado1;
    private final double lado2;
    private final double lado3;

    public Triangulo(String color, double lado1, double lado2, double lado3) {
        super(color);
        validarMedidaPositiva(lado1, "el lado 1");
        validarMedidaPositiva(lado2, "el lado 2");
        validarMedidaPositiva(lado3, "el lado 3");
        if (lado1 + lado2 <= lado3 || lado1 + lado3 <= lado2 || lado2 + lado3 <= lado1) {
            throw new IllegalArgumentException("los lados " + lado1 + ", " + lado2 + " y " + lado3
                    + " no forman un triángulo válido.");
        }
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public double getLado1() {
        return lado1;
    }

    public double getLado2() {
        return lado2;
    }

    public double getLado3() {
        return lado3;
    }

    @Override
    public double calcularArea() {
        double semiperimetro = calcularPerimetro() / 2;
        return Math.sqrt(semiperimetro * (semiperimetro - lado1)
                * (semiperimetro - lado2) * (semiperimetro - lado3));
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}