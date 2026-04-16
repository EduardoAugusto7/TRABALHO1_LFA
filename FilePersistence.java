import java.io.File; // Importa a classe File para manipulação de arquivos
import java.io.FileWriter; // Para escrever em arquivos
import java.io.IOException; // Para tratar exceções de IO
import java.io.PrintWriter; // Para facilitar a escrita em arquivos
import java.util.Scanner; // Para ler arquivos

public class FilePersistence {

    // Salva o texto em um arquivo no caminho especificado
    public void saveToFile(String texto, String filePath) {  //salva o arquivo e escreve dentro do arquivo
        try {
            FileWriter arq = new FileWriter(filePath); // Cria o arquivo para escrita
            PrintWriter gravarArq = new PrintWriter(arq); // Facilita a escrita
            gravarArq.print(texto); // Escreve o texto
            arq.close(); // Fecha o arquivo
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar arquivo: " + filePath, e); // Lança erro se falhar
        }
    }

    // Lê o conteúdo de um arquivo e retorna como String
    public String loadFromFile(String filePath) { //le o arquivo e retorna o conteudo
        String conteudoLido = "";
        try {
            File file = new File(filePath); // Cria o objeto arquivo
            Scanner scanner = new Scanner(file); // Scanner para ler o arquivo
            scanner.useDelimiter("\\Z"); // Lê até o final do arquivo
            while (scanner.hasNext()) {
                conteudoLido += scanner.next(); // Adiciona o conteúdo lido
            }
            scanner.close(); // Fecha o scanner
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler arquivo: " + filePath, e); // Lança erro se falhar
        }
        return conteudoLido; // Retorna o conteúdo lido
    }
}
