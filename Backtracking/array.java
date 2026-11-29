public class array{
    public static void changearray(int arr[],int i,int val){
        //base case
        if(i==arr.length){
            printArr(arr);
            return;
        }
        //recursion
        arr[i]=val;
        changearray(arr,i+1,val+1);
        arr[i]=arr[i]-1;//backtracking step
        
    }
    public static void printArr(int arr[]){
        System.out.print("[");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
            
           
        }
        System.out.print("]");

    }


    public static void main(String[] args) {
        int arr[]=new int[5];
        changearray(arr,0,1);
        printArr(arr);
    }
}