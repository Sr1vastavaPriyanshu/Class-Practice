
public class Main{
    public static void main(String [] args){
        

        String str = "Hello";
        char [] arr = str.toCharArray();
        
        int i = 0;
        int j = str.length() - 1;

        while (i<j){
            char temp = arr[i];
            arr [i] = arr [j];
            arr[j]= temp;

            i++;
            j--;

            String reversed = new String(arr);
            System.out.println(reversed);
        }
    }
}