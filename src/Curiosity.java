import java.util.Scanner;

public class Curiosity {


    @Override
    public String toString() {
        return "Curiosity{}";
    }

    public static void main(String[] args) {


//        Scanner scanner = new Scanner(System.in);
//
//
//        String[] fruits = new String[5];
//
//
//
//        int num = fruits.length;
//
//        for(int i = 0; i < fruits.length; i++) {
//
//            System.out.print("Enter you favorite? ");
//            fruits[i] = scanner.nextLine();
//        }
//
//        for(String fruit : fruits) {
//            System.out.print(fruit + " ");
//        }


        generics<String> generics = new generics<>("Ahmad");
        generics<String> gene3 = new generics<>("Mansoor");

        System.out.println(generics);
        System.out.println(gene3);
        generics.how();



    }
}
