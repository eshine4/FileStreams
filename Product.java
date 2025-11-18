import java.io.Serializable;

public class Product implements Serializable {
    private String name;
    private String description;
    private String id;
    private double cost;

    public static final int NAME_LEN = 35;
    public static final int DESC_LEN = 75;
    public static final int ID_LEN = 6;
    public static final int RECORD_SIZE = (NAME_LEN + DESC_LEN + ID_LEN) * 2 + 8;

    public Product(String name, String description, String id, double cost) {
        this.name = name.trim();
        this.description = description.trim();
        this.id = id.trim();
        this.cost = cost;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getId() { return id; }
    public double getCost() { return cost; }

    private String pad(String s, int len) {
        if (s.length() > len) return s.substring(0, len);
        StringBuilder b = new StringBuilder(s);
        while (b.length() < len) b.append(' ');
        return b.toString();
    }

    public String fixedName() { return pad(name, NAME_LEN); }
    public String fixedDescription() { return pad(description, DESC_LEN); }
    public String fixedId() { return pad(id, ID_LEN); }

    public String toString() {
        return name + " (" + id + "), $" + String.format("%.2f", cost);
    }
}
