/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package grafo.elementos;

/**
 *
 * @author humberto
 */
public class Vertice implements Comparable<Vertice> {

    private int vertice;

    public Vertice(int v) {
        if (v < 0) {
            throw new RuntimeException("Vertice inválido");
        }
        this.vertice = v;
    }

    public int id() {
        return vertice;
    }

    public void setarVertice(int vertice) {
        this.vertice = vertice;
    }

    @Override
    public String toString() {
        return "[" + vertice + "]";
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 17 * hash + this.vertice;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Vertice other = (Vertice) obj;
        if (this.vertice != other.vertice) {
            return false;
        }
        return true;
    }

    @Override
    public int compareTo(Vertice o) {
        return Integer.compare(this.vertice, o.id());
    }
    
    
    
}
