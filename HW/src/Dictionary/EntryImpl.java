package Dictionary;

import Dictionary.Interfaces.IEntry;

public class EntryImpl implements IEntry {
    private int key;
    private String value;

    public EntryImpl(int key, String value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return "(" + key + ": " + value + ")";
    }

    @Override
    public int getKey() {
        return key;
    }

    @Override
    public String getValue() {
        return value;
    }
}
