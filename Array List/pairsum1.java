import java.util.ArrayList;

public class pairsum1 {

    public static boolean bruteforce(ArrayList<Integer> list, int target) {//O(n^2)
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                int sum = list.get(i) + list.get(j);
                if (sum == target) {
                    return true;
                }

            }
        }
        return false;
    }
    
    public static boolean twopointerapproach(ArrayList<Integer> list, int target) {//O(n)
        int lp=0;
        int rp=list.size()-1;
        while (lp < rp) {
            if (list.get(lp) + list.get(rp) == target) {
                return true;
            } else if (list.get(lp) + list.get(rp) < target) {
                lp++;
            } else {
                rp--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        int target = 33;
        System.out.println(bruteforce(list,target));
        System.out.println(twopointerapproach(list,target));
    }
}
