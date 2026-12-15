class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int[] res = new int[2];
        int i = 0;
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int num : nums) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            if (entry.getValue() > 1) {
                res[i++] = entry.getKey();
            }
        }
        return res;
    }
}