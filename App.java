import java.util.List;

public class App {

    public static void main(String[] args) {
        System.out.println("=== Exercise 1: Testing PrintableList ===");

        System.out.println("\nPrintableList of Strings:");
        String[] stringArray = {"Apple", "Banana", "Cherry", "Date"};
        PrintableList<String> stringList = new PrintableList<>(stringArray);
        stringList.print();

        System.out.println("\nPrintableList of Integers:");
        Integer[] intArray = {10, 20, 30, 40, 50};
        PrintableList<Integer> integerList = new PrintableList<>(intArray);
        integerList.print();

        System.out.println("\n=== Exercise 2: Testing NumberBox ===");

        System.out.println("\nNumberBox with Integer:");
        NumberBox<Integer> intBox = new NumberBox<>();
        intBox.setItem(25);
        System.out.println("Integer value: " + intBox.getItem());

        System.out.println("\nNumberBox with Double:");
        NumberBox<Double> doubleBox = new NumberBox<>();
        doubleBox.setItem(15.5);
        System.out.println("Double value: " + doubleBox.getItem());

        System.out.println("\nSum of intBox and doubleBox:");
        double sum = intBox.sum(doubleBox);
        System.out.println("Sum: " + sum);

        System.out.println("\n=== Exercise 3: Testing Wildcards ===");

        System.out.println("\nUsing printList with String list:");
        printList(stringList.getList());

        System.out.println("\nUsing printList with Integer list:");
        printList(integerList.getList());

        System.out.println("\nUsing sumNumbers with Integer list:");
        double total = sumNumbers(integerList.getList());
        System.out.println("Total sum: " + total);
    }

    public static void printList(List<?> list) {
        for (Object item : list) {
            System.out.println(item);
        }
    }


    public static double sumNumbers(List<? extends Number> list) {
        double sum = 0.0;
        for (Number num : list) {
            sum += num.doubleValue();
        }
        return sum;
    }
}
