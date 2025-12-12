import java.util.Locale;
import java.util.Scanner;



public class entrada_dados {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		int x;
		
		x = sc.nextInt();
		System.out.println("voce digitou : " + x);

				
		
		sc.close();
		
	}

}
