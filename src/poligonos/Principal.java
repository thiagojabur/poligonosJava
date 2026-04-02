package poligonos;

public class Principal {

	public static void main(String[] args) {
		Quadrado quadrado1 = new Quadrado(4);
		System.out.println("Área do quadrado: " + quadrado1.calcularArea());
		Retangulo retangulo1 = new Retangulo(4,10);
		System.out.println("Área do retangulo: " + retangulo1.calcularArea());
		Triangulo triangulo1 = new Triangulo(4,4,7);
		System.out.println("Tipo do triângulo: " + triangulo1.verificarTipo());
		System.out.println("Semiperímetro: " + triangulo1.calcularSemiPerimetro());
		System.out.println("Área: " + triangulo1.calcularArea());
		Triangulo triangulo2 = new Triangulo(5,5,5);
		System.out.println("Tipo do triângulo 2: " + triangulo2.verificarTipo());
		System.out.println("Semiperímetro: " + triangulo2.calcularSemiPerimetro());
		System.out.println("Área: " + triangulo2.calcularArea());
	
	}

}
