package ge.tbc.testautomation.runners;

import ge.tbc.testautomation.abstractClassesInterfaces.Circle;
import ge.tbc.testautomation.abstractClassesInterfaces.Rectangle;
import ge.tbc.testautomation.generics.AnyPair;
import ge.tbc.testautomation.generics.FigurePair;

import java.lang.reflect.Field;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer x = 10;
        String s = "test";

        AnyPair<Field[], Field[]> pair = getDeclaredFields(x, s);
        System.out.println(Arrays.asList(pair.getElementOne()));
        System.out.println(Arrays.asList(pair.getElementTwo()));

        Circle c = new Circle(3.0);
        Rectangle r = new Rectangle(4.0, 5.0);

        FigurePair<Circle, Rectangle> figPair = new FigurePair<>(c, r);
        System.out.println(figPair);
    }

    private static <K, D> AnyPair<Field[], Field[]> getDeclaredFields(K objOne, D objTwo) {
        Field[] f1 = objOne.getClass().getDeclaredFields();
        Field[] f2 = objTwo.getClass().getDeclaredFields();
        return new AnyPair<>(f1, f2);
    }
}