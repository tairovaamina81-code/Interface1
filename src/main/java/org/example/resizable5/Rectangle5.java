package org.example.resizable5;

class Rectangle5 implements Resizable {

    int width;
    int height;

    public void resizeWidth(int width) {
        this.width = width;
        System.out.println("New width: " + width);
    }

    public void resizeHeight(int height) {
        this.height = height;
        System.out.println("New height: " + height);
    }
}
