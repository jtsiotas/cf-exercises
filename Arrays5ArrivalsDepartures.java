package gr.aueb.cf.cf9.exercises;

import java.util.Arrays;

public class Arrays5ArrivalsDepartures {
    public static void main(String[] args) {
        int[][] arr = {{1012, 1136},{1317, 1417}, {1015, 1020}};
        int[][] arrivalsDepartures = new int[2*arr.length][2];
        //int[] arrivals = new int[arr.length];
        int k = 0;
        for (int i = 0;  i <arr.length; i++){
                arrivalsDepartures[k][0] = arr[i][0];
                arrivalsDepartures[k][1] = 1;
                k++;
                arrivalsDepartures[k][0] = arr[i][1];
                arrivalsDepartures[k][1] = 0;
                k++;

                //arrivalsDepartures[i+1][0] = arr[i+1][0];
                //arrivalsDepartures[i+1][1] = 0;
        }
        Arrays.sort(arrivalsDepartures, (a, b) -> Integer.compare(a[0], b[0]));
        System.out.println(Arrays.deepToString(arrivalsDepartures));
        int maxCars = 0;
        int currentCars = 0;
        for (int i = 0;  i <arrivalsDepartures.length; i++){
            if (arrivalsDepartures[i][1] == 1){
                currentCars ++;
                maxCars = Math.max(maxCars, currentCars);
            }
            else{
                //εδω υπήρχε λάθος στο logic ότι αντί να μειώνεις τα αυτοκίνητα τα εξαφανίζεις
                currentCars --;
                }
        }

        System.out.println("Max cars are " + maxCars);

    }
}
