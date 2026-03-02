import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        Titulo titulo = new Titulo("Algumas", "jorge", "12/12");
        FileWriter escrita = new FileWriter("arquivo.txt");
        escrita.write(gson.toJson(titulo));
        escrita.close();
    }
}
