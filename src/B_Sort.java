public class B_Sort {

    public static void main(String[] args) {


        int[] num = {9,8,7,6,5,3,4,2,1};
        int size = num.length;
        int temp = 0;

        System.out.println("Before sorting");
        for (int arr : num) {
            System.out.print(arr + " ");
        }


        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size -1; j++) {

                if (num[j] > num[j + 1]) {

                    temp = num[j];
                    num[j] = num[j + 1];
                    num[j + 1] = temp;

                }
            }
        }

        System.out.println();
        System.out.println("After sorting");
        for (int arr : num) {
            System.out.print(arr + " ");
        }


    }


}
