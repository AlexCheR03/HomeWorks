package Dictionary.Interfaces;

import Dictionary.Exeptions.KeyNotFoundException;

public interface IMap {
    void put(int key, String value);
    String get(int key) throws KeyNotFoundException;
    String delete(int key) throws KeyNotFoundException;
    int size();

    int[] keys();
    String[] values();

}
