package grafo.implementacoes;

import auxiliares.LeitorArquivo;
import grafo.TipoDeRepresentacao;
import grafo.elementos.Aresta;
import grafo.elementos.Cores;
import grafo.elementos.Vertice;
import grafo.interfaces.AlgoritmosEmGrafos;
import grafo.interfaces.Grafo;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.ArrayList;

/**
 *
 * @author Reuel
 */
public class algoritmosEmGrafos implements AlgoritmosEmGrafos {

    private boolean rodouBuscaProfundidade = false;
    private boolean ciclo;
    private ArrayList<Aresta> arestasArvore;
    private ArrayList<Aresta> arestasRetorno;
    private ArrayList<Aresta> arestasAvanco;
    private ArrayList<Aresta> arestasCruzamento;
    private DFS buscaProfundidade;

    @Override
    @SuppressWarnings({"null", "ConstantConditions"})
    public Grafo carregarGrafo(String path, TipoDeRepresentacao t) throws Exception {
        Grafo g = null;
        File arquivo = new File(path);
        LeitorArquivo leitorArquivo = new LeitorArquivo(arquivo);
        switch (t) {
            case LISTA_DE_ADJACENCIA:
                g = new GrafoOrientado_listaAdjacencia(leitorArquivo.quantidadeVertices());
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
//            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Dropbox/Unifal/5º período/Grafos/moodle_antigo/input(avaliacao_trabalho_1).txt",
            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Desktop/teste2.txt",
                    TipoDeRepresentacao.LISTA_DE_ADJACENCIA);
//            Collection<Vertice> v = g.adjacentesDe(new Vertice(5));
            algoritmosEmGrafos alg = new algoritmosEmGrafos();
            //Testa ciclos
//            System.out.println(alg.existeCiclo(g));

            //Verifica arestas de árvore

            ArrayList<Aresta> arestasArvore = (ArrayList<Aresta>) alg.arestasDeArvore(g);
            BFS bfs = new BFS();
            bfs.rodar(g, new Vertice(0));
            System.out.println("");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ArrayList<Aresta> menorCaminho(Grafo g, Vertice origem, Vertice destino) throws Exception {
//        BFS bfs = new BFS();
//        bfs.rodar(g, destino);
//        ArrayList<Aresta> arestas = new ArrayList<>();
//        for (int i = 0; i < g.numeroDeVertices(); i++) {
//            arestas.add(new Aresta(origem, new Vertice(i), bfs.distancias[i]));
//        }
//
//        return arestas;
        BFS bfs = new BFS();
        bfs.rodar(g, origem);
        return bfs.menorCaminho(origem, destino);

    }

    @Override
    public boolean existeCiclo(Grafo g) {

        if (!rodouBuscaProfundidade) {
            rodarDFS(g);
        }
        return ciclo;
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
        if (!rodouBuscaProfundidade) {
            rodarDFS(g);
        }
        return arestasArvore;
    }

    @Override
    public Collection<Aresta> arestasDeRetorno(Grafo g) {
        if (!rodouBuscaProfundidade) {
            rodarDFS(g);
        }
        return arestasRetorno;
    }

    @Override
    public Collection<Aresta> arestasDeAvanco(Grafo g) {
        if (!rodouBuscaProfundidade) {
            rodarDFS(g);
        }
        return arestasAvanco;
    }

    @Override
    public Collection<Aresta> arestasDeCruzamento(Grafo g) {

        if (!rodouBuscaProfundidade) {
            rodarDFS(g);
        }
        return arestasCruzamento;
    }

    private void rodarDFS(Grafo g) {
        rodouBuscaProfundidade = true;
        buscaProfundidade = new DFS();
        buscaProfundidade.rodar(g);
        ciclo = buscaProfundidade.temCiclo();
        arestasArvore = buscaProfundidade.getArestasArvore();
        arestasAvanco = buscaProfundidade.getArestasAvanco();
        arestasCruzamento = buscaProfundidade.getArestasCruzamento();
        arestasRetorno = buscaProfundidade.getArestasRetorno();
    }
}

class BFS {

