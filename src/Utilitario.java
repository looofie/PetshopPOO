import java.util.List;

public class Utilitario {
	//Função para controlar o tamanho dos textos nas tabelas
	public static String formatarString(String texto, int tamanho) {
		if (texto.length() >= tamanho) {
			return texto.substring(0, tamanho);
		}

		//Justifica o texto no meio.
		// Exemplo:    José____    vira    __José__
		int totalPadding = tamanho - texto.length();
		int esquerda = totalPadding / 2;
		int direita = totalPadding - esquerda;

		return " ".repeat(esquerda)
			+ texto
			+ " ".repeat(direita);
	}

	//Cria um cabeçalho para a tabela de acordo com o a classe do Objeto passado
	public static <T extends Tabelavel> String cabecalhoTabela(T objeto, int larguraCelula){
		int qtdAtributos = objeto.getAtributos().size();
		String tampaOuBase = "-".repeat(larguraCelula*qtdAtributos+qtdAtributos+1);
		String meio;
		
		if (objeto instanceof Vacinacao){
			meio = "|"+formatarString("DATA", larguraCelula)+"|"+formatarString("RESPONSÁVEL", larguraCelula)+"|"+formatarString("VACINA", larguraCelula)+"|";
		} else if (objeto instanceof Vacina){
			meio = "|"+formatarString("NOME", larguraCelula)+"|"+formatarString("FABRICANTE", larguraCelula)+"|"+formatarString("ID", larguraCelula)+"|";
		} else if (objeto instanceof Animal){
			meio = "|"+formatarString("NOME", larguraCelula)+"|"+formatarString("RAÇA", larguraCelula)+"|"+formatarString("DONO", larguraCelula)+"|"+formatarString("ID", larguraCelula)+"|";
		} else {
			meio = "";
		}
		return tampaOuBase+"\n"+meio+"\n"+tampaOuBase;
	}



	//Mostrar a lista de qualquer coisa numa tabela
	public static String criarLinhaTabela(List<String> atributos, int larguraCelula){
		int qtdAtributos = atributos.size();
		String linha = "|";
		for (String atributo : atributos){
			linha += formatarString(atributo, larguraCelula) + "|";
		}
		linha += "\n" + "-".repeat(larguraCelula*qtdAtributos+qtdAtributos+1);
		return linha;
	}


    public static void mostrarTabela(List<? extends Tabelavel> lista, int larguraCelula) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Nenhum item para exibir.");
            return;
        }
        System.out.println(cabecalhoTabela(lista.get(0), larguraCelula));
        for (Tabelavel objeto : lista) {
            System.out.println(criarLinhaTabela(objeto.getAtributos(), larguraCelula));
        }
    }


	public static void mostrarMenu(){
		limparTerminal();
		System.out.println("+----------------------------------------+");
		System.out.println("|   OLÁ, SEJA BEM VINDO À PET SHOP! :)   |");
		System.out.println("+----------------------------------------+");
		System.out.println("OPÇÕES:");
		System.out.println("1. Listar animais");
		System.out.println("2. Cadastrar animal");
		System.out.println("3. Vacinações do seu animal");
		System.out.println("4. Adicionar vacina");
		System.out.println("5. Vacinar animal");
		System.out.println("6. Vacinas da Pet Shop");

	}

	public static void limparTerminal(){
		System.out.println("\n".repeat(100));
	}
	
}
