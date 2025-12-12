package estutura_condicional;
import java.util.Locale;
import java.util.Scanner;

public class exercicio_06 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double entrada;
	
		entrada = sc.nextDouble();
		
		
		if(entrada < 0.0  || entrada > 100.0) {
			System.out.println("fora de intervalo");
		}
		else if(entrada <= 25.0) {
			System.out.println("intervalo entre 0 a 25");
		}
		else if(entrada <= 50.0) {
			System.out.println("intervalo entre 25 a 50");
		}
		else if(entrada <= 75.0) {
			System.out.println("intervalo entre 50 a 75");
		}
		else if(entrada <= 100.0) {
			System.out.println("intervalo entre 75 a 100");
		}
		
		sc.close();
	
		
}
}

