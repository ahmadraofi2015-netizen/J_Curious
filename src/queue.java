import java.util.LinkedList;
import java.util.Queue;

public class queue {


    public static void main(String []  args) {

        Queue<String>  queue = new LinkedList<String>();


        queue.offer("Ahmad ");
        queue.offer("Mohammad");
        queue.offer("Mansoor");

        queue.poll();

        System.out.println(queue);
    }
}
