package sample;

public class Word {
    protected String word_target;
    protected String word_explain;

    public Word(String word_target, String word_explain) {
        this.word_target = word_target;
        this.word_explain = word_explain;
    }

    public Word(Word newWord) {
        this.word_target = newWord.word_target;
        this.word_explain = newWord.word_explain;
    }

    public Word() {
        this("", "");
    }

    public String getWord_target() {
        return word_target;
    }

    public void setWord_target(String word_target) {
        this.word_target = word_target;
    }

    public String getWord_explain() {
        return word_explain;
    }

    public void setWord_explain(String word_explain) {
        this.word_explain = word_explain;
    }

    public void setWord(Word word) {
        this.word_target = word.word_target;
        this.word_explain = word.word_explain;
    }

    @Override
    public String toString() {
        return word_target + " \t|\t" + word_explain;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Word)) return false;
        Word other = (Word) obj;
        return word_target != null && word_target.equals(other.word_target);
    }

    @Override
    public int hashCode() {
        return word_target != null ? word_target.hashCode() : 0;
    }
}
