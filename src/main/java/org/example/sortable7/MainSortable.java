package org.example.sortable7;

public class MainSortable {
    public static void main(String[] args) {
        int[] arr1 = {5, 3, 8, 1, 2};
        int[] arr2 = {5, 3, 8, 1, 2};

        BubbleSort b = new BubbleSort();
        SelectionSort s = new SelectionSort();

        b.sort(arr1);
        s.sort(arr2);

    }
}
