import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    public int[] sortArray(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        return mergeSort(nums, low, high);
    }

    //using merge sort
    private int[] mergeSort(int[] nums, int low, int high){
        if(low >= high){
            return nums;
        }
        int mid = (low + high)/2;
        mergeSort(nums, low, mid);
        mergeSort(nums, mid+1, high);
        return merge(nums, low, mid, high);
    }

    private int[] merge(int[] nums, int low, int mid, int high){
        int[] temp = new int[nums.length];
        int left = low;
        int right = mid + 1;
        int tempIndex = 0;

        //compare both array and sort and place into a temp array
        while(left <= mid && right <= high){
            if(nums[left] <= nums[right]){
                temp[tempIndex] = nums[left];
                //temp.add(nums[left]);
                left++;
            }else{
                temp[tempIndex] = nums[right];
                //temp.add(nums[right]);
                right++;
            }
            tempIndex++;
        }

        //when some extra value remain in left side
        while(left <= mid){
            //temp.add(nums[left]);
            temp[tempIndex] = nums[left];
            left++;
            tempIndex++;
        }

        //when some extra value remain in right side
        while(right <= high){
            //temp.add(nums[right]);
            temp[tempIndex] = nums[right];
            right++;
            tempIndex++;
        }

        //copy sorted array to main array
        for(int i = low; i<=high; i++){
            nums[i] = temp[i - low];
        }

        return nums;
    }
}