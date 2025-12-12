package estrutura_sequenciais;

import java.util.Locale;
import java.util.Scanner;

public class exercicio_05 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		int codigo1, numero1, codigo2, numero2;
		double valor1, valor2, pagar;
		
		
		codigo1 = sc.nextInt();
		numero1 = sc.nextInt();
		valor1 = sc.nextDouble();
		
		codigo2 = sc.nextInt();
		numero2 = sc.nextInt();
		valor2 = sc.nextDouble();
		
		pagar = (valor1 * numero1) + (valor2 * numero2);
		
		System.out.printf("VALOR A PAGAR: R$ %.2f", pagar);
		
		
		
		
		
		
		
		
		
		
		sc.close();

	}

}
