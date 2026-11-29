public class binary {
    public static void main(String args[]) {
        int numbers[] = {2,4,6,8,10,12,14,16};
        int key =25;
        System.out.println("the index is:" + binarysearch(numbers, key));
    }

    public static int binarysearch(int numbers[], int key) {
        int i, low =0;
        int high = numbers.length - 1;
        // int mid=(low+high)/2;
        while (low <= high) 
        {
            int mid = (low + high) / 2;
            if (numbers[mid] == key)
                return mid;

            if (key < numbers[mid]) {
                high = mid - 1;
            }
             else {
                low = mid + 1;
            }

        }
        return -1;
    }

}