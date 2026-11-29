import java.util.*;

public class activityselection {
    public static void activityselection(int[] start, int[] end) {//O(n)
        //sorting of end array
        int activities[][] = new int[start.length][3];
        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        //lambda function -> short form of a bigger fn
        Arrays.sort(activities, Comparator.comparingDouble(o->o[2]));

        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        // maxAct = 1;
        // ans.add(0);
        // int lastEnd = end[0];
        // for (int i = 1; i < start.length; i++) {
        //     if (start[i] >= lastEnd) {
        //         maxAct++;
        //         ans.add(i);
        //         lastEnd = end[i];
        //     }
        // }
        // System.out.println("Max activities performed="+maxAct);
        // System.out.println(ans);
        maxAct = 1;//O(nlogn)
        ans.add(activities[0][0]);
        int lastEnd = activities[0][2];
        for (int i = 1; i < start.length; i++) {
            if (activities[i][1] >= lastEnd) {
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }
        System.out.println("Max activities performed="+maxAct);
        System.out.println(ans);
        
    }
    public static void main(String args[]){
        int[] start={1,3,0,5,8,5};
        int[] end = { 2, 4, 6, 7, 9, 9 };
        activityselection(start,end);
    }
}