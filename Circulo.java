public class Circulo extends FiguraGeometrica {

    private final double radio;

    public Circulo(String color, double radio) {
        super(color);
        validarMedidaPositiva(radio, "el radio");
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}