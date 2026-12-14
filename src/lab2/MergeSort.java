package lab2;

import java.util.List;
import java.util.ArrayList;

public class MergeSort implements Sorting<Integer> {
    private void slice(List<Integer> nums, int start, int end) {
        if (start >= end) return;

        int middle = start + (end - start) / 2;
        slice(nums, start, middle);
        slice(nums, middle + 1, end);
        merge(nums, start, middle, end);
    }

    private void merge(List<Integer> nums, int start, int middle, int end) {
        List<Integer> temp = new ArrayList<>(end - start + 1);
        int left = start;
        int right = middle + 1;

        while (left <= middle && right <= end) {
            if (nums.get(left) <= nums.get(right)) {
                temp.add(nums.get(left));
                left++;
            } else {
                temp.add(nums.get(right));
                right++;
            }
        }
        while (left <= middle) {
            temp.add(nums.get(left));
            left++;
        }
        while (right <= end) {
            temp.add(nums.get(right));
            right++;
        }
        for (int k = 0; k < temp.size(); k++) {
            nums.set(start + k, temp.get(k));
        }
    }

    @Override
    public void sort(List<Integer> nums) {
        if (nums == null || nums.size() <= 1) return;
        slice(nums, 0, nums.size() - 1);
    }
}