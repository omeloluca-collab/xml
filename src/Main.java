import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String caminhoArquivo = "usuarios.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                Usuario usuario = Usuario.fromLinha(linha);

                System.out.println("Objeto Java:");
                System.out.println(usuario);

                System.out.println("\nObjeto em XML:");
                System.out.println(usuario.toXml());

                System.out.println("\n---------------------------");
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao converter linha em objeto: " + e.getMessage());
        }
    }
}