package assignment2;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> persons = new ArrayList<>();
        persons.add(new Employee("Арсен", "Ибатулин", "Менеджер", 27045.78));
        persons.add(new Employee("Дәуренбек", "Ануар", "Разработчик", 50000.00));
        persons.add(new Student("Нұржан", "Бақыт", 2.6));
        persons.add(new Student("Қарақат", "Утембаева", 3.5));
        Collections.sort(persons);
        printData(persons);
    }
    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.println(p.toString() + " earns " + String.format("%.2f", p.getPaymentAmount()) + " tenge");
        }
    }
}