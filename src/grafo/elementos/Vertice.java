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

    private int verticeId;

    public Vertice(int v) {
        if (v < 0) {
            throw new RuntimeException("Vertice inválido");
        }
        this.verticeId = v;
    }

    public int id() {
        return verticeId;
    }

    public void setarVertice(int vertice) {
        this.verticeId = vertice;
    }

    @Override
    public String toString() {
        return "[" + verticeId + "]";
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 17 * hash + this.verticeId;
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
        if (this.verticeId != other.verticeId) {
            return false;
        }
        return true;
    }



    @Override
    public int compareTo(Vertice o) {
        return Integer.compare(this.verticeId, o.id());
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return new Vertice(verticeId);
    }
    
    
    
}
