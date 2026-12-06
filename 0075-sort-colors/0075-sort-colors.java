class Solution {
    public void sortColors(int[] nums) {
        int high = nums.length-1; 
        quickSort(nums, 0, high); 
    }

    //sort the array using quick sort
    private void quickSort(int[] arr, int low, int high){
        if(low<high){
            //find the prevote and place at correct position 
            int prevote = findPrivote(arr, low, high);
            //do the same for others
            quickSort(arr, low, prevote-1);
            quickSort(arr, prevote+1, high);
        }
    }

    //find the prevote and place at correct position
    private int findPrivote(int[] arr, int low, int high){
        int prevote = arr[low];
        int i = low;
        int j = high;
        //when i less than j
        while(i<j){
            //when value of i-th is less then equal prevote and i less than high-1 
            while(arr[i] <= prevote && i <= high-1){
                i++;
            }
            //when value of j-th is greater then equal prevote and i greater than low+1
            while(arr[j] > prevote && j >= low+1){
                j--;
            }
            if(i<j){
                swap(arr, i, j);
            }
        }
        //swap low and j on the comming array
        swap(arr, low, j);
        return j;
    }

    private void swap(int[] arr, int p1, int p2){
        int temp = arr[p1];
        arr[p1] = arr[p2];
        arr[p2] = temp;
    }
}