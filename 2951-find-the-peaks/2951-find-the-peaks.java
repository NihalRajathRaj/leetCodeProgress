class Solution {
    public List<Integer> findPeaks(int[] mountain) {
        ArrayList<Integer> result = new ArrayList<>();
        // if (mountain[0] > mountain[1])  result.add(0);
        for (int i=1; i<mountain.length-1; i++){
            if (mountain[i] > mountain[i-1] && mountain[i] > mountain[i+1]){
                result.add(i);
            }
        }
        return result;
    }
}