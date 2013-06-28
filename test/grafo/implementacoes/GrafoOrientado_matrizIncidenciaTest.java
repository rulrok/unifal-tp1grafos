/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package grafo.implementacoes;

import grafo.TipoDeRepresentacao;
import grafo.elementos.Vertice;
import grafo.interfaces.Grafo;
import java.util.ArrayList;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author rulrok
 */
public class GrafoOrientado_matrizIncidenciaTest {

    private static TipoDeRepresentacao tipo = TipoDeRepresentacao.MATRIZ_DE_ADJACENCIA;

    public GrafoOrientado_matrizIncidenciaTest() {
    }

    @BeforeClass
    public static void setUpClass() {
    }

    @AfterClass
    public static void tearDownClass() {
    }

    @Test
    public void testAdicionarAresta_Vertice_Vertice() throws Exception {
    }

    @Test
    public void testAdicionarAresta_3args() throws Exception {
    }

    @Test
    public void testExisteAresta() {
        try {
            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Desktop/teste.txt",
                    tipo);
            Vertice origem, destino;

            origem = new Vertice(0);
            destino = new Vertice(4);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(0);
            destino = new Vertice(2);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(1);
            destino = new Vertice(5);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(2);
            destino = new Vertice(1);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(2);
            destino = new Vertice(6);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(4);
            destino = new Vertice(1);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(5);
            destino = new Vertice(3);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(5);
            destino = new Vertice(5);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(6);
            destino = new Vertice(3);
            assertTrue(g.existeAresta(origem, destino));
            origem = new Vertice(6);
            destino = new Vertice(1);
            assertTrue(g.existeAresta(origem, destino));

            origem = new Vertice(0);
            destino = new Vertice(1);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(0);
            destino = new Vertice(3);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(0);
            destino = new Vertice(5);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(0);
            destino = new Vertice(6);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(0);
            destino = new Vertice(7);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(1);
            destino = new Vertice(-1);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(1);
            destino = new Vertice(1);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(1);
            destino = new Vertice(2);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(1);
            destino = new Vertice(3);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(1);
            destino = new Vertice(4);
            assertFalse(g.existeAresta(origem, destino));
            origem = new Vertice(1);
            destino = new Vertice(6);
            assertFalse(g.existeAresta(origem, destino));


        } catch (Exception e) {
//            System.out.println(e);
        }

    }

    @Test
    public void testGrauDoVertice() throws Exception {
        try {
            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Desktop/teste.txt",
                    tipo);
            Vertice vertice = new Vertice(0);
            assertEquals(2, g.grauDoVertice(vertice));

            vertice = new Vertice(1);
            assertEquals(4, g.grauDoVertice(vertice));

            vertice = new Vertice(2);
            assertEquals(3, g.grauDoVertice(vertice));

            vertice = new Vertice(3);
            assertEquals(2, g.grauDoVertice(vertice));

            vertice = new Vertice(4);
            assertEquals(2, g.grauDoVertice(vertice));

            vertice = new Vertice(5);
            assertEquals(4, g.grauDoVertice(vertice));

            vertice = new Vertice(6);
            assertEquals(3, g.grauDoVertice(vertice));

            vertice = new Vertice(7);
            g.grauDoVertice(vertice);
            fail("Não poderia ter passado");

            vertice = new Vertice(-1);
            g.grauDoVertice(vertice);
            fail("Não poderia ter passado");
        } catch (Exception ex) {
        }
    }

    @Test
    public void testNumeroDeVertices() {
        try {
            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Desktop/teste.txt",
                    tipo);
            assertEquals(7, g.numeroDeVertices());
        } catch (Exception ex) {
        }
    }

    @Test
    public void testNumeroDeArestas() {
        try {
            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Desktop/teste.txt",
                    tipo);
            assertEquals(10, g.numeroDeArestas());
        } catch (Exception ex) {
        }
    }

    @Test
    public void testAdjacentesDe() throws Exception {
        try {
            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Desktop/teste.txt",
                    tipo);

            ArrayList<Vertice> adjacentes = new ArrayList<>();
            ArrayList<Vertice> resposta;
            adjacentes.add(new Vertice(4));
            adjacentes.add(new Vertice(2));
            resposta = (ArrayList<Vertice>) g.adjacentesDe(new Vertice(0));
            assertTrue(resposta.size() == adjacentes.size());
            for (Vertice v : resposta) {
                assertTrue(adjacentes.contains(v));
            }
            ///////////////////////////////
            adjacentes = new ArrayList<>();
            adjacentes.add(new Vertice(5));
            resposta = (ArrayList<Vertice>) g.adjacentesDe(new Vertice(1));
            assertTrue(resposta.size() == adjacentes.size());
            for (Vertice v : resposta) {
                assertTrue(adjacentes.contains(v));
            }
            ///////////////////////////////
            adjacentes = new ArrayList<>();
            adjacentes.add(new Vertice(1));
            adjacentes.add(new Vertice(6));
            resposta = (ArrayList<Vertice>) g.adjacentesDe(new Vertice(2));
            assertTrue(resposta.size() == adjacentes.size());
            for (Vertice v : resposta) {
                assertTrue(adjacentes.contains(v));
            }
            ///////////////////////////////
            adjacentes = new ArrayList<>();
            resposta = (ArrayList<Vertice>) g.adjacentesDe(new Vertice(3));
            assertTrue(resposta.size() == adjacentes.size());
            for (Vertice v : resposta) {
                assertTrue(adjacentes.isEmpty());
            }
            ///////////////////////////////
            adjacentes = new ArrayList<>();
            adjacentes.add(new Vertice(1));
            resposta = (ArrayList<Vertice>) g.adjacentesDe(new Vertice(4));
            assertTrue(resposta.size() == adjacentes.size());
            for (Vertice v : resposta) {
                assertTrue(adjacentes.contains(v));
            }
            ///////////////////////////////
            adjacentes = new ArrayList<>();
            adjacentes.add(new Vertice(3));
            adjacentes.add(new Vertice(5));
            resposta = (ArrayList<Vertice>) g.adjacentesDe(new Vertice(5));
            assertTrue(resposta.size() == adjacentes.size());
            for (Vertice v : resposta) {
                assertTrue(adjacentes.contains(v));
            }
            ///////////////////////////////
            adjacentes = new ArrayList<>();
            adjacentes.add(new Vertice(1));
            adjacentes.add(new Vertice(3));
            resposta = (ArrayList<Vertice>) g.adjacentesDe(new Vertice(6));
            assertTrue(resposta.size() == adjacentes.size());
            for (Vertice v : resposta) {
                assertTrue(adjacentes.contains(v));
            }
        } catch (Exception ex) {
        }
    }

    @Test
    public void testSetarPeso() throws Exception {
        try {
            Grafo g = new algoritmosEmGrafos().carregarGrafo("/home/rulrok/Desktop/teste.txt",
                    tipo);

            Vertice origem, destino;
            double peso = 1.0D;

            origem = new Vertice(0);
            destino = new Vertice(2);
            g.setarPeso(origem, destino, peso);

            origem = new Vertice(0);
            destino = new Vertice(4);
            g.setarPeso(origem, destino, peso);

            origem = new Vertice(2);
            destino = new Vertice(6);
            g.setarPeso(origem, destino, peso);

            origem = new Vertice(5);
            destino = new Vertice(5);
            g.setarPeso(origem, destino, peso);

            if (tipo != TipoDeRepresentacao.MATRIZ_DE_ADJACENCIA) {
                origem = new Vertice(6);
                destino = new Vertice(4);
                g.setarPeso(origem, destino, peso);
                fail("Não poderia alterar o valor da aresta que não existe.");
            }

        } catch (Exception ex) {
        }
    }

    @Test
    public void testVertices() {
    }
}