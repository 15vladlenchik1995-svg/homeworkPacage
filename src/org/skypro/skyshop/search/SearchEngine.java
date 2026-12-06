package org.skypro.skyshop.search;

import org.skypro.skyshop.searchable.Searchable;
import java.util.Set;
import java.util.HashSet;

import java.util.*;

public class SearchEngine {
    private final Set <Searchable> searchables = new HashSet<>();



    public void add(Searchable searchable) {
        searchables.add(searchable);

    }

    public Set<Searchable> search(String query) {
        Set<Searchable> result = new TreeSet<>(new SearchResultComparator());
        for(Searchable p : searchables ){
            if(p.searchText().toLowerCase().contains(query.toLowerCase())){
                result.add(p);
            }
        }
        return  result;

    }
    public int countOccurrences(String text, String sub) {
        int count = 0;
        int index = 0;
        int found = text.indexOf(sub, index);

        while (found != -1) {
            count++;
            index = found + sub.length();
            found = text.indexOf(sub, index);
        }
        return count;
    }

    public Searchable findBestResult(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()){
            throw new BestResultNotFound(search);
        }
        Searchable best = null;
        int bestCount = 0;
        for (Searchable s : searchables) {
            if( s == null){
                throw new IllegalArgumentException("Название продукта не может быть пустым ");
            }
            int count = countOccurrences(s.searchText().toLowerCase(), search.toLowerCase());
            if (count > bestCount) {
                bestCount = count;
                best = s;
            }
        }
        if (best==null){
            throw new BestResultNotFound(search);
        }
        return  best;
    }



}



