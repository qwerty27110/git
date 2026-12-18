import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class Zadanie3 {
    public Map<String, Double> getHighPayingDepartments(List<Employee> employees) {
        Map<String, Double> averages = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, LinkedHashMap::new,
                        Collectors.averagingDouble(Employee::getSalary)));

        Map<String, Double> result = new LinkedHashMap<>();
        averages.entrySet().stream()
                .filter(entry -> entry.getValue() > 5000)
                .forEachOrdered(entry -> result.put(entry.getKey(),
                        Math.round(entry.getValue() * 100.0) / 100.0));
        return result;
    }

    public static void run() {
        List<Employee> employees = Arrays.asList(
                new Employee("Anna Kowalska", "IT", 8000.00),
                new Employee("Jan Nowak", "IT", 7500.00),
                new Employee("Maria Wiśniewska", "HR", 4500.00),
                new Employee("Piotr Zieliński", "IT", 9000.00),
                new Employee("Katarzyna Lewandowska", "HR", 4800.00),
                new Employee("Tomasz Kamiński", "Sprzedaż", 5500.00),
                new Employee("Agnieszka Wójcik", "Sprzedaż", 6000.00),
                new Employee("Michał Kowalczyk", "IT", 8500.00),
                new Employee("Ewa Szymańska", "HR", 5000.00),
                new Employee("Paweł Dąbrowski", "Sprzedaż", 5800.00),
                new Employee("Magdalena Król", "Marketing", 6500.00),
                new Employee("Krzysztof Piotrowski", "Marketing", 7000.00),
                new Employee("Joanna Grabowska", "HR", 4200.00),
                new Employee("Adam Pawlak", "Sprzedaż", 6200.00)
        );

        System.out.println("\nZadanie 3");
        new Zadanie3().getHighPayingDepartments(employees).forEach((department, average) ->
                System.out.printf(Locale.ROOT, "%s = %.2f%n", department, average));
    }
}

class Employee {
    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
