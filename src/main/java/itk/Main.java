package itk;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FilterArray<String> filterArray = new FilterArray<>();
        String[] strings = new String[] {"Abc", "Aaaa", "Abc"};
        String[] newStrings = filterArray.filterArray(strings, new StringsFilter());

        System.out.println(Arrays.toString(newStrings));
    }
}