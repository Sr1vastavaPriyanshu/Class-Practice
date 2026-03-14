public class Reverse{
    public static void main(String[] args) {
        String s = "Technical";
        String vol = "aeiouAEIOU";
        char[] arr = s.toCharArray();

        int l = s.length() - 1;
        for(int i = 0; i<s.length(); i++){
            char temp = s.charAt(i);
            if (String.valueOf(temp).equals(vol)){
                char temp2 = s.charAt(l);
                if (String.valueOf(temp2).equals(vol)){
                    char temp3 = arr[i];
                    arr[i] = arr[l];
                    arr[l] = temp3;

                l--;
                }
            }
            else{
                l--;
            }
            }

            System.out.println(new String(arr));

        }
        
    }