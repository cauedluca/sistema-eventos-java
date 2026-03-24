import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Cadastro de usuário");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Cidade: ");
        String cidade = sc.nextLine();

        Usuario usuario = new Usuario(nome, email, cidade);
        SistemaEventos sistema = new SistemaEventos(usuario);

        int opcao;

        do {

            System.out.println("\n1 - Cadastrar evento");
            System.out.println("2 - Listar eventos");
            System.out.println("3 - Confirmar participação");
            System.out.println("4 - Ver eventos confirmados");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao){

                case 1:

                    System.out.print("Nome do evento: ");
                    String nomeEvento = sc.nextLine();

                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();

                    System.out.println("Categoria (FESTA, ESPORTIVO, SHOW, CULTURAL, OUTROS): ");
                    CategoriaEvento categoria = CategoriaEvento.valueOf(sc.nextLine().toUpperCase());

                    System.out.println("Data e hora (YYYY-MM-DDTHH:MM): ");
                    LocalDateTime horario = LocalDateTime.parse(sc.nextLine());

                    System.out.println("Descrição: ");
                    String descricao = sc.nextLine();

                    Evento evento = new Evento(nomeEvento,endereco,categoria,horario,descricao);

                    sistema.cadastrarEvento(evento);

                    break;

                case 2:
                    sistema.listarEventos();
                    break;

                case 3:

                    sistema.listarEventos();

                    System.out.println("Digite o nome do evento:");
                    String nomeBusca = sc.nextLine();

                    for(Evento e : sistema.getEventos()){
                        if(e.getNome().equalsIgnoreCase(nomeBusca)){
                            usuario.confirmarEvento(e);
                        }
                    }

                    break;

                case 4:
                    usuario.listarEventosConfirmados();
                    break;

            }

        }while(opcao != 0);

        sc.close();
    }
}