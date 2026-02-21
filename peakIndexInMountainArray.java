//852
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        // int start = 0;
        // int end = arr.length -1;

        // while (start < end) {
        //     int mid = start + (end - start) / 2;
        //     if (arr[mid] > arr[mid+1]) {
        //         // you are in decreasing part in arr
        //         // this may be ans but look at left side
        //         //this is why end != mid - 1
        //         end = mid;
        //     } else {
        //         // you are in increasing part in arr
        //         // this may be ans but look at right side
        //         start = mid + 1; //because mid+1 > mid
        //     }
        // }
        // //in the end, start == end  & pointing to the largest no because of the 2 checks2
        // // start & end are always trying to find max element in the above 2 checks
        // // hence, when they are pont to just 1 no , it is max no
        // return start;
        // // return end;  // it is also correct cuz in end, start and end are pointing to just 1 no 








        int first = 0;
        int last = arr.length-1;

        while(first < last){
            int mid = first + (last-first)/2;

            if(arr[mid] > arr[mid+1]){
                last = mid;
            } else {
                first = mid + 1;
            }
        }
        return first;

    }
}
