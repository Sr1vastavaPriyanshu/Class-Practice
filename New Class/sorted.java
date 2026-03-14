public class sorted{
    public static void main(String[] args) {
        int arr[] = {23,4,45};
        int sort[] = new int[arr.length];
        for(int i = 0; i<arr.length; i++){
            int count = 0;
            for(int j = 0; j<arr.length; j++){
                if(arr[i] > arr[j]){
                    count++;
                }
            }
            System.out.println(arr[i]);
            sort[count] = arr[i];
        }
    }
}