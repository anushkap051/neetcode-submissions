class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> map1 = new HashMap<Character, Integer>();
        Map<Character, Integer> map2 = new HashMap<Character, Integer>();
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();

        for (int i = 0; i < arr1.length; i++) {
            char a = arr1[i];
            map1.put(a, map1.getOrDefault(a, 0) + 1);
        }

        for (int i = 0; i < arr2.length; i++) {
            char b = arr2[i];
            map2.put(b, map2.getOrDefault(b, 0) + 1);
        }

        return map1.equals(map2);
    }
}
