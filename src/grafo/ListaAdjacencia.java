package grafo;

import grafo.elementos.Vertice;
import grafo.elementos.Aresta;
import java.util.Collection;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 *
 * @author Reuel
 */
public class ListaAdjacencia {

    SortedMap<Vertice, SortedSet<Aresta>> lista = new TreeMap<>();

    public void adicionarLigacao(Aresta aresta) {
        Vertice origem = aresta.origem();
        if (lista.containsKey(origem)) {
            SortedSet<Aresta> ligacoes = lista.get(origem);
            if (!ligacoes.add(aresta)) {
                System.out.println("Não adicionou");
            }
        } else {
            SortedSet<Aresta> ligacoes = new TreeSet<>();
            ligacoes.add(aresta);
            lista.put(origem, ligacoes);
        }
    }

    public SortedSet<Aresta> obterLigacoes(Vertice origem) {
        return lista.get(origem);
    }

    public Collection<Vertice> obterOrigens() {
        return lista.keySet();
    }

    public boolean existeLigacao(Vertice origem, Vertice destino) {
        return existeLigacao(origem, destino, 1);
    }

    public boolean existeLigacao(Vertice origem, Vertice destino, double peso) {
        if (lista.containsKey(origem)) {
            SortedSet<Aresta> ligacoes = lista.get(origem);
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
