
import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

public class Prior_queue {

    public static void main(String[] args) {


        Queue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());

        queue.offer(3);
        queue.offer(5);
        queue.offer(4);
        queue.offer(2);
        queue.offer(1);


        while(!queue.isEmpty()){

            System.out.println(queue.poll() + " ");
        }


    }
}
