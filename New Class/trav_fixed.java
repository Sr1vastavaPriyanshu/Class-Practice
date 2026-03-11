public class trav_fixed {
    public static void main(String[] args) {
        int[] arr = {12, 3, 4, 5, 7, 8};

        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        if (arr.length == 1) {
            System.out.println("Largest: " + arr[0]);
            System.out.println("No second largest element (array has only one element)");
            return;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        boolean hasSecond = false;

        for (int v : arr) {
            if (v > largest) {
                secondLargest = largest;
                largest = v;
                if (secondLargest != Integer.MIN_VALUE) hasSecond = true;
            } else if (v > secondLargest && v != largest) {
                secondLargest = v;
                hasSecond = true;
            }
        }

        System.out.println("Largest: " + largest);
        if (!hasSecond) {
            System.out.println("No second largest element (all elements equal or only one distinct value)");
        } else {
            System.out.println("Second largest: " + secondLargest);
        }
    }
}
