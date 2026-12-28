class Solution {
    public int firstUniqChar(String s) {
      int [] freq = new int [26];
      for(char c : s.toCharArray()) {
            freq[c-'a']++;
        }
        int index = 10000000;
        for(int i = 0 ; i < 26 ; i++) {
            if (freq[i] == 1) index = Math.min(index, s.indexOf('a'+i));
        }
        return index == 10000000 ? -1:index; 

    }
}