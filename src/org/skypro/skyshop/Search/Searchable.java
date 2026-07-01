package org.skypro.skyshop.Search;

public interface Searchable {
    String getSearchTerm();
    String getContentType();
    String getName();
    default String getStringRepresentation(){
        return  this.getSearchTerm() + " - " + this.getContentType();
    }
}
