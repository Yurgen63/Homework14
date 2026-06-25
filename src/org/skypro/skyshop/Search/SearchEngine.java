package org.skypro.skyshop.Search;

import java.util.*;

public class SearchEngine {
    private final List<Searchable> searchables;

    public SearchEngine(int capacity) {
        this.searchables = new ArrayList<>(capacity);
    }

    public void add(Searchable searchable) {
        searchables.add(searchable);
    }

    public Map<String, Searchable> search(String query) {
        Map<String, Searchable> results = new TreeMap<>();

        for (Searchable searchable : searchables) {
            String searchTerm = searchable.getSearchTerm();

            if (searchTerm.toLowerCase().contains(query.toLowerCase())) {
                results.put(searchable.getName(), searchable);
            }
        }
        return results;
    }

    public List<Searchable> searchAsList(String query) {
        List<Searchable> results = new ArrayList<>();

        for (Searchable searchable : searchables) {
            String searchTerm = searchable.getSearchTerm();

            if (searchTerm.toLowerCase().contains(query.toLowerCase())) {
                results.add(searchable);
            }
        }

        results.sort(Comparator.comparing(Searchable::getName));
        return results;
    }
    public Searchable findBestMatch(String searchQuery) throws BestResultNotFound {
        if (searchables.isEmpty()) {
            throw new BestResultNotFound(searchQuery);
        }

        Searchable bestMatch = null;
        int maxOccurrences = -1;

        for (Searchable searchable : searchables) {
            String searchTerm = searchable.getSearchTerm().toLowerCase();
            String query = searchQuery.toLowerCase();

            int occurrences = countOccurrences(searchTerm, query);

            if (occurrences > maxOccurrences) {
                maxOccurrences = occurrences;
                bestMatch = searchable;
            }
        }

        if (maxOccurrences == 0) {
            throw new BestResultNotFound(searchQuery);
        }
        return bestMatch;
    }

    private int countOccurrences(String text, String substring) {
        int count = 0;
        int index = 0;
        int substringIndex = text.indexOf(substring, index);

        while (substringIndex != -1) {
            count++;
            index = substringIndex + substring.length();
            substringIndex = text.indexOf(substring, index);
        }

        return count;
    }

    public int getCount() {
        return searchables.size();
    }

    public ArrayList<Searchable> getAllSearchables() {
        return new ArrayList<>(searchables);
    }
}
