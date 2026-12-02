package Strings;

import org.w3c.dom.ls.LSOutput;

public class RemoveWhitespaces {
    static void main() {


    String s1 = "java is a programming language";
    String result = s1.replaceAll("\\s", "");
        System.out.println(result);
}}
