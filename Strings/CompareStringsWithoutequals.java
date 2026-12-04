package Strings;
//Approach:
// 1. First, compare the lengths of both strings.
// 2. If lengths are different, strings are not equal.
//3. If lengths are the same, compare each character using a loop.
//4. If any character is different, strings are not equal.
//5. If all characters match, strings are equal.

public class CompareStringsWithoutequals {
    static void main() {

        String s1 = "Java";
        String s2 = "Java";

        boolean flag = true;

        if (s1.length() != s2.length()) {
            flag = false;
        } else {

            for (int i = 0; i < s1.length(); i++) {

                if (s1.charAt(i) != s2.charAt(i)) {
                    flag = false;
                    break;
                }
            }
        }
        if (flag) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
    }
    }

