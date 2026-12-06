package org.skypro.skyshop.search;

import org.skypro.skyshop.searchable.Searchable;

import java.util.Comparator;

public class SearchResultComparator implements Comparator <Searchable> {
    @Override
    public int compare(Searchable a, Searchable b) {
        int result = Integer.compare(b.searchName().length(), a.searchName().length());
        if (result != 0) {
            return result;
        }
        return a.searchName().compareTo(b.searchName());
    }


}



