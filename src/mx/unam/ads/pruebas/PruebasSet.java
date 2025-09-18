package mx.unam.ads.pruebas;

import mx.unam.ads.SetADT;

public class PruebasSet {
    public static void main(String[] args) {
        SetADT<Integer> conjunto = new SetADT<>();
        conjunto.agregar(1);
        conjunto.agregar(2);
        conjunto.agregar(3);
        conjunto.agregar(4);
        conjunto.agregar(5);
        System.out.println("Conjunto original: " + conjunto);

        // Comprobar si un elemento esta contenido
        System.out.println("Contiene 3: " + conjunto.contiene(3));
        System.out.println("Contiene 6: " + conjunto.contiene(6));

        // Eliminar un elemento
        conjunto.eliminar(3);
        System.out.println("Conjunto después de eliminar 3: " + conjunto);

        // Comprobar si el conjunto contiene un elemento despues de eliminarlo
        System.out.println("Contiene 3 despues de eliminar: " + conjunto.contiene(3));

        // Verificar la longitud del conjunto
        System.out.println("Longitud del conjunto: " + conjunto.longitud());

        // Crear otro conjunto para probar operaciones
        SetADT<Integer> otroConjunto = new SetADT<>();
        otroConjunto.agregar(4);
        otroConjunto.agregar(5);
        otroConjunto.agregar(6);

        // Mostrar el otro conjunto
        System.out.println("Otro conjunto: " + otroConjunto);

        // Verificar si los conjuntos son iguales
        System.out.println("Son iguales: " + conjunto.equals(otroConjunto));

        // Verificar si el conjunto es subconjunto del otro
        System.out.println("Es subconjunto: " + conjunto.esSubConjunto(otroConjunto));

        // Union de conjuntos
        SetADT<Integer> unionConjunto = conjunto.union(otroConjunto);
        System.out.println("Union de conjuntos: " + unionConjunto);

        // Interseccion de conjuntos
        SetADT<Integer> interseccionConjunto = conjunto.interseccion(otroConjunto);
        System.out.println("Interseccion de conjuntos: " + interseccionConjunto);

        // Diferencia de conjuntos
        SetADT<Integer> diferenciaConjunto = conjunto.diferencia(otroConjunto);
        System.out.println("Diferencia de conjuntos: " + diferenciaConjunto);
    }
}