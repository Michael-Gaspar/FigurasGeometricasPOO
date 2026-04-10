package ec.edu.espoch.figurasgeometricas;

public class Circulo {
    
    public float radio;

    // Constructor
    public Circulo(float radio) {
        this.radio = radio;
    }

    public float calcularArea() {
        return (float) (Math.PI * radio * radio);
    }

    public float calcularPerimetro() {
        return (float) (2 * Math.PI * radio);
    }
}
