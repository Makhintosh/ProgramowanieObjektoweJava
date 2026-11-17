package Zad9;

public class Main {
    static void main(String[] args) {
        Parent object = new Child();

        System.out.println(object.value);
        System.out.println(object.getValue());

        // Ponieważ object ma typ Parent, odczyt object.value zwraca wartość "Parent" za to getValue została nadpisana w klasie Child.
    }
}
