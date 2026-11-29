public class reverse2 {
    public static void reverse(int numbers[])
    {
        int first=0, last=numbers.length-1;
        while(first<last)
        {
            numbers[first]=numbers[first]+numbers[last];
            numbers[last]=numbers[first]-numbers[last];
            numbers[first]=numbers[first]-numbers[last];
            first++;
            last--;
        }


    }
    public static void main(String args[])
    {
        int numbers[]={2,4,6,8,10};
        reverse(numbers);
        System.out.println("The reversed array is:");
        for(int i=0;i<numbers.length;i++)
        {
            System.out.print(numbers[i]+" ");
        }
    }
}



