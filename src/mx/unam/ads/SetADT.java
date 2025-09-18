package mx.unam.ads;

import java.util.ArrayList;

public class SetADT<T> {
    private ArrayList<T> data;

    public SetADT() {
        data = new ArrayList<>();
    }

    // Regresa el numero de elementos en el conjunto
    public int longitud() {
        return data.size();
    }

    // Regresa true si el elemento existe en el conjunto
    public boolean contiene(T elemento) {
        return data.contains(elemento);
    }

    // Agrega un elemento si no existe
    public boolean agregar(T elemento) {
        if (!data.contains(elemento)) {
            data.add(elemento);
            return true;
        }
        return false;
    }

    // Elimina un elemento
    public boolean eliminar(T elemento) {
        return data.remove(elemento);
    }

    // Regresa la representación en cadena del conjunto
    public String toString() {
        String resultado = "{ ";
        for (T t : data) {
            resultado += t.toString() + " ";
        }
        resultado += "}";
        return resultado;
    }

    // Compara si dos conjuntos son iguales
    public boolean equals(SetADT<T> otroConjunto) {
        return this.data.equals(otroConjunto.data);
    }

    // Verifica si el conjunto es subconjunto de otro conjunto
    public boolean esSubConjunto(SetADT<T> otroConjunto) {
        return otroConjunto.data.containsAll(this.data);
    }

    // Devuelve la union de dos conjuntos
    public SetADT<T> union(SetADT<T> otroConjunto) {
        SetADT<T> unionConjunto = new SetADT<>();
        unionConjunto.data.addAll(this.data);
        for (T elem : otroConjunto.data) {
            if (!unionConjunto.data.contains(elem)) {
                unionConjunto.data.add(elem);
            }
        }
        return unionConjunto;
    }

    // Devuelve la interseccion de dos conjuntos
    public SetADT<T> interseccion(SetADT<T> otroConjunto) {
        SetADT<T> interseccionConjunto = new SetADT<>();
        for (T elem : this.data) {
            if (otroConjunto.data.contains(elem)) {
                interseccionConjunto.data.add(elem);
            }
        }
        return interseccionConjunto;
    }

    // Devuelve la diferencia de dos conjuntos
    public SetADT<T> diferencia(SetADT<T> otroConjunto) {
        SetADT<T> diferenciaConjunto = new SetADT<>();
        for (T elem : this.data) {
            if (!otroConjunto.data.contains(elem)) {
                diferenciaConjunto.data.add(elem);
            }
        }
        return diferenciaConjunto;
    }
}