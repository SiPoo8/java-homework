package ge.tbc.testautomation.annotationsAndStreams;

public class Analyzable {

    @VariableNameAnnotation(name = "Name")
    public String name;

    @VariableNameAnnotation(name = "Surname")
    public String surName;

    @VariableNameAnnotation(name = "Age")
    public int age;

    @VariableNameAnnotation(name = "Email")
    public String email;

    @VariableNameAnnotation(name = "Salary")
    public double salary;

    @VariableNameAnnotation(name = "Active")
    public boolean active;

    @VariableNameAnnotation(name = "Gender")
    public String gender;

    @VariableNameAnnotation(name = "Hobby")
    public String hobby;

    @VariableNameAnnotation(name = "City")
    public String city;

    @VariableNameAnnotation(name = "Height")
    public double height;

    @VariableNameAnnotation(name = "Weight")
    public double weight;

    @VariableNameAnnotation
    public String defaultField;

    @VariableNameAnnotation(name = "Luckynumber")
    public int luckyNumber;
}