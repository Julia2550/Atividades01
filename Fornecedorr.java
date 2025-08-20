package ForneAtividade;
import java.util.Scanner;
public class Fornecedorr {

	public static void main(String[] args) {
		
       Fornecedor Fornecedor1 = new Fornecedor();
      
       Scanner ler = new Scanner(System.in);
       
       System.out.println("Informe seu ID: ");
       Fornecedor1.setId(ler.nextInt());
       System.out.println("Informe sua Razão Social: ");
       Fornecedor1.setRazaoSocia(ler.next());
       System.out.println("Informe seu Nome: ");
       Fornecedor1.setNomeFantasia(ler.next());
       System.out.println("Informe seu cnpj: ");
       Fornecedor1.setCnpj(ler.next());
       System.out.println("Informe seu endereço: ");
       Fornecedor1.setEndereco(ler.next());
       System.out.println("Informe seu Fone: ");
       Fornecedor1.setFone(ler.next());
       System.out.println("Informe seu Email: ");
       Fornecedor1.setEmail(ler.next());
       System.out.println("Informe sua Inscrição Estadual: ");
       Fornecedor1.setInscricaoEstadua(ler.next());
       ler.close();
       
       Fornecedor1.Exibir();
       
       
	}

}
