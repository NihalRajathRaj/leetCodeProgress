class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] result = new int[arr.length];
        int[] temp = arr.clone();
        Arrays.sort(temp);
        HashMap<Integer, Integer> map = new HashMap<>(arr.length);
        for (int num : temp){
            map.putIfAbsent(num, map.size()+1);
        }
        for (int i=0; i<arr.length; i++){
            result[i] = map.get(arr[i]);
        }
        return result;
    }
}