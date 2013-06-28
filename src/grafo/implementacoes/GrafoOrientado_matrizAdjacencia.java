package grafo.implementacoes;

import grafo.interfaces.Grafo;
import grafo.elementos.Vertice;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;

/**
 *
 * @author Reuel
 */
public class GrafoOrientado_matrizAdjacencia implements Grafo {

    double[][] matrizAdjacencia;
    int quantidadeArestas = 0;

    public GrafoOrientado_matrizAdjacencia(int quantidadeVertices) {
        matrizAdjacencia = new double[quantidadeVertices][quantidadeVertices];
        //Inicia a matriz com 0s
        for (double[] v : matrizAdjacencia) {
            Arrays.fill(v, Double.MAX_VALUE);
        }
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino) {
        this.adicionarAresta(origem, destino, 1);
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino, double peso) {
        if (matrizAdjacencia[origem.id()][destino.id()] == Double.MAX_VALUE) {
            matrizAdjacencia[origem.id()][destino.id()] = peso;
            quantidadeArestas++;
        }
    }

    @Override
    public boolean existeAresta(Vertice origem, Vertice destino) {
        double value = matrizAdjacencia[origem.id()][destino.id()];
        return value != Double.MAX_VALUE;
    }

    @Override
    public int grauDoVertice(Vertice vertice) {
        int grau = 0;
        int linha = vertice.id();
        varreLinha:
        for (int i = 0; i < numeroDeVertices(); i++) {
            if (matrizAdjacencia[linha][i] != Double.MAX_VALUE) {
                grau++;
            }
        }
        varreColuna:
        for (int i = 0; i < numeroDeVertices(); i++) {
            if (matrizAdjacencia[i][linha] != Double.MAX_VALUE) {
                grau++;
            }
        }
        return grau;
    }

    @Override
    public int numeroDeVertices() {
        return matrizAdjacencia[0].length;
    }

    @Override
    public int numeroDeArestas() {
        return quantidadeArestas;
    }

    @Override
    public Collection<Vertice> adjacentesDe(Vertice vertice) {
        ArrayList<Vertice> vertices = new ArrayList<>();
        int count = 0;
        for (double v : matrizAdjacencia[vertice.id()]) {
            if (v != Double.MAX_VALUE) {
                vertices.add(new Vertice(count++));
            }
        }

        return vertices;
    }

    @Override
    public void setarPeso(Vertice origem, Vertice destino, double peso) throws Exception {
        if (origem.id() >= numeroDeVertices()) {
            throw new Exception("Vértice de origem inexistente.");
        }
        if (destino.id() >= numeroDeVertices()) {
            throw new Exception("Vértice de destino inexistente.");
        }
        matrizAdjacencia[origem.id()][destino.id()] = peso;
    }

//    @Override
//    public Collection<Aresta> arestasEntre(Vertice origem, Vertice destino) {
//        ArrayList<Aresta> arestas = new ArrayList<>();
//        for (double v : matrizAdjacencia[origem.id()]) {
//            arestas.add(new Aresta(origem, destino, v));
//        }
//        return arestas;
//    }
    @Override
    @SuppressWarnings("empty-statement")
    public Collection<Vertice> vertices() {
        ArrayList<Vertice> vertices = new ArrayList<>();
        for (int vertice = 0; vertice < matrizAdjacencia.length; vertices.add(new Vertice(vertice++)));
        return vertices;
    }
}
