public class lastocc {
    //  public static int last(int arr[],int i,int key){
    
    //     if(arr[i]==key)
    //     {
    //         return i;
    //     }
    //     if(i==0)
    //     {
    //         return -1;
    //     }
    //     return last(arr,i-1,key);
    // }
    public static int last(int arr[],int i,int key){
        if(i==arr.length)
        {
            return -1;
        }
        int isFound=last(arr,i+1,key);
        if(isFound==-1&&arr[i]==key){
            return i;
        }
        return isFound;
    }

    public static void main(String[] args) {
        int arr[]={1,2,3,5,5,5,5,0};
        // int i=0, key=4;
        System.out.println(last(arr,0,5));
    }
}
