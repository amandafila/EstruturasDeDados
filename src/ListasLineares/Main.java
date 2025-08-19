package ListasLineares;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> teste1 = new ArrayList<>();
        teste1.add("a");
        teste1.add("b");
        teste1.add("c");
        teste1.add("d");
        teste1.print();

        Object[] arr = teste1.toArray();
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
