package grafo.implementacoes;

import grafo.ListaAdjacencia;
import grafo.interfaces.Grafo;
import grafo.elementos.Vertice;
import grafo.elementos.Aresta;
import java.util.ArrayList;
import java.util.Collection;
import java.util.SortedSet;
import java.util.ArrayList;

/**
 *
 * @author Reuel
 */
public class GrafoOrientado_listaAdjacencia implements Grafo {

    int numeroArestas = 0;
    ListaAdjacencia lista;

    public GrafoOrientado_listaAdjacencia(int quantidadeVertices) {
        lista = new ListaAdjacencia(quantidadeVertices);
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino) throws Exception {
        adicionarAresta(origem, destino, 1);
    }

    @Override
    public void adicionarAresta(Vertice origem, Vertice destino, double peso) throws Exception {
//        System.out.println(origem);
        if (!vertices().contains(origem)) {
            throw new Exception("Vértice de origem inexistente: " + origem);
        }
        if (!vertices().contains(destino)) {
            throw new Exception("Vértice de destino inexistente.");
        }
        if (!lista.existeLigacao(origem, destino, peso)) {
            Aresta ligacao = new Aresta(origem, destino, peso);
            lista.adicionarLigacao(ligacao);
            numeroArestas++;
        } else {
            throw new Exception("Não foi possível adicionar a aresta.");
        }
    }

    @Override
    public boolean existeAresta(Vertice origem, Vertice destino) {
        ArrayList<Aresta> ligacoes = lista.obterLigacoes(origem);
        for (Aresta a : ligacoes) {
            if (a.destino().equals(destino)) {
                return true;
            } else {
            }
        }
        return false;
    }

    @Override
    public int grauDoVertice(Vertice vertice) throws Exception {
        if (!lista.obterOrigens().contains(vertice)) {
            throw new Exception("Vértice inexistente.");
        }
        int grau = 0;
        ArrayList<Aresta> ligacoes;
        for (Vertice v : lista.obterOrigens()) {
            ligacoes = lista.obterLigacoes(v);
            for (Aresta a : ligacoes) {
                if (a.destino().equals(vertice)) {
                    grau++;
                }
                if (a.origem().equals(vertice)) {
                    grau++;
                }
            }
        }
        return grau;
    }

    @Override
    public int numeroDeVertices() {

        ArrayList<Vertice> vertices = new ArrayList<>();
        for (Vertice v : lista.obterOrigens()) {
            ArrayList<Aresta> ligacoes = lista.obterLigacoes(v);
            for (Aresta a : ligacoes) {
                vertices.add(a.destino());
                vertices.add(a.origem());
            }
        }

        return vertices.size();
    }

    @Override
    public int numeroDeArestas() {
        return numeroArestas;
    }

    @Override
    public Collection<Vertice> adjacentesDe(Vertice vertice) {
        ArrayList<Vertice> verticesAdjacentes = new ArrayList<>();
        ArrayList<Aresta> ligacoes = lista.obterLigacoes(vertice);
        for (Aresta a : ligacoes) {
            verticesAdjacentes.add(a.destino());
        }

        return verticesAdjacentes;
    }

    @Override
    public void setarPeso(Vertice origem, Vertice destino, double peso) throws Exception {
//        Aresta novaLigacao = new Aresta(origem, destino, peso);
//        if (lista.existeLigacao(origem, destino, peso)) {
//            ArrayList<Aresta> ligacoes = (ArrayList<Aresta>) lista.obterLigacoes(origem);
//            for (Aresta a : ligacoes) {
//                if (a.equals(novaLigacao)) {
//                    a.setarPeso(peso);
//                    break;
//                }
//            }
//        }
        adicionarAresta(origem, destino, peso);
    }

//    @Override
//    public Collection<Aresta> arestasEntre(Vertice origem, Vertice destino) throws Exception {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
//    }
    @Override
    public Collection<Vertice> vertices() {
        return lista.obterOrigens();
    }
}
