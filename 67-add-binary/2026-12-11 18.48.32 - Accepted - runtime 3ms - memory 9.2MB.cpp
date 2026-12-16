class Solution {
public:
    string addBinary(string num1, string num2) {
        string res = "", next = "0";
        while (num1.length() > num2.length()) num2.insert(0, "0");
        while (num2.length() > num1.length()) num1.insert(0, "0");

        for (int i = num1.length() - 1; i >= 0; i--) {
            if (num1[i] == num2[i] && num1[i] == '1' && next == "1") {
                res.insert(0, "1");
                next = "1";
            } else if (num1[i] == num2[i] && num1[i] == '1' && next != "1") {
                res.insert(0, "0");
                next = "1";
            } else if (num1[i] == num2[i] && num1[i] != '1' && next == "1") {
                res.insert(0, "1");
                next = "0";
            } else if (num1[i] != num2[i] && next != "1") {
                res.insert(0, "1");
            } else if (num1[i] != num2[i] && next == "1") {
                res.insert(0, "0");
                next = "1";
            } else {
                res.insert(0, "0");
                next = "0";
            }
        }
        if (next == "1") res.insert(0, "1");
        return res;
    }
};
