package Recursion.substring;

public class StringOperations {
    static void main(String[] args) {

    }
    static String remove(String str , char ch){
        String ans = "";
        for(int i= 0; i < str.length(); i++){
            if(str.charAt(i) != ch){
                ans = ans + str.charAt(i);
            }
        }
        return ans;
    }
    static void recRemove(String str, char ch, String ans,int index){
        if(index == str.length()){
            return ;
        }
        if(str.charAt(index) != ch){
            ans = ans + ch;
        }
        recRemove(str,ch,ans,index+1);
    }
}
