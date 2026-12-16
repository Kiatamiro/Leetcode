class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] res = new String[n];
        int cola = 0, colb = 0;

        for (int i = 0; i < n; i++) {
            if (rain[i] == 0) {
                res[i] = "None";
            } else {
                boolean rainTomorrow = (i + 1 < n && rain[i + 1] == 1);
                
                if (rainTomorrow && cola <= colb) {
                    res[i] = "Alice";
                    cola++;
                } else {
                    res[i] = "Bob";
                    colb++;
                }
            }
        }
        return res;
    }
}
