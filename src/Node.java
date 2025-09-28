// Clase de nodo con datos necesarios para manejarse en la pila
public class Node {
    String data;
    Node next;

    // Nodos que contienen la información y el puntero para las listas a crear.
    public Node(String data){
        this.data=data;
        this.next=null;
    }
}