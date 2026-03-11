public class printing {
    public static void main(String[] args) {
        int x = 2134;
        String s = Integer.toString(x);
        String rev = "";
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            rev = ch + rev;
        }
        int y = Integer.parseInt(rev);
        System.out.println(y);
    }
}