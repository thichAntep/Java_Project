package Proccess;

/** Phan tu cho JComboBox: luu ma (id) nhung hien thi ten (label). */
public class Item {
    private final String id;
    private final String label;

    public Item(String id, String label) {
        this.id = id;
        this.label = label;
    }

    public String getId() { return id; }

    @Override
    public String toString() { return label; }
}
