import java.time.LocalDateTime;
import java.util.*;

public class SistemaEventos {

    private List<Evento> eventos;
    private Usuario usuario;

    public SistemaEventos(Usuario usuario){
        this.usuario = usuario;
        this.eventos = ArquivoEventos.carregarEventos();
    }

    public void cadastrarEvento(Evento evento){
        eventos.add(evento);
        ArquivoEventos.salvarEventos(eventos);
    }

    public void listarEventos(){

        eventos.sort(Comparator.comparing(Evento::getHorario));

        for(Evento e : eventos){

            if(e.getHorario().isBefore(LocalDateTime.now())){
                System.out.println("(Evento já ocorreu)");
            }
            else if(e.getHorario().isEqual(LocalDateTime.now())){
                System.out.println("(Evento acontecendo agora)");
            }

            System.out.println(e);
        }
    }

    public List<Evento> getEventos(){
        return eventos;
    }
}