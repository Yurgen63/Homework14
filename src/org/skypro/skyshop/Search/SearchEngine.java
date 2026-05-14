package org.skypro.skyshop.Search;

public class SearchEngine {
    private final Searchable[] searchables;
    private int count;

    public SearchEngine(int capacity) {
        this.searchables = new Searchable[capacity];
        this.count = 0;
    }

    public void add(Searchable searchable) {
        if (count < searchables.length) {
            searchables[count] = searchable;
            count++;
        } else {
            System.out.println("Невозможно добавить объект: превышен лимит");
        }
    }

    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int resultCount = 0;

        for (int i = 0; i < count && resultCount < 5; i++) {
            Searchable searchable = searchables[i];
            String searchTerm = searchable.getSearchTerm();

            if (searchTerm.toLowerCase().contains(query.toLowerCase())) {
                results[resultCount] = searchable;
                resultCount++;
            }
        }

        return results;
    }

    public Searchable findBestMatch(String searchQuery) throws BestResultNotFound {
        if (count == 0) {
            throw new BestResultNotFound(searchQuery);
        }

        Searchable bestMatch = null;
        int maxOccurrences = -1;

        for (int i = 0; i < count; i++) {
            Searchable searchable = searchables[i];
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
        return count;
    }

    public int getCapacity() {
        return searchables.length;
    }
}
