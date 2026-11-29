public class sumofsubarrays {
    public static void subarray(int arr[]){
        int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE,ts=0, n=arr.length;
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int sum=0;
                for(int k=i;k<=j;k++)
                {
                    System.out.print(arr[k]+" ");
                    sum=sum+arr[k];
                    if(sum<min){
                        sum=min;
                    }
                    if(sum>max){
                        sum=max;
                    }
                }
                System.out.println("The sum of subarray is:"+sum);
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total sub arrays are:"+ts);
        System.out.println("The maximum sum of subarray is:"+max);
        System.out.println("The minimum sum of subarray is:"+min);
    }
    public static void main(String args[])
    {
        int arr[]={2,4,6,8,10};
        subarray(arr);
    }

}


