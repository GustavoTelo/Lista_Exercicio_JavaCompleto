package estrutura_sequenciais;

import java.util.Locale;
import java.util.Scanner;



public class exercicio_04 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		int num_func, hr_trab;
		double vl_hrtrab, salario;
		
		System.out.println("numero do funcionario: ");
		num_func = sc.nextInt();
		System.out.println("numeros de horas  trabalhadas: ");
		hr_trab = sc.nextInt();
		System.out.println("valor das horas: ");
		vl_hrtrab = sc.nextDouble();
		
		salario = hr_trab * vl_hrtrab;
		
		System.out.printf("NUMBER = %d%n", num_func);
		System.out.printf("SALARY = U$ %.2f%n", salario);
		
		
		
		
		
		
		
		
		sc.close();
	}

}
