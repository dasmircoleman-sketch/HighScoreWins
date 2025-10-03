package com.pluralsight;

import java.util.regex.Pattern;

public class HighScoreWins {
    public static void main(String[] args) {

        String input = "Home:Visitor|21:9";

        String[] tokens = input.split(Pattern.quote("|"));
        String[] tokens2 = tokens[0].split(Pattern.quote(":"));
        String[] tokens3 = tokens[1].split(Pattern.quote(":"));





        tokens2 [0] = String.valueOf(Integer.parseInt (tokens[0]));
        tokens2 [1] = String.valueOf(Integer.parseInt (tokens[1]));
        tokens3 [0] = String.valueOf(Integer.parseInt(tokens[0]));
        tokens3 [1] = String.valueOf(Integer.parseInt(tokens[2]));
        tokens [0] = String.valueOf(Integer.parseInt(tokens[1]));
    }
}

