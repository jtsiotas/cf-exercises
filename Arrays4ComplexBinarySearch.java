package gr.aueb.cf.cf9.exercises;

public class Arrays4ComplexBinarySearch {

    public static void main(String[] args) {
        int index = 0;
        int[] arr  = {0, 1, 4, 4, 4, 6, 7, 8, 8, 8, 8, 8};
        int low = 0;
        int high = arr.length - 1;
        int value = 8;

        index = doRecursionBinarySearch(arr, value, low, high);

        if (index == -1) {
            System.out.println("Value not found.");
            return;
        }

        // 2. Expand Outwards to find the boundaries
        int rangeStart = index;
        int rangeEnd = index;

        // Expand Left
        while (rangeStart > 0 && arr[rangeStart - 1] == value) {
            rangeStart--;
        }

        // Expand Right
        while (rangeEnd < arr.length - 1 && arr[rangeEnd + 1] == value) {
            rangeEnd++;
        }

        System.out.printf("Value %d starts at index %d and ends at index %d%n", value, rangeStart, rangeEnd);
    } // End of main

    public static int doRecursionBinarySearch(int [] table, int el,  int low, int high){
        if (table==null) return -1;
        if (high < low) return -1;

        // Safe mid calculation
        int mid = low + (high - low) / 2;

        if (table[mid] == el){
            return mid;
        }

        // --- FIX STARTS HERE ---
        if (table[mid] > el){
            // Value at mid is BIGGER than target.
            // We must search the LOWER half (Left).
            return doRecursionBinarySearch(table, el, low, mid - 1);
        }
        else {
            // Value at mid is SMALLER than target.
            // We must search the UPPER half (Right).
            return doRecursionBinarySearch(table, el, mid + 1, high);
        }
        // --- FIX ENDS HERE ---
    }
}


