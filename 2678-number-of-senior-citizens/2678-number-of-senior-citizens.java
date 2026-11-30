class Solution {
    public int countSeniors(String[] details) {
        int c=0;
        for(String a:details){
            if(Integer.parseInt(a.substring(11,13))>60){
                c++;
            }
        }
        return c;
    }
}