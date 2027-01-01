class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while (n != 1 && !set.contains(n)) {
            set.add(n);
            n = getNumber(n);
        }
        return n == 1;
    }

     private int getNumber(int number) {
        int temp = number;
        int total = 0;
        while (temp != 0) {
            int remainder = temp % 10;
            total += remainder * remainder;
            temp = temp / 10;
        }
        return total;
    }

}
