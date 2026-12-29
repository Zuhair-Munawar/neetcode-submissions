class Solution {
    public boolean isAnagram(String s, String t) {
        
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();

        Arrays.sort(sArr);
        Arrays.sort(tArr);

        if (Arrays.compare(sArr,tArr) == 0){
            return true;
        }

        return false;

    }
}
