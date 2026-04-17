import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Main2 {
    public static void main(String[] args) {

        // create list
        List<Employee> employees = new ArrayList<>();

        // add employees
        employees.add(new Employee("John", "Smith", 5000));
        employees.add(new Employee("Alice", "Brown", 4200));
        employees.add(new Employee("David", "Lee", 6000));

        // function: format card
        Function<Employee, String> formatCard = e -> "Name: " + e.getLastName() + ", " + e.getFirstName() + " - Salary: $" + e.getSalary();

        // function: salary picker (method reference)
        Function<Employee, Double> salaryPicker = Employee::getSalary;

        // iterate and print
        for (Employee e : employees) {
            System.out.println(formatCard.apply(e));
            System.out.println("Salary only: $" + salaryPicker.apply(e));
            System.out.println();
        }
    }
}
