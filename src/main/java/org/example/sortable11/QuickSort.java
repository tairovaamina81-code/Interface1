package org.example.sortable11;

class QuickSort implements Sortable11 {

    public void sort(int[] array) {

        java.util.Arrays.sort(array);

        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }

        System.out.println();
    }
}
