public class alsotrav {
    public static void main(String[] args) {
        int arr[] = {12, 3, 4, 5, 7, 89};
        int big, secondel;  

        if(arr[0] > arr[1]){
            big = arr[0];
            secondel = arr[1];
        }
        else{
            big = arr[1];
            secondel = arr[0];
        }

        for (int i = 2; i < arr.length; i++) {

            if (arr[i] > big) {
                secondel = big;
                big = arr[i];
            } 
            else if (arr[i] > secondel && arr[i] != big) {
                secondel = arr[i];
            }
        }

        System.out.println("Largest: " + big);
        if (secondel == Integer.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println("Second Largest: " + secondel);
        }
    }
}
