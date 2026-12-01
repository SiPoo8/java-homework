package ge.tbc.testautomation.runners;

import ge.tbc.testautomation.annotationsAndStreams.Analyzable;
import ge.tbc.testautomation.annotationsAndStreams.VariableNameAnnotation;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        Field[] fields = Analyzable.class.getDeclaredFields();

        List<Field> matching = Arrays.stream(fields)
                .filter(field -> field.getName().equalsIgnoreCase(field.getAnnotation(VariableNameAnnotation.class).name()))
                .collect(Collectors.toList());

        List<Field> notMatching = Arrays.stream(fields)
                .filter(field -> !field.getName().equalsIgnoreCase(field.getAnnotation(VariableNameAnnotation.class).name()))
                .collect(Collectors.toList());

        for (int i = 0; i < matching.size(); i++) {
            System.out.println("match: " + matching.get(i).getName());
        }

        for (int i = 0; i < notMatching.size(); i++) {
            System.out.println("not match: " + notMatching.get(i).getName());
        }

        int num = 5;
        String str = "abc";
    }
}