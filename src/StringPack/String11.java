package StringPack;

import java.util.Arrays;

public class String11 {
public static void main(String[] args) {
String[] words = {"India", "is", "my","Country"};

for (int i = 0; i < words.length; i++) {
String reversed = "";
for (int j = words[i].length() - 1; j >= 0; j--) {
reversed += words[i].charAt(j);
}
words[i] = reversed;
}

System.out.println(Arrays.toString(words));
}
}