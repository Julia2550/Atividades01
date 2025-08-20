package Classes;
import java.util.Scanner;
public class Classess {

	public static void main(String[] args) {
		
		Classe Usuario1 = new Classe();
		Classe Usuario2 = new Classe();

		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe seu Usuario1: ");
		Usuario1.setUsuario(ler.next());
		System.out.println(" Informe o seu Nome:  ");
		Usuario1.setNome(ler.next());
		System.out.println(" Informe o seu Id:  ");
		Usuario1.setId(ler.nextInt());
		System.out.println(" Informe sua permisão:  ");
		Usuario1.setPermissão(ler.next());
		
		System.out.println("Informe seu Usuario2: ");
		Usuario2.setUsuario(ler.next());
		System.out.println(" Informe o seu Nome:  ");
		Usuario2.setNome(ler.next());
		System.out.println(" Informe o seu Id:  ");
		Usuario2.setId(ler.nextInt());
		System.out.println(" Informe sua permisão:  ");
		Usuario2.setPermissão(ler.next());
		ler.close();
		
		Usuario1.Exibir();
		Usuario2.Exibir();
	}
}