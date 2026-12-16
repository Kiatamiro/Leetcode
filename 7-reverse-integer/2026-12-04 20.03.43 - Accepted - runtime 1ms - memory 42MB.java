class Solution {
    public int reverse(int x) {
        // -2147483648 при умножении на -1 переполнится, а его реверс всё равно не влезет в int
        if (x == Integer.MIN_VALUE) {
            return 0;
        }

        boolean check = false;
        if (x < 0) {
            check = true;
            x *= -1;
        }

        int res = 0;
        while (x > 0) {
            int digit = x % 10;

            // Проверяем, не выйдет ли res * 10 + digit за пределы Integer.MAX_VALUE (2147483647)
            if (res > (Integer.MAX_VALUE - digit) / 10) {
                return 0;
            }

            res = res * 10 + digit;
            x /= 10;
        }

        return check ? -res : res;
    }
}
