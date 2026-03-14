public class Sol{
    public static void main(String[] args) {
        int arr[] = {0,1,2,3,12,0};
        int res[] = new int[arr.length];
        int count = 0;

        for(int i = 0; i<arr.length; i++){
            if(arr[i]== 0){
                count = count + 1;
            }
            else{
                res[i-count] = arr[i];
            }
            System.out.println(res[i] + "this");
        }
        for(int i = 0; i<res.length; i++){
            System.out.print(res[i] + " ");
        }
    }
}