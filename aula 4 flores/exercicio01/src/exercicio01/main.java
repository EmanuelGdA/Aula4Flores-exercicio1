package exercicio01;

public class main {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa();
			
		// Definindo valores (usando setters)
			pessoa.setNome("Maria"); //valido
		pessoa.setIdade(25); // valido
	
		//Tentativas invalidas
		pessoa.setNome("");
		pessoa.setIdade(150);
		
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Idade: " + pessoa.getIdade());
		

	}

}
