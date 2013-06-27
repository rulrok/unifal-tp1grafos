/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package grafo.elementos;

import java.util.Objects;

/**
 *
 * @author humberto
 */
public class Aresta implements Comparable<Aresta> {

    private Vertice origem;
    private Vertice destino;
    private double peso;
    public TipoAresta tipoAresta;

    public Aresta(Vertice origem, Vertice destino) {
        this(origem, destino, 1);
    }

    public Aresta(Vertice origem, Vertice destino, double peso) {
        if (origem == null | destino == null) {
            throw new RuntimeException("Ligação inválida");
        }
        this.origem = origem;
        this.destino = destino;
        this.peso = peso;
    }

    public Vertice origem() {
        return origem;
    }

    public void setarOrigem(Vertice origem) {
        this.origem = origem;
    }

    public Vertice destino() {
        return destino;
    }

    public void setarDestino(Vertice destino) {
        this.destino = destino;
    }

    public double peso() {
        return peso;
    }

    public void setarPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Aresta other = (Aresta) obj;
        if (!Objects.equals(this.origem, other.origem)) {
            return false;
        }
        if (!Objects.equals(this.destino, other.destino)) {
            return false;
        }
        if (Double.doubleToLongBits(this.peso) != Double.doubleToLongBits(other.peso)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + Objects.hashCode(this.origem);
        hash = 29 * hash + Objects.hashCode(this.destino);
        hash = 29 * hash + (int) (Double.doubleToLongBits(this.peso) ^ (Double.doubleToLongBits(this.peso) >>> 32));
        return hash;
    }

    @Override
    public String toString() {
        return "Aresta{ " + origem.toString() + "-(" + peso + ")->" + destino.toString() + " }";
    }

    @Override
    public int compareTo(Aresta o) {
//        String origem = String.valueOf(this.peso*3) + String.valueOf(this.destino.id()*5+1) + String.valueOf(this.origem.id()*7 + 1);
//        String destino = String.valueOf(o.peso*3) + String.valueOf(o.destino.id()*5 + 1) + String.valueOf(this.origem.id()*7 + 1);
//
//        return origem.toUpperCase().compareTo(destino.toUpperCase());
        if (this.origem.equals(o.origem)) {
            if (this.destino.equals(o.destino)) {
                if (this.peso == o.peso) {
                    return 0;
                } else {
                    if (this.peso < o.peso) {
                        return -1;
                    }
                    return 1;
                }
            } else {
                if (this.destino.id() < o.destino.id()) {
                    return -1;
                }
                return 1;
            }
        } else {
            if (this.origem.id() < o.origem.id()) {
                return -1;
            }
            return 1;
        }


    }
}
