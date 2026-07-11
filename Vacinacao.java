import java.util.ArrayList;
import java.util.List;

public class Vacinacao implements Tabelavel
{
	private String data;
	private String responsavel;
	private Vacina vacina;
	private List<String> atributosValores = new ArrayList<>();

	public Vacinacao() {
	}

	public Vacinacao(String data, String responsavel, Vacina vacina) {
		this.data = data;
		this.responsavel = responsavel;
		this.vacina = vacina;
	}

	public String getData() {
		return this.data;
	}

	public String getResponsavel() {
		return this.responsavel;
	}
	public Vacina getVacina(){
		return this.vacina;
	}
	
	public List<String> getAtributos(){
		atributosValores.clear();
		atributosValores.add(this.data);
		atributosValores.add(this.responsavel);
		atributosValores.add(this.vacina.getNome());

		return atributosValores;
	}

	public void setData(String novaData){
		this.data = novaData;
	}

	public void setResponsavel(String novoResponsavel){
		this.responsavel = novoResponsavel;
	}

	public void setVacina(Vacina novaVacina){
		this.vacina = novaVacina;
	}
}