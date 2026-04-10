package ec.edu.espoch.figurasgeometricas;

public class FigurasGeometricas {

    public static void main(String[] args) {
        System.out.println("Datos del cuadrado");
        
        Cuadrado cuadrado = new Cuadrado(2);
        float areaCuadrado = cuadrado.calcularArea();
        float perimetroCuadrado = cuadrado.calcularPerimetro();
        System.out.println("Area: "+ areaCuadrado);
        System.out.println("Perimetro: "+ perimetroCuadrado);
        
        
        System.out.println("Datos del rectangulo");

        Rectangulo rectangulo = new Rectangulo(4.3f, 5.2f);
        float areaRectangulo = rectangulo.calcularArea();
        float perimetroRectangulo = rectangulo.calcularPerimetro();
        System.out.println("Area: " + areaRectangulo);
        System.out.println("Perimetro: " + perimetroRectangulo);
        
        
        System.out.println("Datos del circulo");

        Circulo circulo = new Circulo(5);
        float areaCirculo = circulo.calcularArea();
        float perimetroCirculo = circulo.calcularPerimetro();
        System.out.println("Area: " + areaCirculo);
        System.out.println("Perimetro: " + perimetroCirculo);
        
        
        /*
        Triangulo triangulo = new Triangulo(3, 4);
        System.out.println("TRIANGULO RECTANGULO");
        System.out.println("Area: " + triangulo.calcularArea());
        System.out.println("Hipotenusa: " + triangulo.calcularHipotenusa());
        System.out.println("Perimetro: " + triangulo.calcularPerimetro());
        System.out.println("Tipo: " + triangulo.determinarTipoFigura());
        */
        
        System.out.println("Datos del triangulo");
        
        Triangulo triangulo = new Triangulo(3.0f, 4.0f);
        float area = triangulo.calcularArea();
        float hipotenusa = triangulo.calcularHipotenusa();
        float perimetro = triangulo.calcularPerimetro();
        String tipo = triangulo.determinarTipoFigura();
        System.out.println("Area: " + area);
        System.out.println("Hipotenusa: " + hipotenusa);
        System.out.println("Perimetro: " + perimetro);
        System.out.println("Tipo: " + tipo);     
        
    }
}

