class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> hola = new LinkedHashSet<>();
        for (int i = 0; i < nums.length; i++) {
            hola.add(nums[i]); 
        }
        
        int index = 0;
        for (int num : hola) {
            nums[index] = num; 
            index++;
        }
        
        return hola.size(); 
    }
}
