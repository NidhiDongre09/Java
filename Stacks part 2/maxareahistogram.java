import java.util.*;

public class maxareahistogram {
    public static void maxArea(int arr[]) { //O(n)
        int n = arr.length;
        int maxArea = 0;

        //Next smaller right//O(n)
        int[] nsr = new int[n];
        Stack<Integer> s = new Stack<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsr[i] = arr.length;
            }
            else {
                nsr[i] = s.peek();
            }
            s.push(i);
        }
        
        //next smaller left  //O(n)
        int[] nsl = new int[n];
        s = new Stack();
        for (int i = 0; i <n; i++) {
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsl[i] =-1;
            }
            else {
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        //Current area; width=j-i-1 (i.e) =nsr[i]-nsl[i]-1   //O(n)
        for (int i = 0; i < n; i++) {
            int height = arr[i];
            int width = nsr[i] - nsl[i] - 1;
            int currArea = height * width;
            maxArea = Math.max(maxArea, currArea);
        }
        System.out.println("Maximus area under the histograms is:"+maxArea);
    }
    public static void main(String[] args) {
        int arr[] = { 2, 1,5,6,2,6};//heights in histogram
        maxArea(arr);
    }
}
