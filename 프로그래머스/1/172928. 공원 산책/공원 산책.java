class Solution {
    public int[] solution(String[] park, String[] routes) {
        int curX = 0;
        int curY = 0;
        for(int i=0; i<park.length; i++) {
            for(int j=0; j<park[i].length(); j++) {
                if(park[i].charAt(j) == 'S') {
                    curX = j;
                    curY = i;
                    break;
                }
            }
        }
        for(String route : routes) {
            String[] str = route.split(" ");
            int tmp = Integer.parseInt(str[1]);
            if(str[0].equals("N")) {
                if(curY - tmp < 0) {
                    continue;
                }
                boolean check = false;
                for(int i=1; i<=tmp; i++) {
                    if(park[curY - i].charAt(curX) == 'X') {
                        check = true;
                        break;
                    }
                }
                if(check) {
                    continue;
                }
                curY -= tmp;
            }
            if(str[0].equals("E")) {
                if(curX + tmp > park[1].length() - 1) {
                    continue;
                }
                boolean check = false;
                for(int i=1; i<=tmp; i++) {
                    if(park[curY].charAt(curX + i) == 'X') {
                        check = true;
                        break;
                    }
                }
                if(check) {
                    continue;
                }
                curX += tmp;
            }
            if(str[0].equals("W")) {
                if(curX - tmp < 0) {
                    continue;
                }
                boolean check = false;
                for(int i=1; i<=tmp; i++) {
                    if(park[curY].charAt(curX - i) == 'X') {
                        check = true;
                        break;
                    }
                }
                if(check) {
                    continue;
                }
                curX -= tmp;
            }
            if(str[0].equals("S")) {
                if(curY + tmp > park.length - 1) {
                    continue;
                }
                boolean check = false;
                for(int i=1; i<=tmp; i++) {
                    if(park[curY + i].charAt(curX) == 'X') {
                        check = true;
                        break;
                    }
                }
                if(check) {
                    continue;
                }
                curY += tmp;
            }
        }
        int[] answer = new int[2];
        answer[0] = curY;
        answer[1] = curX;
        return answer;
    }
}