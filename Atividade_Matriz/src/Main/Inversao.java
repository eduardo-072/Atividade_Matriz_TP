package Main;
import java.util.Scanner;
public class Inversao {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		String[][] palavras = new String[2][2];
		String[][] Rpalavras = new String[2][2];
	
		for(int l = 0;l < 2; l++) {
			for(int c=0; c < 2; c++){
				System.out.println("Digite uma palavra");
				palavras[l][c] = sc.nextLine();
			}
		}
		
		for(int l = 0;l < 2; l++) {
			for(int c=0; c < 2; c++){
				Rpalavras[c][l] = palavras[l][c];
			}
		}
		
		for(String[] linha : Rpalavras) {
			for(String coluna: linha) {
				System.out.println(coluna);
			}
			System.out.println();
		}
	}
}