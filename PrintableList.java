import java.util.Arrays;
import java.util.List;

public class PrintableList<T> {
    // List attribute to store items
    private List<T> list;

    public PrintableList(T[] items) {
        this.list = Arrays.asList(items);
    }

    public List<T> getList() {
        return list;
    }


    public void print() {
        for (T item : list) {
            System.out.println(item);
        }
    }
}
