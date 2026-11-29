public class maxsubarray1{
     public static void maxsubarraysum(int arr[]){
        int max=Integer.MIN_VALUE, n=arr.length;
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int sum=0;
                for(int k=i;k<=j;k++)
                {
                    sum=sum+arr[k];
                   
                }
                 if(sum>max){
                        max=sum;
                    }
                System.out.println(sum);
                // System.out.println("The sum of subarray is:"+sum);
                // // ts++;
                // System.out.println();
            }
            // System.out.println();
        }
        // System.out.println("Total sub arrays are:"+ts);
        System.out.println("The maximum sum of subarray is:"+max);
        // System.out.println("The minimum sum of subarray is:"+min);
    }
    public static void main(String args[])
    {
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        maxsubarraysum(arr);
    }
}

//Time complexity is n cube