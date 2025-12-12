package estutura_condicional;

import java.util.Locale;
import java.util.Scanner;

public class exercicio_01 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int A = sc.nextInt();
		
		String negativo = (A >= 0) ? "NÃO NEGATIVO" : "NEGATIVO";
		System.out.println(negativo);
		
		
		
		
		
		sc.close();
	}

}
