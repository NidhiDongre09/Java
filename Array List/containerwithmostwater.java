import java.util.ArrayList;

public class containerwithmostwater {

    public static int bruteforce(ArrayList<Integer> height) {  //O(n^2)
        int maxWater = 0;
        for (int i = 0; i < height.size(); i++) {
            for (int j = i + 1; j < height.size(); j++) {
                int ht = Math.min(height.get(i), height.get(j));
                int wd = j - i;
                int water = ht * wd;
                maxWater = Math.max(water, maxWater);

            }
        }
        return maxWater;

    }

    public static int twopointerapproach(ArrayList<Integer> height){//O(n)
        int maxWater = Integer.MIN_VALUE;
        int currwater = 0;
        int lp = 0;
        int rp = height.size() - 1;
        while (lp < rp) {
            int ht = Math.min(height.get(lp), height.get(rp));
            int wd = rp - lp;
            currwater = ht * wd;
            maxWater = Math.max(currwater, maxWater);
            if (height.get(lp) < height.get(rp))
                lp++;
            else
                rp--;
        }
        return maxWater;
    }
    

    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println(bruteforce(height));
        System.out.println(twopointerapproach(height));

    }
}
