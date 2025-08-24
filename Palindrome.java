public class Palindrome {
    public static void main(String[] args) {
        System.out.println(checkPalin(121555));
        System.out.println("====================");
        System.out.println(checkPalinStrng(121555));
    }

    public static boolean checkPalin(int n) {
        int ori = n;
        int rever = 0;
        while (ori != 0) {
            int f = ori % 10;
            rever = f + rever * 10;
            ori = ori / 10;
        }
        return n == rever;
    }

    private static boolean checkPalinStrng(int n) {
        String str = String.valueOf(n);
        for (int i = 0; i < str.length() / 2; i++) {
            char start = str.charAt(i);
            char end = str.charAt(str.length() - 1 - i);

            if (start != end) {
                return false;
            }
        }
        return true;
    }
}
