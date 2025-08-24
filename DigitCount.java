class DigitCount {
    public static void main(String[] args) {
        System.out.println(countDigit(233333));
    }
    public static int countDigit(int n) {
        if(n == 0) {
            return 1;
        }
        n = Math.abs(n);
        int count = 0;
        while(n != 0) {
            count += 1;
            n = n/10;
        }
        return count;
    }
}