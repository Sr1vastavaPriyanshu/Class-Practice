import java.util.Scanner;
public class ReverseVowelOfString{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String a=sc.nextLine();
        char ab[] = a.toCharArray();

        int start=0;
        int end=a.length()-1;
        for (int i = 0; i < ab.length-1; i++) {
            if(ab[i]=='a' || ab[i]=='e' || ab[i]=='i'  || ab[i]=='o' || ab[i]=='u' ){
                    while (start<end) {
                    char temp=ab[start];
                    ab[start]=ab[end];
                    ab[end]=temp;
                    start++;
                    end--;
            }

            }
        }
        System.out.println(new String(ab));
    }
}
