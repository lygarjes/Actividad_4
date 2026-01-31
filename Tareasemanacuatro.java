package tareasemanacuatro;

public class Tareasemanacuatro {

    public static void main(String[] args) {

        // Crear objetos
        Figura f1 = new Circulo(5);
        Figura f2 = new Cuadrado(4);
        Figura f3 = new Triangulo(3, 6);

        // Mostrar áreas
        System.out.println("Área del círculo: " + f1.calcularArea());
        System.out.println("Área del cuadrado: " + f2.calcularArea());
        System.out.println("Área del triángulo: " + f3.calcularArea());
System.out.println(); 


    // ===== EJEMPLO 2: SOBRECARGA PERSONA =====
    Persona p = new Persona();

    p.mostrar("Juan");
    System.out.println();

    p.mostrar("Ana", 20);
    System.out.println();

    p.mostrar("Luis", 22, "Ingenieria");
}
    }





