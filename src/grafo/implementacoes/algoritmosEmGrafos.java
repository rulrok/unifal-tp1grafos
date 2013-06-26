package grafo.implementacoes;

import auxiliares.LeitorArquivo;
import grafo.TipoDeRepresentacao;
import grafo.elementos.Aresta;
import grafo.elementos.Vertice;
import grafo.interfaces.AlgoritmosEmGrafos;
import grafo.interfaces.Grafo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;

/**
 *
 * @author Reuel
 */
public class algoritmosEmGrafos implements AlgoritmosEmGrafos {

    @Override
    @SuppressWarnings({"null", "ConstantConditions"})
    public Grafo carregarGrafo(String path, TipoDeRepresentacao t) throws Exception {
        Grafo g = null;
        File arquivo = new File(path);
        LeitorArquivo leitorArquivo = new LeitorArquivo(arquivo);
        switch (t) {
            case LISTA_DE_ADJACENCIA:
                g = new GrafoOrientado_listaAdjacencia();
                break;
            case MATRIZ_DE_ADJACENCIA:
                g = new GrafoOrientado_matrizAdjacencia(leitorArquivo.quantidadeVertices());
                break;
            case MATRIZ_DE_INCIDENCIA:
                g = new GrafoOrientado_matrizIncidencia(leitorArquivo.quantidadeVertices(), leitorArquivo.quantidadeArestas());
                break;
        }

        int quantidadeVertices = leitorArquivo.quantidadeVertices();
        String linha;
        ArrayList<Aresta> arestas;
        for (int i = 0; i < quantidadeVertices; i++) {
            linha = leitorArquivo.obterLinha(i);
            arestas = LeitorArquivo.obterArestas(i, linha);
            for (Aresta a : arestas) {
                g.adicionarAresta(a.origem(), a.destino(), a.peso());
            }
        }

        return g;
    }

    public static void main(String[] args) {
        try {
            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Desktop/teste.txt",
                    TipoDeRepresentacao.MATRIZ_DE_INCIDENCIA);
            Collection<Vertice> v = g.adjacentesDe(new Vertice(5));
            System.out.println("");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    public ArrayList<Aresta> menorCaminho(Grafo g, Vertice origem, Vertice destino) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean existeCiclo(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Collection<Collection<Vertice>> componentesFortementeConectados(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public ArrayList<ArrayList<Vertice>> ordenacaoTopologica(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Collection<Aresta> agmUsandoPrim(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Collection<Aresta> agmUsandoKruskall(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public double custoDaArvoreGeradora(Grafo g, Collection<Aresta> arestas) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean ehArvoreGeradora(Grafo g, Collection<Aresta> arestas) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public ArrayList<Aresta> caminhoMaisCurto(Grafo g, Vertice origem, Vertice destino) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public double custoDoCaminho(Grafo g, ArrayList<Aresta> arestas, Vertice origem, Vertice destino) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean ehCaminho(ArrayList<Aresta> arestas, Vertice origem, Vertice destino) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Collection<Aresta> arestasDeArvore(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Collection<Aresta> arestasDeRetorno(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Collection<Aresta> arestasDeAvanco(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Collection<Aresta> arestasDeCruzamento(Grafo g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
