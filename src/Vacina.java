import java.util.ArrayList;
import java.util.List;

public class Vacina implements Tabelavel {

    private String nome;
    private String fabricante;
    private String id;
    private List<String> atributosValores = new ArrayList<>();

    public Vacina(String nome, String fabricante) {
        this.nome = nome;
        this.fabricante = fabricante;
    }

    public String getNome() {
        return this.nome;
    }

    public String getFabricante() {
        return this.fabricante;
    }

    public String getId(){
        return this.id;
    }

    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public void setFabricante(String novoFabricante) {
        this.fabricante = novoFabricante;
    }

    public void setId(String novoId){
        this.id = novoId;
    }

    //@Override
    public List<String> getAtributos() {
        atributosValores.clear();
        atributosValores.add(this.nome);
        atributosValores.add(this.fabricante);
        atributosValores.add(this.id);
        return atributosValores;
    }

}