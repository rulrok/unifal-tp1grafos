package auxiliares;

import grafo.elementos.Aresta;
import grafo.elementos.Vertice;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Reuel
 */
public class LeitorArquivo {

    private File arquivo;
    private int quantidadeVertices;
    private int quantidadeArestas;
    private ArrayList<String> linhas;
    private boolean arquivoValido = true;

    public LeitorArquivo(File arquivo) throws Exception {
        linhas = new ArrayList<>();
        this.arquivo = arquivo;
        processarArquivo();
    }

    private boolean validarLinha(String linha) throws Exception {
        if (linha.length() <= 500) {
            return linha.matches("((([0-9]+)-([0-9]+);)+|$^|;)");
        }
        return true;
    }

    private void processarArquivo() throws Exception {
        Scanner leitor = new Scanner(arquivo);
        String linhaLida = leitor.nextLine().trim();
        int numeroDeVertices = Integer.parseInt(linhaLida);
        if (numeroDeVertices < 0) {
            arquivoValido = false;
            throw new Exception("Arquivo em formato incorreto. Número de vertices possui algum erro. Verifique a primeira linha do arquivo.");
        } else {
            quantidadeVertices = numeroDeVertices;
        }
        int verticeAtual, linhaAtual = 1;
        while (leitor.hasNextLine()) {
            verticeAtual = leitor.nextInt();
            linhaLida = leitor.nextLine().replaceAll(" *", "");

            //1ª situação
            if (++linhaAtual > numeroDeVertices + 1) {
                throw new Exception("Arquivo em formato inválido. Algum vértice está sobrando, ou a declaração no início do arquivo está errada.");
            }
            if (validarLinha(linhaLida)) {
                for (int i = 0; i < linhaLida.length(); i++) {
                    if (linhaLida.charAt(i) == ';' && linhaLida.length() >= 4) {
                        quantidadeArestas++;
                    }
                }
                linhas.add(verticeAtual, linhaLida);
            }

        }//2º caso
        if (linhaAtual < numeroDeVertices + 1) {
            throw new Exception("Arquivo em formato inválido. Está faltando algum vértice no arquivo.");
        }

    }

    public ArrayList<String> obterLinhas() {
        assert arquivoValido;
        return (ArrayList<String>) linhas.clone();
    }

    public String obterLinha(int vertice) throws Exception {
        assert arquivoValido;
        if (vertice < 0 || vertice >= quantidadeVertices) {
            throw new Exception("Vértice inexistente");
        }

        return linhas.get(vertice);
    }

    public int quantidadeVertices() {
        assert arquivoValido;
        return quantidadeVertices;
    }

    public int quantidadeArestas() {
        assert arquivoValido;
        return quantidadeArestas;
    }

    public static ArrayList<Aresta> obterArestas(int origem, String linha) {
//        Scanner leitor = new Scanner(linha);
//        leitor.useDelimiter(";");
        ArrayList<Aresta> arestas = new ArrayList<>();
        String[] conjuntoCru = linha.split(";");
        String[] aresta;
        int destino;
        double peso;
        for (String s : conjuntoCru) {
            aresta = s.split("-");
            destino = Integer.parseInt(aresta[0]);
            peso = Double.parseDouble(aresta[1]);
            arestas.add(new Aresta(new Vertice(origem), new Vertice(destino), peso));
        }
        return arestas;
    }
//    public static void main(String[] args) throws Exception {
//        File arquivo = new File("/home/rulrok/Desktop/teste.txt");
//        LeitorArquivo leitorArquivo = new LeitorArquivo(arquivo);
//    }
}
