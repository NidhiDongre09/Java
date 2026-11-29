public class friendspairing {
    public static int friends(int n){
        //base case
        if(n==1||n==2){
            return n;
        }
        // //choice
        // //single
        // int fnm1=friends(n-1);
        // //pair
        // int fnm2=friends(n-2);

        // int pairways=(n-1)*fnm2;

        // int totalways=fnm1+pairways;

        // return totalways;

        //in single line
        return friends(n-1)+(n-1)*friends(n-2);

    }
    public static void main(String[] args) {
        System.out.print(friends(3));
        
    }
}
