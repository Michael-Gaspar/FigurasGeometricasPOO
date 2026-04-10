package ec.edu.espoch.figurasgeometricas;

public class Rectangulo {
    
    public float base;
    public float altura;

    // Constructor
    public Rectangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }

    public float calcularArea() {
        return base * altura;
    }

    public float calcularPerimetro() {
        return 2 * (base + altura);
    }
}
    

