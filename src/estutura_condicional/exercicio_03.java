package estutura_condicional;
import java.util.Scanner;

public class exercicio_03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a, b;
		
		a = sc.nextInt();
		b = sc.nextInt();
		
		if (a % b == 0 || b % a == 0 ) {
			System.out.println("são multiplos");
		}
		else {
			System.out.println("nao multiplos");
		}
		
		
		
		
		sc.close();

	}

}
