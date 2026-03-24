import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String nome;
    private String email;
    private String cidade;

    private List<Evento> eventosConfirmados = new ArrayList<>();

    public Usuario(String nome, String email, String cidade) {
        this.nome = nome;
        this.email = email;
        this.cidade = cidade;
    }

    public void confirmarEvento(Evento evento) {
        eventosConfirmados.add(evento);
    }

    public void cancelarEvento(Evento evento) {
        eventosConfirmados.remove(evento);
    }

    public void listarEventosConfirmados() {
        if(eventosConfirmados.isEmpty()){
            System.out.println("Nenhum evento confirmado.");
            return;
        }

        for(Evento e : eventosConfirmados){
            System.out.println(e);
        }
    }
}