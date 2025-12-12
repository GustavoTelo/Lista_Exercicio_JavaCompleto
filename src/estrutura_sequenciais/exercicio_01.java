package estrutura_sequenciais;
import java.util.Scanner;

public class exercicio_01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a, b, soma;
		
		System.out.println("digite dois valores inteiros para calcular a soma: ");
		a = sc.nextInt();
		b = sc.nextInt();
		
		soma = a + b;
		System.out.printf("Soma = %d", soma);
		
		sc.close();

	}

}
