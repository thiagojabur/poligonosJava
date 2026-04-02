package poligonos;

public class Triangulo {
	double lado1, lado2, lado3;

	public Triangulo(double lado1, double lado2, double lado3) {
		this.lado1 = lado1;
		this.lado2 = lado2;
		this.lado3 = lado3;

		if (!this.validaTriangulo()) {
			System.out.println("Medidas impróprias para um triângulo");
			System.exit(0);
		}
	}
	
	public boolean validaTriangulo() {	
		
		return (lado1 + lado2 > lado3) 
				&& (lado1 + lado3 > lado2)
				&& (lado2 + lado3 > lado1);
	}
	
	public String verificarTipo() {
		String tipo = "";
		if (lado1 == lado2 && lado2 == lado3)
			tipo ="Equilátero";
		if (lado1 != lado2 && lado2 != lado3)
			tipo ="Escaleno";
		if (lado1 == lado2 && lado2 != lado3)
			tipo ="Isósceles";
		if (lado1 != lado2 && lado2 == lado3)
			tipo ="Isósceles";
		return tipo;
	}
	
	public double calcularArea() {
		double s = calcularSemiPerimetro();
		// area = raiz quadrada de s(s-lado1)(s-lado2)(s-lado3)
		
		return Math.sqrt(s*(s-lado1)*(s-lado2)*(s-lado3));
	}
	
	public double calcularSemiPerimetro() {
		return (lado1+lado2+lado3)/2;
	}
	
}
