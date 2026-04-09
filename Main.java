import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final List<String> AFazeres = new ArrayList<>();

public class main{ 
public static void main(String[] args) {
    IO.println("Bem-vindo ao gerenciador de tarefas!");
    String menu = """
            =====MENU DE OPÇÕES=====   
            1- Adicionar tarefa 
            2- Listar tarefas 
            3- Concluir tarefa 
            4- Remover tarefa 
            0- Sair
            """;
    int opcao;
    do { 
        IO.println(menu);
        opcao = Input.ScanInt("Escolha uma opção: ");
        switch (opcao) {
            case 1 -> { 
                cadastrar();
                IO.readln("Pressione enter para continuar");
            }
            case 2 -> { 
                listar();
                IO.readln("Pressione enter para continuar");
            }
            case 3 -> { 
                concluir();
                IO.readln("Pressione enter para continuar");
            }
            case 4 -> { 
                remover();
                IO.readln("Pressione enter para continuar");
            }
            case 0 -> { 
                IO.println("Saindo do programa...");
                IO.println("Volte sempre !");

            }
            default -> { 
                IO.println("Opção inválida, tente novamente.");
                IO.readln("Pressione enter para continuar");
            }
    }  
} while (opcao != 0);
}

    private static void cadastrar() {
        String tarefa = IO.readln("Digite a tarefa que deseja adicionar: ");
        tarefa = tarefa.toLowerCase();
        tarefa = tarefa.trim();
        if (tarefa.isEmpty()) {
            IO.println("Tarefa inválida, tente novamente.");
            return;
        }
        if (AFazeres.contains(tarefa)) {
            IO.println("Tarefa já cadastrada, tente novamente.");
            return;
        } else {
            AFazeres.add(tarefa);
            IO.println("Tarefa cadastrada com sucesso!");
        }
    }

    private static void listar() {
        if (AFazeres.isEmpty()) {
            IO.println("Nenhuma tarefa cadastrada.");
            return;
        }

        for (int i = 0; i < AFazeres.size(); i++) {
            IO.println((i + 1) + " - " + AFazeres.get(i));
        }
    }

    private static void concluir() {
        if (AFazeres.isEmpty()) {
            IO.println("Nenhuma tarefa cadastrada.");
            return;
        }
        listar();
        int opcao = Input.ScanInt("Digite o número da tarefa que deseja concluir: ");
        if (opcao < 1 || opcao > AFazeres.size()) {
            IO.println("Opção inválida, tente novamente.");
            return;
        } else {
            String tarefa = AFazeres.get(opcao - 1);
            String concluido = IO.readln("Deseja concluir a tarefa " + tarefa + "? (s/n) ").toLowerCase();
            if (concluido.equals("s")) {
                AFazeres.remove(tarefa);
                IO.println("Tarefa concluída com sucesso!");
            } else {
                IO.println("Tarefa não concluída.");
                return;
            }
        }
    }

    private static void remover() {
        if (AFazeres.isEmpty()) {
            IO.println("Nenhuma tarefa cadastrada.");
            return;
        }
        listar();
        int opcao = Input.ScanInt("Digite o número da tarefa que deseja remover: ");
        if (opcao < 1 || opcao > AFazeres.size()) {
            IO.println("Opção inválida, tente novamente.");
            return;
        } else {
            String tarefa = AFazeres.get(opcao - 1);
            String removido = IO.readln("Deseja remover a tarefa " + tarefa + "? (s/n) ").toLowerCase();
            if (removido.equals("s")) {
                AFazeres.remove(tarefa);
                IO.println("Tarefa removida com sucesso!");
            } else {
                IO.println("Tarefa não removida.");
                return;
            }
        }
    }
}
} 


