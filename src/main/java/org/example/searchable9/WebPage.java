package org.example.searchable9;

class WebPage implements Searchable {

    public void search(String keyword) {
        System.out.println("Searching '" + keyword + "' on WebPage");
    }
}
