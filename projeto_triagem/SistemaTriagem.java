import java.util.ArrayList;
import java.util.Scanner;

// Classe que representa o "Item"
class FichaTriagem {
    private int id;
    private String nomePaciente;
    private int nivelUrgencia; // 1 - Emergência, 2 - Urgência, 3 - Pouco Urgente
    private String sintomas;

    public FichaTriagem(int id, String nomePaciente, int nivelUrgencia, String sintomas) {
        this.id = id;
        this.nomePaciente = nomePaciente;
        this.nivelUrgencia = nivelUrgencia;
        this.sintomas = sintomas;
    }

    public int getId() { return id; }
    
    public void setNomePaciente(String nomePaciente) { this.nomePaciente = nomePaciente; }
    public void setNivelUrgencia(int nivelUrgencia) { this.nivelUrgencia = nivelUrgencia; }
    public void setSintomas(String sintomas) { this.sintomas = sintomas; }

    public String getNivelDescricao() {
        switch (nivelUrgencia) {
            case 1: return "Emergência (Vermelho)";
            case 2: return "Urgência (Amarelo)";
            case 3: return "Pouco Urgente (Verde)";
            default: return "Não Classificado";
        }
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] Paciente: %s | Urgência: %s | Sintomas: %s", 
                id, nomePaciente, getNivelDescricao(), sintomas);
    }
}

public class SistemaTriagem {
    private static ArrayList<FichaTriagem> fila = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int contadorId = 1;

    public static void main(String[] args) {
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n=== SISTEMA DE TRIAGEM TERMINAL ===");
            System.out.println("1. Cadastrar nova ficha");
            System.out.println("2. Alterar ficha existente");
            System.out.println("3. Deletar ficha");
            System.out.println("4. Listar todas as fichas");
            System.out.println("5. Buscar uma ficha específica");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiroValido();

            switch (opcao) {
                case 1: cadastrarFicha(); break;
                case 2: alterarFicha(); break;
                case 3: deletarFicha(); break;
                case 4: listarFichas(); break;
                case 5: mostrarFichaEspecifica(); break;
                case 6: System.out.println("Encerrando o sistema..."); break;
                default: System.out.println("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

    // 1. Cadastrar um item
    private static void cadastrarFicha() {
        System.out.println("\n-- Cadastrar Paciente --");
        String nome = lerStringValida("Nome do paciente: ");
        int urgencia = lerUrgenciaValida();
        String sintomas = lerStringValida("Sintomas relatados: ");

        FichaTriagem novaFicha = new FichaTriagem(contadorId++, nome, urgencia, sintomas);
        fila.add(novaFicha);
        System.out.println("Ficha cadastrada com sucesso! ID: " + novaFicha.getId());
    }

    // 2. Alterar um item
    private static void alterarFicha() {
        System.out.print("\nDigite o ID da ficha que deseja alterar: ");
        int id = lerInteiroValido();
        FichaTriagem ficha = buscarPorId(id);

        if (ficha != null) {
            System.out.println("Ficha encontrada: " + ficha);
            String novoNome = lerStringValida("Novo nome (ou repita o atual): ");
            int novaUrgencia = lerUrgenciaValida();
            String novosSintomas = lerStringValida("Novos sintomas: ");

            ficha.setNomePaciente(novoNome);
            ficha.setNivelUrgencia(novaUrgencia);
            ficha.setSintomas(novosSintomas);
            System.out.println("Ficha atualizada com sucesso!");
        } else {
            System.out.println("Erro: Ficha com ID " + id + " não encontrada.");
        }
    }

    // 3. Deletar um item
    private static void deletarFicha() {
        System.out.print("\nDigite o ID da ficha que deseja deletar: ");
        int id = lerInteiroValido();
        FichaTriagem ficha = buscarPorId(id);

        if (ficha != null) {
            fila.remove(ficha);
            System.out.println("Ficha ID " + id + " deletada do sistema.");
        } else {
            System.out.println("Erro: Ficha não encontrada.");
        }
    }

    // 4. Listar itens
    private static void listarFichas() {
        System.out.println("\n-- Fila de Triagem --");
        if (fila.isEmpty()) {
            System.out.println("A fila está vazia no momento.");
        } else {
            for (FichaTriagem ficha : fila) {
                System.out.println(ficha);
            }
        }
    }

    // 5. Mostrar um item específico
    private static void mostrarFichaEspecifica() {
        System.out.print("\nDigite o ID da ficha que deseja visualizar: ");
        int id = lerInteiroValido();
        FichaTriagem ficha = buscarPorId(id);

        if (ficha != null) {
            System.out.println("\n-- Detalhes da Ficha --");
            System.out.println(ficha);
        } else {
            System.out.println("Erro: Ficha não encontrada.");
        }
    }

    // --- MÉTODO DE VALIDAÇÃO DE DADOS ---

    private static FichaTriagem buscarPorId(int id) {
        for (FichaTriagem ficha : fila) {
            if (ficha.getId() == id) {
                return ficha;
            }
        }
        return null;
    }

    private static String lerStringValida(String mensagem) {
        String input;
        do {
            System.out.print(mensagem);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Erro: O campo não pode ficar em branco.");
            }
        } while (input.isEmpty());
        return input;
    }

    private static int lerInteiroValido() {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Erro: Digite apenas números inteiros. Tente novamente: ");
            }
        }
    }

    private static int lerUrgenciaValida() {
        int urgencia;
        while (true) {
            System.out.print("Nível de Urgência (1-Emergência, 2-Urgência, 3-Pouco Urgente): ");
            try {
                urgencia = Integer.parseInt(scanner.nextLine().trim());
                if (urgencia >= 1 && urgencia <= 3) {
                    return urgencia;
                } else {
                    System.out.println("Erro: Escolha um número entre 1 e 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite apenas números inteiros.");
            }
        }
    }
}