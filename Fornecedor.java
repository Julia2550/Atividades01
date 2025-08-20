package ForneAtividade;

public class Fornecedor {

	 int id;
	String razaoSocial;
    String nomeFantasia;
    String cnpj;
	String endereco;
    String fone;
    String email;
	String inscricaoEstadua;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRazaoSocia() {
		return razaoSocial;
	}
	public void setRazaoSocia(String razaoSocia) {
		this.razaoSocial = razaoSocia;
	}
	public String getNomeFantasia() {
		return nomeFantasia;
	}
	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}
	public String getCnpj() {
		return cnpj;
	}
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public String getFone() {
		return fone;
	}
	public void setFone(String fone) {
		this.fone = fone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getInscricaoEstadua() {
		return inscricaoEstadua;
	}
	public void setInscricaoEstadua(String inscricaoEstadua) {
		this.inscricaoEstadua = inscricaoEstadua;
	}
     public void Exibir() {
     
     System.out.println("Insira o seu ID" + id );
     System.out.println("Insira o seu cnpj" + cnpj);
     System.out.println("Insira o seu Endereço" + endereco);
     System.out.println("Insira o seu fone" + fone );
     System.out.println("Insira o seu email" + email );
     System.out.println("Insira sua Inscrição Estadual" + inscricaoEstadua );
     System.out.println("Insira seu nome" + nomeFantasia );
     System.out.println("Insira o sua Ração Social" + razaoSocial);
     
     }
      }
