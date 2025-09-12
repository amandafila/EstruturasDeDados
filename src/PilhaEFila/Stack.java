package PilhaEFila;

public class Stack<T>{
    Node<T> top;

    public Stack(){
        top = null;
    }

    public void push(T data){
        Node<T> no = new Node<>(data);
        no.setPrevious(top);
        top = no;
    }

    public T pop(){
        if(top == null){
            return null;
        }
        T current = top.getElement();
        top = top.getPrevious();
        return current;
    }

    public void clear(){
        top = null;
    }

    public boolean isEmpty(){
        return top == null;
    }

    public void printStack(){
        Node<T> atual = top;
        while (true){
            System.out.println(atual.getElement());
            atual = atual.getPrevious();
            if(atual == null){
                break;
            }
        }
    }

}
