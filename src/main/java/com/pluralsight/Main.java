package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        FixedList<Integer> firstList= new FixedList<>(3);
        firstList.add(1);
        firstList.add(2);
        firstList.add(3);
        //firstList.add(4);
        System.out.println(firstList.getItems());

    }


}
