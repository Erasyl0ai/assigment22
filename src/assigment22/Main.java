package assigment22;

import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf("%s earns %.2f tenge%n", p.toString(), p.getPaymentAmount());
        }
    }

    public static void main(String[] args) {

        ArrayList<Person> list = new ArrayList<>();

        list.add(new Employee("Erasyl", "asyl", "Zhasyl", 27045.78));
        list.add(new Employee("Masyl", "Merasyl", "Serasyl", 50000.00));

        list.add(new Student("Bekasyl", "Nurasyl", 2.40));   // 0
        list.add(new Student("Birbale", "Shirbale", 3.50)); // 36660

        Collections.sort(list);

        printData(list);
    }
}
