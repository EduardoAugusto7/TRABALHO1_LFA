import java.util.ArrayList; // Importa ArrayList para listas dinâmicas
import java.util.List; // Importa a interface List
import java.util.Set; // Importa a interface Set para conjuntos

public class Automato {
    private String estadoInicial; // Estado inicial do autômato
    private Set<String> estadosFinais; // Conjunto de estados finais
    private List<Transicao> transicoes; // Lista de transições do autômato

    // Construtor: recebe o estado inicial, estados finais e transições
    public Automato(String estadoInicial, Set<String> estadosFinais, List<Transicao> transicoes) {
        this.estadoInicial = estadoInicial;
        this.estadosFinais = estadosFinais;
        this.transicoes = transicoes;
    }

    // Retorna o estado inicial
    public String getEstadoInicial() {
        return estadoInicial;
    }

    // Retorna o conjunto de estados finais
    public Set<String> getEstadosFinais() {
        return estadosFinais;
    }

    // Retorna a lista de transições
    public List<Transicao> getTransicoes() {
        return transicoes;
    }

    // Verifica se uma sentença é aceita pelo autômato
    public boolean aceita(String sentenca) {
        return verificarSentenca(sentenca).isAceita();
    }

    // Processa a sentença e retorna o resultado detalhado
    public ResultadoProcessamento verificarSentenca(String sentenca) {
        if (sentenca == null) {
            return new ResultadoProcessamento(true, "Sentenca nula: aceita por definicao"); // Aceita sentença nula
        }
        if (sentenca.isEmpty()) {
            return new ResultadoProcessamento(true, "Sentenca vazia: aceita por definicao"); // Aceita sentença vazia
        }

        validarDeterminismo(); // Garante que o autômato é determinístico
        List<Transicao> tabela = transicoes;
        String estadoAtual = estadoInicial;

        // Percorre cada símbolo da sentença
        for (int i = 0; i < sentenca.length(); i++) {
            char simbolo = sentenca.charAt(i); // Pega o símbolo atual

            if (simbolo != 'a' && simbolo != 'b') { // Só aceita 'a' e 'b'
                return new ResultadoProcessamento(false,
                        "Simbolo invalido '" + simbolo + "' na posicao " + i + ". Apenas 'a' e 'b' sao permitidos");
            }

            Transicao transicao = buscarTransicao(tabela, estadoAtual, simbolo); // Busca a transição
            if (transicao == null) {
                return new ResultadoProcessamento(false,
                        "Nao existe transicao para (" + estadoAtual + ", " + simbolo);
            }

            estadoAtual = transicao.getDestino(); // Atualiza o estado atual
        }

        // Verifica se terminou em um estado final
        if (estadosFinais.contains(estadoAtual)) {
            return new ResultadoProcessamento(true,
                    "Sentenca aceita: terminou no estado final " + estadoAtual);
        }

        return new ResultadoProcessamento(false,
                "Sentenca rejeitada: terminou no estado " + estadoAtual + ", que nao eh final.");
    }

    // Verifica se o autômato é determinístico (não pode ter duas transições iguais)
    private void validarDeterminismo() {
        List<Transicao> tabelaParcial = new ArrayList<>();

        for (Transicao transicao : transicoes) {
            if (buscarTransicao(tabelaParcial, transicao.getOrigem(), transicao.getLetra()) != null) {
                System.err.println("Automato invalido: duas transicoes para ("
                        + transicao.getOrigem() + ", " + transicao.getLetra() + ").");
            }
            tabelaParcial.add(transicao);
        }
    }

    // Busca uma transição na lista para um estado e símbolo
    private Transicao buscarTransicao(List<Transicao> tabela, String origem, char simbolo) {
        for (Transicao transicao : tabela) {
            if (transicao.getOrigem().equals(origem) && transicao.getLetra() == simbolo) {
                return transicao;
            }
        }
        return null;
    }

    // Classe interna para encapsular o resultado do processamento
    public static class ResultadoProcessamento {
        private  boolean aceita; // Indica se a sentença foi aceita
        private  String mensagem; // Mensagem explicativa

        public ResultadoProcessamento(boolean aceita, String mensagem) {
            this.aceita = aceita;
            this.mensagem = mensagem;
        }

        public boolean isAceita() {
            return aceita;
        }

        public String getMensagem() {
            return mensagem;
        }
    }
}
