package dp;

public class ActivitySelection {

    public void selectActivities() {

        int start[] = {1,3,0,5,8,5};
        int finish[] = {2,4,6,7,9,9};

        System.out.println("Selected Activities:");

        int i = 0;

        System.out.println("Activity " + i);

        for(int j=1;j<start.length;j++) {

            if(start[j] >= finish[i]) {

                System.out.println("Activity " + j);

                i = j;
            }
        }
    }
}