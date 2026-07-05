import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Aplikasi Biodata Mahasiswa
 * ---------------------------------
 * Form input: NIM, Nama, Program Studi
 * Tombol Tampilkan  -> menampilkan data yang diinput ke area output
 * Tombol Reset      -> mengosongkan kembali area output (dan field input)
 *
 * Cara kompilasi & menjalankan (lewat terminal / cmd):
 *   javac BiodataMahasiswa.java
 *   java BiodataMahasiswa
 *
 * Atau tinggal buka & Run langsung di NetBeans / IntelliJ / Eclipse.
 */
public class BiodataMahasiswa extends JFrame {

    private JTextField txtNim;
    private JTextField txtNama;
    private JTextField txtProdi;
    private JTextArea txtOutput;

    public BiodataMahasiswa() {
        setTitle("Aplikasi Biodata Mahasiswa");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(buildInputPanel(), BorderLayout.NORTH);
        add(buildOutputPanel(), BorderLayout.CENTER);
    }

    private JPanel buildInputPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(new TitledBorder("Input Data"));
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // NIM
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("NIM"), gbc);
        txtNim = new JTextField(20);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtNim, gbc);

        // Nama
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Nama"), gbc);
        txtNama = new JTextField(20);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtNama, gbc);

        // Program Studi
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Program Studi"), gbc);
        txtProdi = new JTextField(20);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtProdi, gbc);

        // Tombol
        JButton btnTampilkan = new JButton("Tampilkan");
        JButton btnReset = new JButton("Reset");

        btnTampilkan.addActionListener(this::tampilkanData);
        btnReset.addActionListener(this::resetData);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnTampilkan);
        buttonPanel.add(btnReset);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        // Isi contoh data (opsional, boleh dihapus/diganti sesuai kebutuhan)
        txtNim.setText("20240040250");
        txtNama.setText("Widya Ohibor");
        txtProdi.setText("Teknik Informatika");

        return panel;
    }

    private JPanel buildOutputPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Output"));

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        panel.add(new JScrollPane(txtOutput), BorderLayout.CENTER);
        return panel;
    }

    private void tampilkanData(ActionEvent e) {
        String nim = txtNim.getText().trim();
        String nama = txtNama.getText().trim();
        String prodi = txtProdi.getText().trim();

        StringBuilder sb = new StringBuilder();
        sb.append("========== BIODATA MAHASISWA ==========\n\n");
        sb.append("NIM           : ").append(nim).append("\n");
        sb.append("Nama          : ").append(nama).append("\n");
        sb.append("Program Studi : ").append(prodi).append("\n");

        txtOutput.setText(sb.toString());
    }

    private void resetData(ActionEvent e) {
        txtNim.setText("");
        txtNama.setText("");
        txtProdi.setText("");
        txtOutput.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BiodataMahasiswa().setVisible(true));
    }
}