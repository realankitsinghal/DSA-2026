class Solution {
    public boolean isAnagram(String s, String t) {
        char[] s1 = s.toCharArray();
        char[] s2 = t.toCharArray();
        
        // 2. Sort the array
        Arrays.sort(s1);
        Arrays.sort(s2);

        if(s1.length!=s2.length){
            return false;
        }

        for(int i=0; i<s.length(); i++){
            if(s1[i]!=s2[i]){
                return false;
            }
        }
        return true;
    }
}