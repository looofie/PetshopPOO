import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
		List<Animal> animais = new ArrayList<>();
		List<Vacina> vacinas = new ArrayList<>();
		int idContadorAnimal = 1;
		int idContadorVacina = 1;

		Scanner leitor = new Scanner(System.in);
		String item = "";

		// Estrutura de repetição para manter o menu ativo
		while (!item.equals("0")) {
			Utilitario.mostrarMenu();
			item = leitor.nextLine();

			if (item.equals("1")) {
				Utilitario.limparTerminal();
				Utilitario.mostrarTabela(animais, 20);
				System.out.println("Digite enter para voltar");
				String confirmar = leitor.nextLine();

				
			}
			else if (item.equals("2")) {
				Utilitario.limparTerminal();
				System.out.println("--- ADICIONAR NOVO ANIMAL ---");

				System.out.print("Digite o nome do animal: ");
				String nome = leitor.nextLine();

				System.out.print("Digite a raça do animal: ");
				String raca = leitor.nextLine();

				System.out.print("Digite o dono do animal: ");
				String dono = leitor.nextLine();

				Animal novoAnimal = new Animal(nome, raca, dono);
				novoAnimal.setId(String.valueOf(idContadorAnimal));
				animais.add(novoAnimal);

				Utilitario.limparTerminal();
				System.out.println("Animal adicionado com sucesso!\nO ID do seu animal é ---> "+idContadorAnimal+" <---");
				idContadorAnimal ++;
				System.out.println("Digite enter para voltar");
				String confirmar = leitor.nextLine();
			}

			else if (item.equals("3")) {
				Utilitario.limparTerminal();
				System.out.println("--- MOSTRAR VACINAÇÕES DO SEU ANIMAL ---");
				System.out.print("Digite o ID do animal: ");
				String id = leitor.nextLine();

				List<Vacinacao> vacinacoesDoAnimal = new ArrayList<>();

				Utilitario.limparTerminal();
				for (Animal animal:animais){
					if (animal.getId().equals(id)){
						vacinacoesDoAnimal = animal.getVacinacoes();
						System.out.println("ANIMAL: "+ animal.getNome());
						break;
					}
				}
				
				Utilitario.mostrarTabela(vacinacoesDoAnimal, 20);

				System.out.println("Digite enter para voltar");
				String confirmar = leitor.nextLine();

			}

			else if (item.equals("4")) {
				Utilitario.limparTerminal();
				System.out.println("--- ADICIONAR NOVA VACINA ---");

				System.out.print("Digite o nome da vacina: ");
				String nome = leitor.nextLine();

				System.out.print("Digite o fabricante da vacina: ");
				String fabricante = leitor.nextLine();

				Vacina novaVacina = new Vacina(nome, fabricante);
				novaVacina.setId(String.valueOf(idContadorVacina));
				vacinas.add(novaVacina);				

				Utilitario.limparTerminal();
				System.out.println("Vacina com ID ---> "+idContadorVacina+" <--- adicionada com sucesso!");
				System.out.println("Digite enter para voltar");
				String confirmar = leitor.nextLine();
				idContadorVacina ++;
				
			}

			else if (item.equals("5")) {
				Utilitario.limparTerminal();
				System.out.println("--- VACINAR ANIMAL ---");

				System.out.print("Digite o ID da vacina: ");
				String idVacina = leitor.nextLine();

				System.out.print("Digite o ID do animal: ");
				String idAnimal = leitor.nextLine();

				System.out.print("Digite a data: ");
				String data = leitor.nextLine();

				System.out.print("Digite o responsável: ");
				String responsavel = leitor.nextLine();

				Vacina vacinaASerAplicada = new Vacina("", "");

				for (Vacina vacina:vacinas){
					if (vacina.getId().equals(idVacina)){
						vacinaASerAplicada = vacina;
						break;
					}
				}

				Vacinacao novaVacinacao = new Vacinacao(data, responsavel, vacinaASerAplicada);

				for (Animal animal:animais){
					if (animal.getId().equals(idAnimal)){
						animal.adicionarVacinacao(novaVacinacao);
						break;
					}
				}

				Utilitario.limparTerminal();
				System.out.println("Animal Vacinado!");
				System.out.println("Digite enter para voltar");
				String confirmar = leitor.nextLine();
				
			}

			else if (item.equals("6")) {
				Utilitario.limparTerminal();
				Utilitario.mostrarTabela(vacinas, 20);
				System.out.println("Digite enter para voltar");
				String confirmar = leitor.nextLine();
				
			}
		}

		leitor.close();
	}
}










