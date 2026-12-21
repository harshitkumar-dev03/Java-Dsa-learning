package Binary_search;

public class Main {
    static void main(String[] args) {
         int[] arr = {-18,-12,0,1,2,3,4,5,6,7,8,9,10,56};
        System.out.println(binarySearch(arr,56));
    }
    static int binarySearch(int[] num, int target){
        int start = 0;
        int end = num.length-1;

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
        return -1;
    }
}
