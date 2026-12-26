package Dictionary.ArrayRealisation;

import Dictionary.EntryImpl;
import Dictionary.Exeptions.KeyNotFoundException;
import Dictionary.Interfaces.IMap;
import Dictionary.Interfaces.IEntry;
import java.util.Arrays;

/**
 *
 * START_CAPACITY - начальный размер массива entriesArray
 * currentCapacity - текущая вместимость всего массива по факту, без разделения null и экземпляров EntryImpl
 * entriesArray - сам массив, содержащий экземпляры EntryImpl
 * size - размер массива, учитывая только первые n not null элементы (и индекс массива, по которому будет происходить добавление следующего элемента)
 */

public class MapArrayRealImpl implements IMap {
    private final int START_CAPACITY = 10;
    private int currentCapacity;

    private IEntry[] entriesArray ;
    private int size;

    public MapArrayRealImpl() {
        this.currentCapacity = this.START_CAPACITY;
        entriesArray = new IEntry[currentCapacity];
    }


    //добавление в map
    @Override
    public void put(int key, String value) {
        int indexByKey = findIndexByKey(key);
        if (indexByKey == -1) {
            add(new EntryImpl(key, value));
        } else {
            entriesArray[indexByKey] = new EntryImpl(key, value);
        }
    }

    //скрытый метод добавления
    private void add(EntryImpl pair) {
        if (size == currentCapacity) {
            grow();
        }
        entriesArray[size] = pair;
        size++;
    }

    //расширение массива
    private void grow() {
        int newCapacity = currentCapacity + (currentCapacity >> 1);
        entriesArray = Arrays.copyOf(entriesArray, newCapacity);
        currentCapacity = newCapacity;
    }

    /**
     * @param key - ключ
     * @return -1 - ключ не найден, i - индекс ключа
     */
    private int findIndexByKey(int key) {
        for (int i = 0; i < size; i++) {
            if (entriesArray[i].getKey() == key) {
                return i;
            }
        }
        return -1;
    }

    //возврат значения по ключу
    @Override
    public String get(int key) throws KeyNotFoundException {
        int indexByKey = findIndexByKey(key);
        if (indexByKey != -1) {
            return entriesArray[indexByKey].getValue();
        }
        throw new KeyNotFoundException("Значение по ключу " + key + " не найдено");
    }

    //удаление по ключу
    @Override
    public String delete(int key) throws KeyNotFoundException {
        if (size == 0) {
            throw new KeyNotFoundException("Структура пустая");
        }
        int indexByKey = findIndexByKey(key);
        if (indexByKey != -1) {
            String value = entriesArray[indexByKey].getValue();
            shift(indexByKey);
            size--;
            return value;
        }
        throw new KeyNotFoundException("Не удалось удалить запись по ключу");
    }

    //сдвиг в массиве, чтобы не было пустых мест для IEntry
    private void shift(int index) {
        for (int i = index + 1; i < size; i++) {
            entriesArray[i-1] = entriesArray[i];
        }
        entriesArray[size - 1] = null;
    }



    @Override
    public int size() {
        return size;
    }

    @Override
    public int[] keys() {
        int[] keys = new int[size];
        for (int i = 0; i < size; i++) {
            keys[i] = entriesArray[i].getKey();
        }
        return keys;
    }

    @Override
    public String[] values() {
        String[] values = new String[size];
        for (int i = 0; i < size; i++) {
            values[i] = entriesArray[i].getValue();
        }
        return values;
    }

    @Override
    public String toString() {
        String res = "[";
        for (int i = 0; i < size - 1; i++) {
            res += entriesArray[i] + ", ";
        }
        res += entriesArray[size - 1] + "]";
        return res;
    }
}
