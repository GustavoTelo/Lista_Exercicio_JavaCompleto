package estrutura_sequenciais;
import java.util.Scanner;



public class exercicio_03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		int a, b, c, d, diferenca;
		
		System.out.println("Digite o valor do A, B, C, D: ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		d = sc.nextInt();
		
		
		diferenca = (a * b - c * d);
		
		System.out.printf("DIFERENÇA = %d", diferenca);
				
		sc.close();
	

	}

}
