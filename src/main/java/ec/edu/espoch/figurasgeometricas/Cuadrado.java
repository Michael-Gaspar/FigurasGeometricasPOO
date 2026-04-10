package ec.edu.espoch.figurasgeometricas;

public class Cuadrado {
    
    public float longitudLados;

    // Constructor
    public Cuadrado(float longitudLados) {
        this.longitudLados = longitudLados;
    }

    public float calcularArea() {
        return longitudLados * longitudLados;
    }

    public float calcularPerimetro() {
        return 4 * longitudLados;
    }
}
