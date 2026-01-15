
public class NumberBox<T extends Number> {
    private T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }

    public double sum(NumberBox<? extends Number> other) {
        return this.item.doubleValue() + other.getItem().doubleValue();
    }
}
