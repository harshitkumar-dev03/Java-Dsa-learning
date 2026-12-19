package Linearsearch;
public class Searchchar{
    static void main(String[] args) {
        String name = "kartik";
        System.out.println(searchChar(name ,'t'));
        System.out.println(searchCharByIndex(name,'t'));
    }
    static int searchCharByIndex(String str , char target){
        for(int index = 0; index < str.length(); index++){
            if(target == str.trim().charAt(index)){
                return index;
            }
        }
        return -1;
    }

    static Boolean searchChar(String str , char target){
       for(int index = 0; index < str.length(); index++){
           if(target == str.trim().charAt(index)){
               return true;
           }
       }
       return false;
    }
}