    Cores[] cores;
    int[] distancias;
    Integer[] pai;

    public void rodar(Grafo g, Vertice s) {
        ArrayList<Vertice> vertices = (ArrayList<Vertice>) g.vertices();
        vertices.remove(s);

        int quantidadeVertices = vertices.size();

        cores = new Cores[quantidadeVertices + 1];
        distancias = new int[quantidadeVertices + 1];
        pai = new Integer[quantidadeVertices + 1];

        Arrays.fill(cores, Cores.BRANCO);
        Arrays.fill(distancias, Integer.MAX_VALUE);
        Arrays.fill(pai, null);

        distancias[s.id()] = 0;
        cores[s.id()] = Cores.CINZA;
        pai[s.id()] = null;

        Queue<Vertice> fila = new LinkedList<>();

        fila.offer(s);

        Vertice u;
        while (!fila.isEmpty()) {
            u = fila.poll();
            try {
                for (Iterator<Vertice> it = g.adjacentesDe(u).iterator(); it.hasNext();) {
                    Vertice v = it.next();
                    if (cores[v.id()] == Cores.BRANCO) {
                        cores[v.id()] = Cores.CINZA;
                        distancias[v.id()] = distancias[u.id()] + 1;
                        pai[v.id()] = u.id();
                        fila.offer(v);
                    }
                    cores[u.id()] = Cores.PRETO;
                }
            } catch (Exception ex) {
//                Logger.getLogger(BFS.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public ArrayList<Aresta> menorCaminho(Vertice origem, Vertice destino) throws CloneNotSupportedException {
        ArrayList<Aresta> caminho = new ArrayList<>();

        Vertice aux = (Vertice) destino.clone();

        while (!aux.equals(origem)) {
            if (pai[aux.id()] == null) {
                return null;
            }
            caminho.add(new Aresta(new Vertice(pai[aux.id()]), aux));
            aux = new Vertice(pai[aux.id()]);
        }

        Collections.reverse(caminho);
        return caminho;
    }
}

class DFS {

    private ArrayList<Aresta> arestasArvore = new ArrayList<>();
    private ArrayList<Aresta> arestasRetorno = new ArrayList<>();
    private ArrayList<Aresta> arestasAvanco = new ArrayList<>();
    private ArrayList<Aresta> arestasCruzamento = new ArrayList<>();
    private boolean ciclo = false;

    public void rodar(Grafo g) {
        ArrayList<Vertice> vertices = (ArrayList<Vertice>) g.vertices();
        ArrayList<Vertice> verticescopiarasa = (ArrayList<Vertice>) g.vertices();

        Stack<Vertice> aux = new Stack<>();
        Stack<Vertice> adj = new Stack<>();

        Cores[] cores = new Cores[vertices.size()];
        int[] adjacentes = new int[vertices.size()];
        int[] descoberta = new int[vertices.size()];
        int[] finalizacao = new int[vertices.size()];

        int tempo = 0;

        Arrays.fill(cores, Cores.BRANCO);
        Arrays.fill(adjacentes, 0);
        Arrays.fill(descoberta, -1);
        Arrays.fill(finalizacao, -1);

//        for (Vertice v : vertices) {
//            aux.add(v);
//        }
        verticescopiarasa = (ArrayList<Vertice>) vertices.clone();
        aux.push(verticescopiarasa.remove(0));

        Vertice verticeAtual;
        while (!aux.isEmpty()) {
            System.out.println(Arrays.toString(aux.toArray()));
            verticeAtual = aux.peek();
            if (cores[verticeAtual.id()] == Cores.BRANCO) {
                try {
                    cores[verticeAtual.id()] = Cores.CINZA;
                    descoberta[verticeAtual.id()] = tempo++;
                    ArrayList<Vertice> adjVerticeAtual = (ArrayList<Vertice>) g.adjacentesDe(verticeAtual);
                    if (!adjVerticeAtual.isEmpty()) {

                        int i = 0;
                        ArrayList<Vertice> vert = new ArrayList<>(adjVerticeAtual);
                        Collections.reverse(vert);
                        for (Vertice v : vert) {
                            if (cores[v.id()] == Cores.BRANCO && !v.equals(verticeAtual)) {
                                arestasArvore.add(new Aresta(verticeAtual, v));
                                adj.push(v);
                                i++;
                            } else {
                                if (v.equals(verticeAtual) || cores[v.id()] == Cores.CINZA) {
                                    ciclo = true;
                                    arestasRetorno.add(new Aresta(verticeAtual, v));
                                } else if (cores[v.id()] == Cores.PRETO) {
                                    if (finalizacao[v.id()] < descoberta[verticeAtual.id()]) {
                                        arestasCruzamento.add(new Aresta(verticeAtual, v));
                                    } else {
                                        arestasAvanco.add(new Aresta(verticeAtual, v));
                                    }
                                }
                            }
                        }
                        adjacentes[verticeAtual.id()] = i - 1;
                        if (adjacentes[verticeAtual.id()] < 0) {
                            adjacentes[verticeAtual.id()] = 0;
                            cores[verticeAtual.id()] = Cores.PRETO;
                            finalizacao[verticeAtual.id()] = tempo++;

                            verticescopiarasa.remove(aux.pop());
                        } else if (!adj.empty()) {
                            aux.push(adj.pop());
                        } else {
                            cores[verticeAtual.id()] = Cores.PRETO;
                            finalizacao[verticeAtual.id()] = tempo++;
                            verticescopiarasa.remove(aux.pop());

                        }
                    } else {
                        adjacentes[verticeAtual.id()] = 0;
                        cores[verticeAtual.id()] = Cores.PRETO;
                        finalizacao[verticeAtual.id()] = tempo++;
                        verticescopiarasa.remove(aux.pop());

                        verticeAtual = aux.peek();
                        if (adjacentes[verticeAtual.id()] > 0) {
                            adjacentes[verticeAtual.id()]--;
                            arestasArvore.add(new Aresta(verticeAtual, adj.peek()));
                            aux.push(adj.pop());
                        } else {
                            cores[verticeAtual.id()] = Cores.PRETO;
                            finalizacao[verticeAtual.id()] = tempo++;
                            verticescopiarasa.remove(aux.pop());

                        }
                    }
                } catch (Exception ex) {
                    System.out.println(ex);
                }
            } else {
                if (cores[verticeAtual.id()] == Cores.CINZA) {
                    if (adjacentes[verticeAtual.id()] == 0) {
                        cores[verticeAtual.id()] = Cores.PRETO;
                        finalizacao[verticeAtual.id()] = tempo++;
                        verticescopiarasa.remove(aux.pop());
                    } else {
                        adjacentes[verticeAtual.id()]--;
                        aux.push(adj.pop());
                    }
                } else {
                    //É preto
                    Vertice tmp = aux.pop();
                    Aresta arestaTmp = new Aresta(aux.peek(), tmp);
                    if (arestasArvore.contains(arestaTmp)) {
                        arestasArvore.remove(arestaTmp);
                    }
                    arestasAvanco.add(arestaTmp);
                    if (!adj.empty()) {
                        aux.push(adj.pop());
                    }
                }
            }
            if (aux.isEmpty()) {
                if (!verticescopiarasa.isEmpty()) {
                    Iterator<Vertice> t = verticescopiarasa.iterator();
                    aux.push(t.next());
                    t.remove();
                }
            }
        }
//        System.out.println("");
    }

    public ArrayList<Aresta> getArestasArvore() {
        return arestasArvore;
    }

    public ArrayList<Aresta> getArestasRetorno() {
        return arestasRetorno;
    }

    public ArrayList<Aresta> getArestasAvanco() {
        return arestasAvanco;
    }

    public ArrayList<Aresta> getArestasCruzamento() {
        return arestasCruzamento;
    }

    boolean temCiclo() {
        return ciclo;
    }
}
