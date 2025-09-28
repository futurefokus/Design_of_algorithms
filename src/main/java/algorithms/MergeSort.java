package algorithms;

import metrics.MetricsTracker;

public class MergeSort {
    private static final int CUTOFF = 10;
    private MetricsTracker metrics;

    public MergeSort() {
        this.metrics = new MetricsTracker();
    }

    public void mergeSort(int[] arr) {
        mergeSort(arr, new int[arr.length], 0, arr.length - 1);
    }

    private void mergeSort(int[] arr, int[] temp, int low, int high) {
        metrics.trackDepth();

        if (high - low <= CUTOFF) {
            insertionSort(arr, low, high);
        } else {
            int mid = (low + high) / 2;
            mergeSort(arr, temp, low, mid);
            mergeSort(arr, temp, mid + 1, high);
            merge(arr, temp, low, mid, high);
        }

        metrics.decrementDepth();
    }

    private void merge(int[] arr, int[] temp, int low, int mid, int high) {
        int i = low, j = mid + 1, k = low;

        while (i <= mid && j <= high) {
            metrics.incrementComparisons();
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= high) {
            temp[k++] = arr[j++];
        }

        System.arraycopy(temp, low, arr, low, high - low + 1);
    }

    private void insertionSort(int[] arr, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= low && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
                metrics.incrementComparisons();
            }
            arr[j + 1] = key;
        }
    }

    public void writeMetricsToCSV(String filename) {
        metrics.writeMetricsToCSV(filename);
    }
}