import java.util.Locale;

public abstract class FiguraGeometrica {

    private final String color;

    protected FiguraGeometrica(String color) {
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("el color no puede estar vacío.");
        }
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    public String obtenerDescripcion() {
        return String.format(Locale.US, "%s | Color: %s | Área: %.2f | Perímetro: %.2f",
                getClass().getSimpleName(), color, calcularArea(), calcularPerimetro());
    }

    protected static void validarMedidaPositiva(double valor, String nombreMedida) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0) {
            throw new IllegalArgumentException(nombreMedida
                    + " debe ser un número mayor a 0 (se ingresó " + valor + ").");
        }
    }
}