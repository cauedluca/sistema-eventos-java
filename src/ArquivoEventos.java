import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoEventos {

    private static final String ARQUIVO = "events.data";

    public static void salvarEventos(List<Evento> eventos) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {

            for(Evento e : eventos){
                writer.write(e.toFileString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Erro ao salvar eventos.");
        }
    }

    public static List<Evento> carregarEventos(){

        List<Evento> eventos = new ArrayList<>();

        File file = new File(ARQUIVO);

        if(!file.exists()) return eventos;

        try(BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))){

            String linha;

            while((linha = reader.readLine()) != null){
                eventos.add(Evento.fromFileString(linha));
            }

        }catch(IOException e){
            System.out.println("Erro ao carregar eventos.");
        }

        return eventos;
    }
}