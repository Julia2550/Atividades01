package Atividades;
import java.util.Scanner;
public class Cadeiraa {

	public static void main(String[] args) {
		
		Cadeira Cadeira01 = new Cadeira();
		Cadeira Cadeira02 = new Cadeira();
		
		Scanner ler = new Scanner(System.in);

		System.out.println("Informe a cor da Cadeira1:");
		Cadeira01.setCor(ler.next());
		System.out.println("Informe o Tamanho da Cadeira1: ");
		Cadeira01.setTamanho(ler.next());
		System.out.println("Informe o Modelo da Cadeira1: ");
		Cadeira01.setModelo(ler.next());
		System.out.println("Informe o Tecido da Cadeira1: ");
		Cadeira01.setTecido(ler.next());
		
		System.out.println("Informe a cor da Cadeira2: ");
		Cadeira02.setCor(ler.next());
		System.out.println("Informe o Tamanho da Cadeira2: ");
		Cadeira02.setTamanho(ler.next());
		System.out.println("Informe o Modelo da Cadeira2: ");
		Cadeira02.setModelo(ler.next());
		System.out.println("Informe o Tecido da Cadeira2: ");
		Cadeira02.setTecido(ler.next());
		ler.close();
		
		System.out.println(Cadeira01.getCor());
		System.out.println(Cadeira01.getModelo());
		System.out.println(Cadeira01.getCor());
		System.out.println(Cadeira01.getTecido());
		
		System.out.println(Cadeira02.getCor());
		System.out.println(Cadeira02.getModelo());
		System.out.println(Cadeira02.getCor());
		System.out.println(Cadeira02.getTecido());
		
		
	}

}
