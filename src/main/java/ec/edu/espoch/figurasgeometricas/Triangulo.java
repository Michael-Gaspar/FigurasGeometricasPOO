package ec.edu.espoch.figurasgeometricas;

public class Triangulo {
    
    public float base;
    public float altura;

    // Constructor
    public Triangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }

    public float calcularArea() {
        return (base * altura) / 2;
    }

    public float calcularHipotenusa() {
        return (float) Math.sqrt((base * base) + (altura * altura));
    }

    public float calcularPerimetro() {
        float hipotenusa = calcularHipotenusa();
        return base + altura + hipotenusa;
    }

    public String determinarTipoFigura() {
        float hipotenusa = calcularHipotenusa();

        if (base == altura && altura == hipotenusa) {
            return "Triángulo equilátero";
        } 
        else if (base == altura || base == hipotenusa || altura == hipotenusa) {
            return "Triángulo isósceles";
        } 
        else {
            return "Triángulo escaleno";
        }
    }
}
