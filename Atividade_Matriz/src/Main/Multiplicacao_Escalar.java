package Main;
import java.util.Scanner;
public class Multiplicacao_Escalar {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
	
		String[][] users = {
		{"Eduardo", "123457"},
		{"Kopa", "123"},
		{"L7NN", "2006"},
		{"Felca", "123457"},
		{"zézinho", "7714"},
		{"Robson", "7890"}
	};
		boolean AcessoPermitido = false;
		
		do {
		System.out.println("Digite o login");
		String login = scan.next();
		
		System.out.println("Digite a sua senha");
		String senha = scan.next();
				
		for(int i = 0; i < users.length; i++) {
			if(users[i][0].equals(login) && users[i][1].equals(senha)) {
				AcessoPermitido = true;
				
				break;
			}
		}
		if(AcessoPermitido) {
			System.out.println("Acessi LIBERADO!!!");
		}
			else {
				System.out.println("Acesso NEGADO!!!");
				}		
				
		} while(!AcessoPermitido);
		
		
		scan.close();
	}
		
}

