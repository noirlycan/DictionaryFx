package sample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DictionaryCommandline extends DictionaryManagement {
    protected static final int MAX_DICTIONARIES = 10;
    protected static final int MAX_RESULTS = 100;
    
    public DictionaryCommandline() {
        super();
    }

    public void showAllWords() {
        System.out.println("No\t|English\t\t|Vietnamese");
        int i = 1;
        for (Word word : dictionary.getAllWords()) {
            System.out.printf("%d\t|%s\t\t\t\t|%s%n", 
                i++, word.word_target, word.word_explain);
        }
    }

    public void dictionaryBasic() {
        insertFromCommandline();
        showAllWords();
    }

    public void insertFromFileWord(Word newWord) {
        dictionary.addWord(newWord);
    }

    public void dictionaryAdvanced() {
        try {
            insertFromFile();
            showAllWords();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean checkPrefix(String input, String word) {
        int minLen = Math.min(input.length(), word.length());
        for (int i = 0; i < minLen; i++) {
            if (Character.toLowerCase(input.charAt(i)) != Character.toLowerCase(word.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public ArrayList<String> dictionarySearcher(String query, boolean isEnglishToVietnamese, boolean isDictionary) {
        dictionary.clearComplexList();
        
        if (isEnglishToVietnamese && query.isEmpty()) {
            return new ArrayList<>(dictionary.getAllWordTargets());
        }

        String lowerQuery = query.toLowerCase();
        int matchCount = 0;

        for (Word word : dictionary.getAllWords()) {
            String target = isEnglishToVietnamese ? word.word_target : word.word_explain;
            
            if (target.toLowerCase().contains(lowerQuery) && 
                (!isEnglishToVietnamese || checkPrefix(query, word.word_target))) {
                
                dictionary.addToComplexList(new complexWord(
                    word.word_target, 
                    word.word_explain, 
                    word.word_target.length()
                ));
                matchCount++;
                
                if (matchCount >= MAX_RESULTS) break;
            }
        }

        // Sort by length (shorter words first)
        Collections.sort(dictionary.complexWordlist, Comparator.comparingInt(w -> w.p));

        // Return top results
        ArrayList<String> result = new ArrayList<>();
        int count = 0;
        for (complexWord cw : dictionary.complexWordlist) {
            if (count >= MAX_DICTIONARIES) break;
            result.add(cw.word_target);
            count++;
        }
        
        return result;
    }

    public void deleteS(String target) {
        dictionary.removeWord(target);
        dictionary.clearComplexList();
    }
}
