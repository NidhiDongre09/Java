public class insertionsort {
    public static void main(String args[])
    {
        int arr[]={5,4,3,2,1};
        insertionsort(arr);
         System.out.println("The sorted array is:");
        for(int i=0;i<arr.length;i++)
        {
           System.out.print(arr[i]+"\t");
        }

    }
    public static void insertionsort(int arr[])
    {
        for(int i=1;i<arr.length;i++)
        {
            int cur=arr[i];
            int prev=i-1;
            // while(prev>=0&&arr[prev]>arr[cur])
            // {
            //     int temp=arr[prev];
            //     arr[prev]=arr[cur];
            //     arr[cur]=temp;
            // }

            //finding out the correct position to insert
            while(prev>=0&&arr[prev]>cur)
            {
                arr[prev+1]=arr[prev];
                prev--;
            }
            //insertion
            arr[prev+1]=cur;

        }
    }
}
