package sample;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DictionaryManagement {
    Dictionary dictionary;

    public DictionaryManagement() {
        dictionary = new Dictionary();
    }

    public void insertFromCommandline() {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.nextLine(); // Consume newline
        for (int i = 0; i < n; i++) {
            Word newWord = new Word();
            enWord(newWord);
            dictionary.addWord(newWord);
        }
    }

    public void insertFromFile() throws FileNotFoundException {
        File file = new File("Word.txt");
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String content = sc.nextLine();
                String[] words = content.split("\t", 2);
                if (words.length >= 2) {
                    dictionary.addWord(new Word(words[0].trim(), words[1].trim()));
                }
            }
        }
    }

    public String dictionaryLookup(String en) {
        Word word = dictionary.getWord(en);
        return word != null ? word.word_explain : "";
    }

    public void updateWord(String oldTarget, String newTarget, String newExplain) {
        Word existingWord = dictionary.getWord(oldTarget);
        if (existingWord != null) {
            dictionary.removeWord(oldTarget);
            dictionary.addWord(new Word(newTarget, newExplain));
        }
    }

    public boolean deleteWord(String target) {
        return dictionary.removeWord(target) != null;
    }

    public boolean searchWordsByPrefix(String prefix) {
        String lowerPrefix = prefix.toLowerCase();
        for (Word word : dictionary.getAllWords()) {
            if (word.word_target.toLowerCase().startsWith(lowerPrefix)) {
                return true;
            }
        }
        return false;
    }

    private void enWord(Word newWord) {
        Scanner in = new Scanner(System.in);
        newWord.word_target = in.nextLine();
        newWord.word_explain = in.nextLine();
    }

    public void insertFromFx(Word newWord) {
        dictionary.addWord(newWord);
    }

    public boolean checkWord(String target) {
        return !dictionary.containsWord(target);
    }

    public void delete(String target) {
        dictionary.removeWord(target);
        dictionary.clearComplexList();
    }
}

