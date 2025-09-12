package PilhaEFila;

public class Main {
    public static void main(String[] args) {
        DDL ddl = new DDL();
        ddl.add("a");
        ddl.add("b");
        ddl.add("c");
        ddl.add("d");
        ddl.add("e");
        ddl.add("f");
        ddl.remove(2);
        ddl.print();

    }
}
