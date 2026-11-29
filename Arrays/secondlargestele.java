public class secondlargestele {
    public static int secondlargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            } else if (arr[i] > second && arr[i] < largest) {
                second = arr[i];
            }
        }
        second = -1;
        return second;
    }
    public static void main(String[] args) {
        int[] arr = { 1,1,1,1};
        System.out.println(secondlargest(arr));
    }
}