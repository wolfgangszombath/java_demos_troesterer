import java.util.Scanner;

public abstract class Person {
private String name;
private String givenname;
private int age;
private static int counter_of_persons = 0;
Scanner input = new Scanner(System.in);

    public Person(String name, String givenname, int age) {
        this.name = name;
        this.givenname = givenname;
        this.age = age;
        Person.counter_of_persons++;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGivenname() {
        return givenname;
    }

    public void setGivenname(String givenname) {
        this.givenname = givenname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static int getCounter_of_persons() {
        return counter_of_persons;
    }



    @Override
    public String toString() {
        return name + ',' + givenname + ',' + age;
    }
}
