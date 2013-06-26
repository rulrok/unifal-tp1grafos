package grafo.implementacoes;

import grafo.elementos.Vertice;
import java.util.ArrayList;
import java.util.Arrays;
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
    int arestaAtual = -1;

    public GrafoOrientado_matrizIncidencia(int quantidadeVertices, int quantidadeArestas) {
        quantidadeMaximaVertices = quantidadeVertices;
        quantidadeMaximaArestas = quantidadeArestas;
        matrizIncidencia = new double[quantidadeMaximaVertices][quantidadeMaximaArestas];
        for (double[] d : matrizIncidencia) {
            Arrays.fill(d, Double.MAX_VALUE);
        }
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino) throws Exception {
        adicionarAresta(origem, destino, 1);
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino, double peso) throws Exception {
        if (arestaAtual++ < quantidadeMaximaArestas) {
            //Double.MIN_VALUE é uma 'gambiarra' para arestas com peso 0, para diferenciar quem é origem e destino em grafos orientados.
            matrizIncidencia[origem.id()][arestaAtual] = peso == 0 ? Double.MIN_VALUE : (-1) * peso;
            matrizIncidencia[destino.id()][arestaAtual] = peso;
        } else {
            throw new Exception("Número máximo de arestas possíveis para o grafo.");
        }
    }

    @Override
    public boolean existeAresta(Vertice origem, Vertice destino) {
        if (origem.equals(destino)) {

            double valorLido;
            procuraColuna:
            for (int i = 0; i < quantidadeMaximaArestas; i++) {
                valorLido = matrizIncidencia[origem.id()][i];
                if (valorLido >= 0 && valorLido < Double.MAX_VALUE) {
                    procuraLinha:
                    {
                        for (int j = 0; j < origem.id(); j++) {
                            if (matrizIncidencia[j][i] != Double.MAX_VALUE) {
                                break procuraLinha;
                            }
                        }
                        for (int j = origem.id() + 1; j < quantidadeMaximaVertices; j++) {
                            if (matrizIncidencia[j][i] != Double.MAX_VALUE) {
                                break procuraLinha;
                            }
                        }
                        return true;
                    }
                }
            }
            return false;

        } else {
            double valorLido;
            procuraColuna:
            for (int i = 0; i < quantidadeMaximaArestas; i++) {
                valorLido = matrizIncidencia[origem.id()][i];
                if (valorLido < 0) {
                    if (matrizIncidencia[destino.id()][i] == (-1) * valorLido) {
                        return true;
                    }
                } else if (valorLido == 0) {
                    if (matrizIncidencia[destino.id()][i] == Double.MIN_VALUE) {
                        return true;
                    }
                }
            }
            return false;
        }

    }

    @Override
    public int grauDoVertice(Vertice vertice) throws Exception {
        if (vertice.id() >= quantidadeMaximaVertices) {
            throw new Exception("Vértice inexistente.");
        }
        int grau = 0;
        for (int i = 0; i < quantidadeMaximaArestas; i++) {
            if (matrizIncidencia[vertice.id()][i] != Double.MAX_VALUE) {
                grau++;
            }
        }
        if (existeAresta(vertice, vertice)) {
            grau++;
        }
        return grau;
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
        
        ArrayList<Vertice> retorno = new ArrayList<>();
        for (int i = 0; i < quantidadeMaximaArestas; i++) {
            if (matrizIncidencia[numVertice][i] < 0) {
                double valor = matrizIncidencia[numVertice][i];
                if (valor == Double.MIN_VALUE) {
                    valor = 0;
                } else {
                    valor *= -1;
                }
                for (int j = 0; j < quantidadeMaximaVertices; j++) {
                    if (matrizIncidencia[j][i] == valor) {
                        retorno.add(new Vertice(j));
                        break;
                    }
                }
            }
        }
        
        if (this.existeAresta(vertice, vertice)){
            retorno.add(vertice);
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
