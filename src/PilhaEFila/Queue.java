package PilhaEFila;

public class Queue<T> {
    Node<T> first;
    Node<T> last;

    public Queue(){
        first = null;
        last = null;
    }
    public void enqueue(T element){
        Node <T> no = new Node(element);
        if(first == null){
            first = no;
            last = no;
        }else{
            last.setNext(no);
            last = no;
        }
    };

    public T dequeue(){
        T retornar = first.getElement();
        first = first.next;
        System.out.println("Primeiro da fila: " + first.getElement());
        System.out.println("Último da fila: " + last.getElement());
        return retornar;
    };

    public void clear(){
        first = null;
        last = null;
    };

    public boolean isEmpty(){
        if(first == null && last == null){
            return true;
        } else {return false;}
    };
}
