import java.util.*;

class Solution {
    public String solution(String X, String Y) {
        StringBuilder sb = new StringBuilder();
        HashMap<Character, Integer> hm = new HashMap<>();
        for(int i=0; i<X.length(); i++) {
            hm.put(X.charAt(i), hm.getOrDefault(X.charAt(i) , 0) + 1);
        }
        char[] arr = Y.toCharArray();
        Arrays.sort(arr);
        boolean check = true;
        for(int i=arr.length - 1; i>=0; i--) {
            if(hm.containsKey(arr[i]) && hm.get(arr[i]) > 0) {
                hm.put(arr[i], hm.get(arr[i]) - 1);
                sb.append(arr[i]);
                if(arr[i] != '0') {
                    check = false;
                }
            }
        }
        if(sb.length() == 0) {
            return "-1";
        }
        if(check) {
            return "0";
        }
        return sb.toString();
    }
}