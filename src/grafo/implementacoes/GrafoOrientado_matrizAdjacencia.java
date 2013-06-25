package grafo.implementacoes;

import grafo.interfaces.Grafo;
import grafo.elementos.Vertice;
import java.util.Arrays;
import java.util.Collection;
import java.util.TreeSet;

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
            Arrays.fill(v, 0);
        }
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino) {
        this.adicionarAresta(origem, destino, 1);
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino, double peso) {
        if (matrizAdjacencia[origem.id()][destino.id()] == 0.0D) {
            matrizAdjacencia[origem.id()][destino.id()] = peso;
            quantidadeArestas++;
        }
    }

    @Override
    public boolean existeAresta(Vertice origem, Vertice destino) {
        double value = matrizAdjacencia[origem.id()][destino.id()];
        return value == 0;
    }

    @Override
    public int grauDoVertice(Vertice vertice) {
        int grau = 0;
        int coluna = vertice.id();
        for (double[] v : matrizAdjacencia) {
            if (v[coluna] != 0D) {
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
        TreeSet<Vertice> vertices = new TreeSet<>();
        int count = 0;
        for (double v : matrizAdjacencia[vertice.id()]) {
            if (v != 0.0) {
                vertices.add(new Vertice(count++));
            }
        }

        return vertices;
    }

    @Override
    public void setarPeso(Vertice origem, Vertice destino, double peso) {
        if (existeAresta(origem, destino)) {
            matrizAdjacencia[origem.id()][destino.id()] = peso;
        }
    }

//    @Override
//    public Collection<Aresta> arestasEntre(Vertice origem, Vertice destino) {
//        TreeSet<Aresta> arestas = new TreeSet<>();
//        for (double v : matrizAdjacencia[origem.id()]) {
//            arestas.add(new Aresta(origem, destino, v));
//        }
//        return arestas;
//    }

    @Override
    @SuppressWarnings("empty-statement")
    public Collection<Vertice> vertices() {
        TreeSet<Vertice> vertices = new TreeSet<>();
        for (int vertice = 0; vertice < matrizAdjacencia.length; vertices.add(new Vertice(vertice++)));
        return vertices;
    }
}
