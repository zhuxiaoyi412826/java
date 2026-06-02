package jichu.yunsuanfu;

import java.util.Arrays;

/**
 * Java排序算法示例
 * 包含：冒泡排序、选择排序、插入排序、快速排序
 */
public class hello {

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("原始数组: " + Arrays.toString(arr));
        System.out.println();

        // 测试各种排序算法
        System.out.println("=== 冒泡排序 ===");
        int[] bubbleArr = arr.clone();
        bubbleSort(bubbleArr);
        System.out.println("排序结果: " + Arrays.toString(bubbleArr));

        System.out.println("\n=== 选择排序 ===");
        int[] selectArr = arr.clone();
        selectionSort(selectArr);
        System.out.println("排序结果: " + Arrays.toString(selectArr));

        System.out.println("\n=== 插入排序 ===");
        int[] insertArr = arr.clone();
        insertionSort(insertArr);
        System.out.println("排序结果: " + Arrays.toString(insertArr));

        System.out.println("\n=== 快速排序 ===");
        int[] quickArr = arr.clone();
        quickSort(quickArr, 0, quickArr.length - 1);
        System.out.println("排序结果: " + Arrays.toString(quickArr));
    }

    /**
     * 冒泡排序
     * 时间复杂度: O(n²)
     * 原理: 相邻元素两两比较，较大者后移
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    /**
     * 选择排序
     * 时间复杂度: O(n²)
     * 原理: 每轮选择最小元素放到已排序序列末尾
     */
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    /**
     * 插入排序
     * 时间复杂度: O(n²)
     * 原理: 将元素插入到已排序序列的正确位置
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    /**
     * 快速排序
     * 时间复杂度: O(n log n) 平均
     * 原理: 分治法，选取基准元素分区
     */
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}