package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T> {
    private int maxSize;
    private List<T> items;

    public FixedList(int maxSize){
        this.maxSize=maxSize;
        items=new ArrayList<>();
    }

    public void add(T item){
        if(items.size()<maxSize){
            items.add(item);
        }
    }
    public List<T> getItems(){
        return items;
    }
}
