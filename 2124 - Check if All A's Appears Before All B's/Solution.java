class Solution {
    public boolean checkString(String s) {
        boolean Senb = false;
        for(char c : s.toCharArray()){
            if(c == 'b'){
                Senb = true;
            } else if(Senb){
                return false;
            }
        }
        return true;
    }
}