public class maxsubarray2 {
   public static void prefix_sum(int arr[])
   {
    int sum=0,i,j, n=arr.length,max=Integer.MIN_VALUE;
    int prefix[]=new int[arr.length];
    prefix[0]=arr[0];
    for(i=1;i<=n;i++)
    {
        prefix[i]=prefix[i-1]+arr[i];
    }

    for(i=0;i<n;i++)
    {
        for(j=i;j<n;j++)
        {
            sum=i==0?prefix[j]:prefix[j]-prefix[i-1];
            if(sum>max)
            {
                 max=sum;
            }
        }      
    }
    System.out.println("maxsum:"+max);    
   }
   public static void main(String args[])
    {
        int arr[]={1,-2,6,-1,3};
        prefix_sum(arr);
       
    }
}
