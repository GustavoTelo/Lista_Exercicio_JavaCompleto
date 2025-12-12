package estrutura_sequenciais;

import java.util.Locale;
import java.util.Scanner;

public class exercicio_02 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double r, area;
		
		System.out.println("qual o valor do raio do circulo: ");
		r = sc.nextDouble();
		
		area = Math.PI * (Math.pow(r, 2.00));
		
		System.out.printf("A = %.4f%n", area);
		
		sc.close();

	}

}
