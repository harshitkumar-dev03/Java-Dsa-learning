package Binary_search;

public class orderagnostic {
    static void main(String[] args) {

    }
    static int orderAgnostic(int[] num, int target){
        int start = 0;
        int end = num.length-1;
        if(num[start] < num[end]){
            while(start <= end){
                int mid = start+ (end -start)/2;

                if(target > num[mid]){
                    start = mid + 1;
                } else if (target < num[mid]) {
                    end = mid - 1;
                }else{
                    return mid;
                }
            }
        }else{
            while(start <= end){
                int mid = start+ (end -start)/2;

                if(target > num[mid]){
                    end = mid - 1;
                } else if (target < num[mid]) {
                    start = mid + 1;
                }else{
                    return mid;
                }
            }
        }
        return -1;
    }
}
