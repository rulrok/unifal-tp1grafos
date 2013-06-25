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
            ligacoes.add(aresta);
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

    public boolean existeLigacao(Vertice origem, Vertice destino, double peso) {
        if (lista.containsKey(origem)) {
            SortedSet<Aresta> ligacoes = lista.get(origem);
            Aresta ligacao = new Aresta(origem, destino, peso);
            return ligacoes.contains(ligacao);
        } else {
            return false;
        }
    }
}
