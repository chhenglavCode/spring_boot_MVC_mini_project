package kh.edu.bbu.firstspringboot.models.respone;

import java.util.ArrayList;
import java.util.List;

public class ItemKeyValue {
    private int id;
    private String key;
    private String value;

    public ItemKeyValue(int id, String key, String value) {
        this.id = id;
        this.key = key;
        this.value = value;
    }

    public ItemKeyValue() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public List<ItemKeyValue> getAllGenders(){
        List<ItemKeyValue> itemKeyValues = new ArrayList<>();
        itemKeyValues.add(new ItemKeyValue(1,"Male","Male"));
        itemKeyValues.add(new ItemKeyValue(2,"Female","Female"));
        return itemKeyValues;
    }
}
