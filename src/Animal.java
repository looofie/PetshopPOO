import java.util.ArrayList;
import java.util.List;

public class Animal implements Tabelavel
{
	private List<Vacinacao> vacinacoes = new ArrayList<>();
	private String nome;
	private String raca;
	private String dono;
	private String id;
	private List<String> atributosValores = new ArrayList<>();

	public Animal(String nome, String raca, String dono) {
		this.nome = nome;
		this.raca = raca;
		this.dono = dono;
	}
	
	public String getNome(){
		return this.nome;
	}

	public String getRaca(){
		return this.raca;
	}

	public String getDono(){
		return this.dono;
	}

	public String getId(){
		return this.id;
	}

	public List<String> getAtributos(){
		atributosValores.clear();
		atributosValores.add(this.nome);
		atributosValores.add(this.raca);
		atributosValores.add(this.dono);
		atributosValores.add(this.id);
		return atributosValores;
	}

	public void adicionarVacinacao(Vacinacao vacinacao){
		if (!this.vacinacoes.contains(vacinacao)){
			this.vacinacoes.add(vacinacao);
		}
	}

	public List<Vacinacao> getVacinacoes(){
		return this.vacinacoes;
	}

	public void setNome(String novoNome){
		this.nome = novoNome;
	}

	public void setRaca(String novaRaca){
		this.raca = novaRaca;
	}

	public void setDono(String novoDono){
		this.dono = novoDono;
	}

	public void setId(String novoId){
		this.id = novoId;
	}
	


}
