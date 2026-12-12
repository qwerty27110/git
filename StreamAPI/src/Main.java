import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public List<Integer> filterEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(number -> number % 2 == 0)
                .sorted()
                .toList();
    }

    public List<String> getExpensiveElectronics(List<Product> products) {
        return products.stream()
                .filter(product -> "Elektronika".equals(product.getCategory()))
                .filter(product -> product.getPrice() > 1000)
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .map(Product::getName)
                .toList();
    }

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

    public Map<String, List<ProductStats>> getTopProductsByCategory(List<Order> orders) {
        Map<String, Map<String, Long>> counts = orders.stream()
                .filter(order -> "ZREALIZOWANE".equals(order.getStatus()))
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(OrderItem::getCategory, LinkedHashMap::new,
                        Collectors.groupingBy(OrderItem::getProductName,
                                LinkedHashMap::new, Collectors.counting())));

        Map<String, List<ProductStats>> result = new LinkedHashMap<>();
        counts.forEach((category, products) -> {
            // Przy remisie wybieramy trzy pierwsze produkty, a następnie sortujemy remisy po nazwie.
            List<ProductStats> top = products.entrySet().stream()
                    .map(e -> new ProductStats(e.getKey(), e.getValue()))
                    .sorted(Comparator.comparingLong(ProductStats::getOrderCount).reversed())
                    .limit(3)
                    .sorted(Comparator.comparingLong(ProductStats::getOrderCount).reversed()
                            .thenComparing(ProductStats::getProductName))
                    .toList();
            result.put(category, top);
        });
        return result;
    }

    public static void main(String[] args) {
        Main tasks = new Main();
        List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);
        System.out.println("Zadanie 1");
        System.out.println(tasks.filterEvenNumbers(numbers));

        List<Product> products = Arrays.asList(
                new Product("Laptop Dell", "Elektronika", 3500.00),
                new Product("Mysz Logitech", "Elektronika", 150.00),
                new Product("Monitor Samsung", "Elektronika", 1200.00),
                new Product("Klawiatura Razer", "Elektronika", 450.00),
                new Product("Smartfon iPhone", "Elektronika", 4500.00),
                new Product("Krzesło biurowe", "Meble", 800.00),
                new Product("Słuchawki Sony", "Elektronika", 350.00),
                new Product("Tablet Samsung", "Elektronika", 2200.00),
                new Product("Biurko", "Meble", 1500.00),
                new Product("Drukarka HP", "Elektronika", 900.00)
        );
        System.out.println("\nZadanie 2");
        System.out.println(tasks.getExpensiveElectronics(products));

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
        tasks.getHighPayingDepartments(employees).forEach((department, average) ->
                System.out.printf(Locale.ROOT, "%s = %.2f%n", department, average));

        List<Order> orders = Arrays.asList(
                new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800))),
                new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500))),
                new Order("ORD003", "W TRAKCIE", Arrays.asList(
                        new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500))),
                new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Lampa LED", "Oświetlenie", 3, 120))),
                new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800),
                        new OrderItem("Lampa LED", "Oświetlenie", 2, 120))),
                new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500))),
                new Order("ORD007", "ANULOWANE", Arrays.asList(
                        new OrderItem("Tablet Samsung", "Elektronika", 1, 2200))),
                new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
                        new OrderItem("Dywan", "Dekoracje", 1, 350))),
                new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800))),
                new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)))
        );

        System.out.println("\nZadanie 4");
        tasks.getTopProductsByCategory(orders).forEach((category, stats) ->
                System.out.println(category + " = " + stats));
    }
}

class Product {
    private String name;
    private String category;
    private double price;

    public Product(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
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

class OrderItem {
    private String productName;
    private String category;
    private int quantity;
    private double price;

    public OrderItem(String productName, String category, int quantity, double price) {
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
    }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

class Order {
    private String orderId;
    private String status;
    private List<OrderItem> items;

    public Order(String orderId, String status, List<OrderItem> items) {
        this.orderId = orderId;
        this.status = status;
        this.items = items;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}

class ProductStats {
    private String productName;
    private long orderCount;

    public ProductStats(String productName, long orderCount) {
        this.productName = productName;
        this.orderCount = orderCount;
    }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public long getOrderCount() { return orderCount; }
    public void setOrderCount(long orderCount) { this.orderCount = orderCount; }

    @Override
    public String toString() {
        return productName + " (" + orderCount + ")";
    }
}
