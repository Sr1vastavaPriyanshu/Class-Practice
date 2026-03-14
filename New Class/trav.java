
public class trav {
    public static void main(String[] args) {
        int arr[] = {12, 3, 4, 5, 7, 8};
        int big = 0;
        int secondel = 0;
        for (int i = 0; i < arr.length; i++){
            int temp = i + 1;
            if(temp >= arr.length){
                break;
            }
            if(arr[i] > arr[temp] && arr[i] > big || arr[temp] > big){
                big = arr[i];
            }
            if(arr[temp] > arr[i] && arr[temp] > big || arr[i] > big){
                big = arr[temp];
            }
        }
        for (int i = 0; i < arr.length; i++){
            if(arr[i] == big){
                continue;
            }   
            else if(arr[i] > secondel){
                secondel = arr[i];
            }}
        System.out.println(big);
        if(secondel == 0){
            System.out.println("No second largest element");
        }
        else{
            System.out.println(secondel);
        }
    }
}