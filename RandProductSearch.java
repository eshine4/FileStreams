import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;

public class RandProductSearch extends JFrame {
    private JTextField searchField = new JTextField(15);
    private JTextArea results = new JTextArea();
    private RandomAccessFile raf;

    public RandProductSearch() {
        setTitle("Random Product Search");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Search Name"));
        top.add(searchField);
        JButton goBtn = new JButton("Search");
        top.add(goBtn);
        add(top, BorderLayout.NORTH);

        results.setEditable(false);
        add(new JScrollPane(results), BorderLayout.CENTER);

        JButton quitBtn = new JButton("Quit");
        add(quitBtn, BorderLayout.SOUTH);

        try {
            raf = new RandomAccessFile("products.dat", "r");
        } catch (Exception e) {}

        goBtn.addActionListener(e -> search());
        quitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void search() {
        results.setText("");
        String target = searchField.getText().trim().toLowerCase();
        if (target.isEmpty()) return;

        try {
            long records = raf.length() / Product.RECORD_SIZE;
            for (int r = 0; r < records; r++) {
                raf.seek((long) r * Product.RECORD_SIZE);
                String name = readFixed(Product.NAME_LEN);
                String desc = readFixed(Product.DESC_LEN);
                String id = readFixed(Product.ID_LEN);
                double cost = raf.readDouble();

                if (name.trim().toLowerCase().contains(target)) {
                    results.append(name.trim() + " (" + id.trim() + ") $" + cost + "\n");
                }
            }
        } catch (Exception e) {}
    }

    private String readFixed(int len) throws Exception {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < len; i++) b.append(raf.readChar());
        return b.toString();
    }

    public static void main(String[] args) {
        new RandProductSearch();
    }
}
