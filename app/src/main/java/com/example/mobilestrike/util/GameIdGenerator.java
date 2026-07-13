package com.example.mobilestrike.util;

import java.util.Random;

public class GameIdGenerator {

    public static String generate(){

        Random random = new Random();

        int id = 100 + random.nextInt(900);

        return "P" + id;

    }

}