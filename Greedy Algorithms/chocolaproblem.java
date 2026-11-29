import java.util.*;

public class chocolaproblem {
    public static void main(String[] args) {
        // int n=4,m=6;
        Integer ver[]={2,1,3,1,4};//m-1
        Integer hor[] = { 4, 1, 2 };//n-1
        
        Arrays.sort(ver, Comparator.reverseOrder());
        Arrays.sort(hor, Comparator.reverseOrder());

        int h=0,v=0;
        int hp = 1, vp = 1;
        int cost = 0;
        
        while (h < hor.length && v < ver.length) {
            //vertical cost < hor cost
            if (ver[v] <= hor[h]) {//horizontal cut
                cost += (hor[h] * vp);
                hp++;
                h++;
            }
            else {//vertical cut
                cost += (ver[v] * hp);
                vp++;
                v++;
            }
        }
        while (h < hor.length) {
            cost += (hor[h] * vp);
            hp++;
            h++;
        }
        while (v < ver.length) {
            cost += (ver[v] * hp);
            vp++;
            v++;
        }

        System.out.println("Min cost = "+cost);
    }
}
