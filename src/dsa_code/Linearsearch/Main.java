package Linearsearch;

public class Main {
    static void main(String[] args) {
        int[] arr = {23,43,45,64,67,87,98};
        System.out.println(linearSearch(arr,87));
    }
    // if search for value and pass index
    static int linearSearchByIndex(int[] num, int target){
        if(num.length == 0){
            return -1;
        }
        for(int index = 0; index < num.length; index++){
            if(target == num[index]){
                return target;
            }
        }
        return -1;
    }
    // in boolean
    static Boolean linearSearchInBool(int[] num, int target){
        if(num.length == 0){
            return false;
        }
        for(int index = 0; index < num.length; index++){
            if(target == num[index]){
                return true;
            }
        }
        return false;
    }



    // if search for index then this
    static int linearSearch(int[] num, int target){
        if(num.length == 0){
            return -1;
        }
        for(int index = 0; index < num.length; index++){
            if(target == num[index]){
                return index;
            }
        }
        return -1;
    }
}
