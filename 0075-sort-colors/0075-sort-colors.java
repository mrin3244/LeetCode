class Solution {
    public void sortColors(int[] nums) {
        int high = nums.length-1; //1
        quickSort(nums, 0, high); //[0,1] 0 1
    }

    private void quickSort(int[] arr, int low, int high){
        if(low<high){
            int prevote = findPrivote(arr, low, high); //[0,1] 0 1
            quickSort(arr, low, prevote-1);
            quickSort(arr, prevote+1, high);
        }
    }

    private int findPrivote(int[] arr, int low, int high){
        int prevote = arr[low];
        int i = low;
        int j = high;

        while(i<j){
            while(arr[i] <= prevote && i <= high-1){
                i++;
            }
            while(arr[j] > prevote && j >= low+1){
                j--;
            }
            if(i<j){
                swap(arr, i, j);
            }
        }
        swap(arr, low, j);
        return j;
    }

    private void swap(int[] arr, int p1, int p2){
        int temp = arr[p1];
        arr[p1] = arr[p2];
        arr[p2] = temp;
    }
}