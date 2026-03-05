package org.example.searchable9;

class Document implements Searchable {

    public void search(String keyword) {
        System.out.println("Searching '" + keyword + "' in Document");
    }
}
