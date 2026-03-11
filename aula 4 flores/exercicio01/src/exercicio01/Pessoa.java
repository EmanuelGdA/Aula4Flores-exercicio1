package exercicio01;

public class Pessoa {
	private String nome;
	private int idade;
	
	/*
	 * public pessoa(String nome, int idade) { super(); this.nome = nome; this.idade
	 * = idade; }
	 */

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome == null || nome.trim().isEmpty()) {
			System.out.println("Erro: Nome não pode ser vazio!");
		} else {
			this.nome = nome;
		}
	}
	
	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		if (idade < 0 || idade > 120) {
			System.out.println("Erro: idade deve ser entre 0 e 120 anos!");
		} else {
			this.idade = idade;
		}
	}
	

}
