import java.util.ArrayList; // Para listas dinâmicas
import java.util.HashSet; // Para conjuntos sem duplicatas
import java.util.List; // Interface de lista
import java.util.Set; // Interface de conjunto

public class SerializadorCSVAutomato {
    // Serializa um automato para CSV (um arquivo por linguagem)
    public String toCSV(Automato automato) { // Monta o texto para o arquivo CSV
        StringBuilder csv = new StringBuilder();
        csv.append("inicial;").append(automato.getEstadoInicial()).append("\n"); // Linha do estado inicial

        csv.append("finais;"); // Linha dos estados finais
        int i = 0;
        for (String estadoFinal : automato.getEstadosFinais()) {
            csv.append(estadoFinal);
            if (i < automato.getEstadosFinais().size() - 1) {
                csv.append(","); // Se não for o último, adiciona vírgula
            }
            i++;
        }
        csv.append("\n");

        // Adiciona as transições
        for (Transicao transicao : automato.getTransicoes()) {
            csv.append(transicao.getOrigem()).append(";")
                    .append(transicao.getLetra()).append(";")
                    .append(transicao.getDestino()).append("\n");
        }

        return csv.toString(); // Retorna o CSV como string
    }

    // Desserializa CSV para um automato
    public Automato fromCSV(String data) {
        String estadoInicial = null; // Estado inicial
        Set<String> estadosFinais = new HashSet<>(); // Conjunto de estados finais
        List<Transicao> transicoes = new ArrayList<>(); // Lista de transições

        String[] linhas = data.split("\\r?\\n"); // Separa as linhas
        for (String linhaBruta : linhas) { // Para cada linha
            String linha = linhaBruta.trim(); // Remove espaços
            if (linha.isEmpty()) {
                continue; // Ignora linhas vazias
            }

            String[] partes = linha.split(";", -1); // Separa por ponto e vírgula
            if (partes.length >= 2 && "inicial".equalsIgnoreCase(partes[0].trim())) {
                estadoInicial = partes[1].trim(); // Pega o estado inicial
                continue;
            }

            if (partes.length >= 2 && "finais".equalsIgnoreCase(partes[0].trim())) {
                String[] finais = partes[1].split(","); // Separa os estados finais
                for (String finalEstado : finais) {
                    String valor = finalEstado.trim();
                    if (!valor.isEmpty()) {
                        estadosFinais.add(valor); // Adiciona ao conjunto
                    }
                }
                continue;
            }

            if (partes.length < 3 || partes[1].trim().isEmpty()) {
                throw new RuntimeException("Linha de transicao invalida: " + linha); // Validação
            }

            char simbolo = partes[1].trim().charAt(0); // Pega o símbolo
            transicoes.add(new Transicao(partes[0].trim(), simbolo, partes[2].trim())); // Cria a transição
        }

        if (estadoInicial == null || estadoInicial.isEmpty()) {
            throw new RuntimeException("CSV invalido: estado inicial nao informado."); // Validação final
        }

        return new Automato(estadoInicial, estadosFinais, transicoes); // Retorna o autômato
    }
}
