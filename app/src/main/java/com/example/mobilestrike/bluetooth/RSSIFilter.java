package com.example.mobilestrike.bluetooth;

import java.util.LinkedList;
import java.util.Queue;

public class RSSIFilter {

    private static final int WINDOW_SIZE = 10;

    private final Queue<Integer> values = new LinkedList<>();

    private int sum = 0;

    public int filter(int newRSSI){

        values.add(newRSSI);

        sum += newRSSI;

        if(values.size() > WINDOW_SIZE){

            sum -= values.remove();

        }

        return sum / values.size();

    }

}