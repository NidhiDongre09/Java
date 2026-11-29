import java.util.*;
public class firstocurance {
    public static int first(int arr[],int i,int key){
    
        if(arr[i]==key)
        {
            return i;
        }
        if(i==arr.length-1)
        {
            return -1;
        }
        return first(arr,i+1,key);
    }
    public static void main(String[] args) {
        int arr[]={8,3,6,9,5,10,2,5,3};
        // int i=0, key=4;
        System.out.println(first(arr,0,5));
        
    }
    
}
