package org.example.sortable11;

public class MainSortable11 {

    public static void main(String[] args) {

        int arr[] = {9, 2, 7, 1, 5};

        QuickSort q = new QuickSort();
        MergeSort m = new MergeSort();

        q.sort(arr);
        m.sort(arr);
    }
}
