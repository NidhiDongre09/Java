public class Bubblesort {
    public static void main(String args[])
    {
        int arr[]={5,4,3,2,1};
        bubblesort(arr);
         System.out.println("The sorted array is:");
        for(int i=0;i<arr.length;i++)
        {
           System.out.print(arr[i]+"\t");
        }

    }
    public static void bubblesort(int arr[]){
        int terms,j,swap=0;
        for(terms=0;terms<=arr.length-2;terms++)
        {
            for(j=0;j<=arr.length-2-terms;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swap++;
                }
            }
        }
        System.out.println("Number of swaps is:"+swap);

    }
}
