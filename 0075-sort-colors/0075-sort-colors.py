class Solution(object):
    def sortColors(self, nums):
        """
        :type nums: List[int]
        :rtype: None Do not return anything, modify nums in-place instead.
        """
        quickSort(nums, 0, len(nums)-1)

#class Solution:
#    def sortArray(self, nums: list[int]) -> list[int]:
#        return quickSort(nums, 0, len(nums)-1)

def quickSort(arr, low, high):
    # print(arr[low], arr[high])
    if(low<high):
        pivot = pivotSelection(arr, low, high)
        #print(arr,arr[low], arr[pivot], arr[high])
        quickSort(arr,low, pivot-1)
        quickSort(arr, pivot+1, high)

def pivotSelection(arr, low, high):
    #print("From Pivot Selection", arr, arr[low], arr[high])
    pivot = arr[low]
    i = low
    j = high
    while(i<j):
        while(arr[i]<=pivot and i<=high-1):
            i+=1
        while(arr[j]>pivot and j>=low+1):
            j-=1
        if(i<j):
            arr[i], arr[j] = arr[j], arr[i]
    arr[low], arr[j] = arr[j], arr[low]
    return j
        