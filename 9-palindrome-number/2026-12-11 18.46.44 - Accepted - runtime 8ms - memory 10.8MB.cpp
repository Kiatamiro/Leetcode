class Solution {
public:
    bool isPalindrome(int x) {
        if (x < 0) return false;
        if (x == 0) return true;

        int y = log10(x) + 1;
        vector<int> mas(y);
        int temp = x;
        for (int i = 0; i < y; i++) {
            mas[i] = temp % 10;
            temp /= 10;
        }

        for (int i = 0; i < y / 2; i++) {
            if (mas[i] != mas[y - 1 - i]) {
                return false;
            }
        }
        return true;
    }
};
