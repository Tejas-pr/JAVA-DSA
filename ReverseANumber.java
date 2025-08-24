public class ReverseANumber {
    public static void main(String[] args) {
        System.out.println(reverse(1234));
    }

    public static int reverse(int x) {
        int original = x;
        int reverse = 0;
        while(original != 0) {
            int n = original % 10;
            reverse = n + reverse * 10;
            original = original / 10;
        }
        return reverse;
    }
}
