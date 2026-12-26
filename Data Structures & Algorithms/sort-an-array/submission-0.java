class Solution {

    public int[] sortArray(int[] nums) {
        return divideArr(nums, 0, nums.length - 1);
    }

    public int[] divideArr(int[] arr, int left, int right) {

        if (left >= right) return arr;

        int mid = left + (right - left) / 2;

        divideArr(arr, left, mid);
        divideArr(arr, mid + 1, right);

        return mergeArray(arr, left, right, mid);
    }

    private int[] mergeArray(int[] arr, int left, int right, int mid) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (int x = 0; x < temp.length; x++) {
            arr[left + x] = temp[x];
        }

        return arr;
    }
}