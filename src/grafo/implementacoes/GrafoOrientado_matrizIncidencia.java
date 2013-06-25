package grafo.implementacoes;

import grafo.elementos.Vertice;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Stack;
import java.util.TreeSet;

/**
 *
 * @author Reuel
 */
public class GrafoOrientado_matrizIncidencia implements grafo.interfaces.Grafo {

    double[][] matrizIncidencia;
    int quantidadeMaximaArestas;
    int quantidadeMaximaVertices;
    int arestaAtual = 0;

    public GrafoOrientado_matrizIncidencia(int quantidadeVertices, int quantidadeArestas) {
        quantidadeMaximaVertices = quantidadeVertices;
        quantidadeMaximaArestas = quantidadeArestas;
        matrizIncidencia = new double[quantidadeMaximaVertices][quantidadeMaximaArestas];
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino) throws Exception {
        adicionarAresta(origem, destino, 1);
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino, double peso) throws Exception {
        if (arestaAtual < quantidadeMaximaArestas) {
            //Double.MIN_VALUE é uma 'gambiarra' para arestas com peso 0, para diferenciar quem é origem e destino em grafos orientados.
            matrizIncidencia[origem.id()][arestaAtual] = peso == 0 ? Double.MIN_VALUE : (-1) * peso;
            matrizIncidencia[destino.id()][arestaAtual] = peso;
        } else {
            throw new Exception("Número máximo de arestas possíveis para o grafo.");
        }
    }

    @Override
    public boolean existeAresta(Vertice origem, Vertice destino) {
        procuraColuna:
        for (int i = 0; i < quantidadeMaximaArestas; i++) {
            if (matrizIncidencia[origem.id()][i] != Double.MAX_VALUE & matrizIncidencia[origem.id()][i] < 0) {
                if (matrizIncidencia[destino.id()][i] >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public int grauDoVertice(Vertice vertice) throws Exception {
        return 0;
    }

    @Override
    public int numeroDeVertices() {
        return quantidadeMaximaVertices;
    }

    @Override
    public int numeroDeArestas() {
        return quantidadeMaximaArestas;
    }

    @Override
    public Collection<Vertice> adjacentesDe(Vertice vertice) throws Exception {
        int numVertice = vertice.id();
        Stack<Integer> verticesEncontrados = new Stack<>();
        for (int i = 0; i < quantidadeMaximaArestas; i++) {
            if (matrizIncidencia[numVertice][i] < 0) {
                verticesEncontrados.add((-1) * i);
            }
        }
        ArrayList<Vertice> retorno = new ArrayList<>();

        for (Integer i : verticesEncontrados) {
            for (int j = 0; j < quantidadeMaximaVertices; j++) {
                if (matrizIncidencia[j][i] == i) {
                    retorno.add(new Vertice(j));
                }
            }
        }

        return retorno;
    }

    @Override
    public void setarPeso(Vertice origem, Vertice destino, double peso) throws Exception {
        if (!existeAresta(origem, destino)) {
            throw new Exception("Aresta não existe.");
        }

        double valorEncontrado;
        varredura:
        for (int i = 0; i < quantidadeMaximaArestas; i++) {
            if (matrizIncidencia[origem.id()][i] >= Double.MAX_VALUE) {
                if (matrizIncidencia[origem.id()][i] != Double.MIN_VALUE) {
                    valorEncontrado = (-1) * matrizIncidencia[origem.id()][i];
                } else {
                    valorEncontrado = matrizIncidencia[origem.id()][i];
                }
                if (matrizIncidencia[destino.id()][i] == valorEncontrado) {
                    matrizIncidencia[destino.id()][i] = peso;
                    break varredura;
                }
            }
        }
        throw new Exception("Algo errado aconteceu.");
    }

    @Override
    @SuppressWarnings("empty-statement")
    public Collection<Vertice> vertices() {
        TreeSet<Vertice> vertices = new TreeSet<>();
        for (int vertice = 0; vertice < quantidadeMaximaVertices; vertices.add(new Vertice(vertice++)));
        return vertices;
    }
}
