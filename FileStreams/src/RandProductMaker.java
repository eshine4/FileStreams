import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame {
    private JTextField nameField = new JTextField(20);
    private JTextField descField = new JTextField(20);
    private JTextField idField = new JTextField(10);
    private JTextField costField = new JTextField(10);
    private JTextField countField = new JTextField(5);
    private RandomAccessFile raf;

    public RandProductMaker() {
        setTitle("Random Product Maker");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        countField.setEditable(false);

        add(new JLabel("Name"));
        add(nameField);
        add(new JLabel("Description"));
        add(descField);
        add(new JLabel("ID"));
        add(idField);
        add(new JLabel("Cost"));
        add(costField);
        add(new JLabel("Record Count"));
        add(countField);

        JButton addBtn = new JButton("Add");
        JButton quitBtn = new JButton("Quit");
        add(addBtn);
        add(quitBtn);

        try {
            raf = new RandomAccessFile("products.dat", "rw");
        } catch (Exception e) {}

        updateCount();

        addBtn.addActionListener(e -> addRecord());
        quitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void updateCount() {
        try {
            long size = raf.length();
            countField.setText(String.valueOf(size / Product.RECORD_SIZE));
        } catch (Exception e) {}
    }

    private void addRecord() {
        try {
            String n = nameField.getText().trim();
            String d = descField.getText().trim();
            String i = idField.getText().trim();
            double c = Double.parseDouble(costField.getText());

            if (n.isEmpty() || d.isEmpty() || i.isEmpty()) return;

            Product p = new Product(n, d, i, c);

            raf.seek(raf.length());
            raf.writeChars(p.fixedName());
            raf.writeChars(p.fixedDescription());
            raf.writeChars(p.fixedId());
            raf.writeDouble(p.getCost());

            nameField.setText("");
            descField.setText("");
            idField.setText("");
            costField.setText("");

            updateCount();
        } catch (Exception ex) {}
    }

    public static void main(String[] args) {
        new RandProductMaker();
    }
}
