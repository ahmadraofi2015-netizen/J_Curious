public class Linear_search {


    public static void main(String[] args) {


        int[] num = {5, 6, 7, 8, 9, };
        int target = 5;

        int result_1 = binarysearch(num, target);
        int result_2 = binarysearch(num, target);

        if(result_1 != -1) {
            System.out.println("result: " + result_1);

        }else {
            System.out.println("Element not found!");
        }
    }

    private static int binarysearch(int[] num, int target) {

        // 5,6,7,8,9
        int left = 0;
        int right = num.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;
            if (num[mid] == target) {
                return mid;
            } else if (num[mid] < target) {

                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    private static int linearsearch(int[] num, int target) {

        for (int i = 0; i < num.length; i++) {

            if (num[i] == target) {
                return i;
            }
        }

        return -1;
    }


}
