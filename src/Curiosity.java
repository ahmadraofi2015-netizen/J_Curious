import java.util.Scanner;

public class Curiosity {



        public static void main(String[] args) {
            DLL<Integer> list = new DLL<>();

            list.addFirst(10);
            list.addLast(20);
            list.addFirst(5);
            list.addLast(30);

            System.out.println("List: " + list);
            System.out.println("First: " + list.first());
            System.out.println("Last: " + list.last());

            System.out.println("Removed first: " + list.removeFirst());
            System.out.println("Removed last: " + list.removeLast());

            System.out.println("List after removals: " + list);
            System.out.println("Size: " + list.size());
        }

}
