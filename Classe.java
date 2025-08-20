package Classes;

public class Classe {

	

       int  Id;
       String Nome;
       int Password;
       String Permissão;
       String Usuario;
	   public int getId() {
		   return Id;
	   }
	   public void setId(int id) {
		   Id = id;
	   }
	   public String getNome() {
		   return Nome;
	   }
	   public void setNome(String nome) {
		   Nome = nome;
	   }
	   public int getPassword() {
		   return Password;
	   }
	   public void setPassword(int password) {
		   Password = password;
	   }
	   public String getPermissão() {
		   return Permissão;
	   }
	   public void setPermissão(String permissão) {
		   Permissão = permissão;
	   }
	   public String getUsuario() {
		   return Usuario;
	   }
	   public void setUsuario(String usuario) {
		   Usuario = usuario;
	   }
      public void Exibir() {
    	 
    	  System.out.println("Exibir a " + Permissão);
    	  System.out.println("Exibir o" + Nome);
    	  System.out.println("O usuario é " + Permissão);
          
      }
}   
	
