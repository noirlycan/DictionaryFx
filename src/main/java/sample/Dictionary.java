package sample;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Dictionary {
    public Map<String, Word> wordMap;
    public List<complexWord> complexWordlist;
    private static final int INITIAL_CAPACITY = 1000;

    public Dictionary() {
        wordMap = new ConcurrentHashMap<>(INITIAL_CAPACITY);
        complexWordlist = new ArrayList<>(0);
    }

    public String showComplex() {
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (complexWord cpxWord : complexWordlist) {
            if (count >= 10) break;
            sb.append(cpxWord.word_target)
              .append("\t|\t")
              .append(cpxWord.word_explain)
              .append("\n");
            count++;
        }
        return sb.toString();
    }

    public void showList() {
        int i = 1;
        for (Word w : wordMap.values()) {
            System.out.println(i++ + "\t" + w.word_target + "\t|\t" + w.word_explain);
        }
    }

    public void addWord(Word word) {
        wordMap.put(word.word_target, word);
    }

    public Word getWord(String target) {
        return wordMap.get(target);
    }

    public boolean containsWord(String target) {
        return wordMap.containsKey(target);
    }

    public Word removeWord(String target) {
        return wordMap.remove(target);
    }

    public Collection<Word> getAllWords() {
        return wordMap.values();
    }

    public void clearComplexList() {
        complexWordlist.clear();
    }

    public void addToComplexList(complexWord word) {
        complexWordlist.add(word);
    }

    public List<String> getAllWordTargets() {
        List<String> targets = new ArrayList<>(wordMap.size());
        for (Word word : wordMap.values()) {
            targets.add(word.word_target);
        }
        return targets;
    }
}

