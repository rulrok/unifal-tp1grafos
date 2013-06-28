package grafo;

import grafo.elementos.Vertice;
import grafo.elementos.Aresta;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 *
 * @author Reuel
 */
public class ListaAdjacencia {

    SortedMap<Vertice, ArrayList<Aresta>> lista;
    ArrayList<Vertice> origens;

    public ListaAdjacencia(int quantidadeVertices) {
        lista = new TreeMap<>();
        for (int i = 0; i < quantidadeVertices; i++) {
            lista.put(new Vertice(i), new ArrayList<Aresta>());
        }
    }

    public void adicionarLigacao(Aresta aresta) {
        Vertice origem = aresta.origem();
        if (lista.containsKey(origem)) {
            List<Aresta> ligacoes = lista.get(origem);
            if (!ligacoes.add(aresta)) {
                System.out.println("Não adicionou");
            }
        } else {
            ArrayList<Aresta> ligacoes = new ArrayList<>();
            ligacoes.add(aresta);
            lista.put(origem, ligacoes);
        }
    }

    public ArrayList<Aresta> obterLigacoes(Vertice origem) {
        return lista.get(origem);
    }

    public Collection<Vertice> obterOrigens() {
        if (origens == null) {
            origens = new ArrayList<>();
            for (Vertice v : lista.keySet()) {
                origens.add(v);
            }
        }
        return (Collection<Vertice>) origens.clone();
    }

    public boolean existeLigacao(Vertice origem, Vertice destino) {
        return existeLigacao(origem, destino, 1);
    }

    public boolean existeLigacao(Vertice origem, Vertice destino, double peso) {
        if (lista.containsKey(origem)) {
            ArrayList<Aresta> ligacoes = lista.get(origem);
            for (Aresta a : ligacoes) {
                if (a.origem().equals(origem) && a.destino().equals(destino) && a.peso() == peso) {
                    return true;
                }
            }
            return false;
        } else {
            return false;
        }
    }
}
