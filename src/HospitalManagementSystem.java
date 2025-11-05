import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * HospitalManagementSystem.java
 * Single-file Swing application with glossy-styled UI and MySQL backend.
 *
 * Change DB_USER and DB_PASS before running.
 */
public class HospitalManagementSystem {

    // ---------- DB CONFIG (CHANGE TO MATCH YOUR MYSQL) ----------
    private static final String DB_URL = "jdbc:mysql://localhost:3306/hospital_db";
    private static final String DB_USER = "root";       // change if needed
    private static final String DB_PASS = "";           // change to your MySQL password
    public static class HospitalLogin extends JFrame {
        private final JTextField usernameField;
        private final JPasswordField passwordField;

        public HospitalLogin() {
            setTitle("Hospital Staff Login");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(550, 420); // slightly larger window
            setLocationRelativeTo(null);

            JPanel panel = new JPanel(new GridBagLayout());
            panel.setBackground(new Color(245, 245, 245));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(15, 15, 15, 15); // more spacing between elements

            // Title
            JLabel title = new JLabel("🏥 Hospital Staff Login");
            title.setFont(new Font("Segoe UI", Font.BOLD, 26));
            gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.CENTER;
            panel.add(title, gbc);

            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.LINE_END;
            JLabel userLabel = new JLabel("Username: ");
            userLabel.setFont(new Font("Segue UI", Font.BOLD, 16));
            gbc.gridx = 0; gbc.gridy = 1;
            panel.add(userLabel, gbc);

            gbc.anchor = GridBagConstraints.LINE_START;
            usernameField = new JTextField();
            usernameField.setPreferredSize(new Dimension(250, 35)); // bigger field
            usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            gbc.gridx = 1;
            panel.add(usernameField, gbc);

            gbc.anchor = GridBagConstraints.LINE_END;
            JLabel passLabel = new JLabel("Password: ");
            passLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            gbc.gridx = 0; gbc.gridy = 2;
            panel.add(passLabel, gbc);

            gbc.anchor = GridBagConstraints.LINE_START;
            passwordField = new JPasswordField();
            passwordField.setPreferredSize(new Dimension(250, 35)); // bigger field
            passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            gbc.gridx = 1;
            panel.add(passwordField, gbc);

            JButton loginButton = new JButton("Login");
            loginButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
            loginButton.setBackground(new Color(0, 102, 204));
            loginButton.setForeground(Color.WHITE);
            loginButton.setFocusPainted(false);
            loginButton.setPreferredSize(new Dimension(140, 45)); // larger button
            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.CENTER;
            panel.add(loginButton, gbc);

            add(panel);

            loginButton.addActionListener(e -> authenticate());
        }


        private void authenticate() {
            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());

            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_db", "root", "yourpassword")) {
                String sql = "SELECT * FROM staff WHERE username=? AND password=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, user);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");
                    new BillingFrame().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials!");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
            }
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> new HospitalLogin().setVisible(true));
        }
    }
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // ensure JDBC driver loaded (modern drivers auto-register, but safe)
            try { Class.forName("com.mysql.cj.jdbc.Driver"); } catch (ClassNotFoundException ignored) {}
            showLoginPage();
        });
    }

    // ---------- DB HELPER ----------
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL,"root","Manav123@#$12");
    }

    // ---------- Styled UI helpers ----------
    private static JButton glossyButton(String text, int fontSize) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, fontSize));
        b.setUI(new BasicButtonUI());
        b.setFocusPainted(false);
        b.setForeground(new Color(18, 48, 86));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(160, 180, 200)),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)
        ));
        b.setBackground(new Color(240, 248, 255));
        return b;
    }

    private static JPanel gradientPanel(Color top, Color bottom) {
        return new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                int w = getWidth(), h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, top, 0, h, bottom);
                g2.setPaint(gp);
                g2.fillRect(0, 0, w, h);
            }
        };
    }

    // ========== LOGIN PAGE (glossy) ==========
    private static void showLoginPage() {
        JFrame fram = new JFrame("Hospital Staff Login");
        fram.setSize(660, 420);
        fram.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fram.setLayout(new BorderLayout());

        JPanel header = gradientPanel(new Color(230, 240, 250), new Color(210, 225, 240));
        header.setPreferredSize(new Dimension(0, 110));
        header.setLayout(new GridBagLayout());
        JLabel title = new JLabel("Hospital Staff Login");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(34, 56, 82));
        header.add(title);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(14, 14, 14, 14);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userL = new JLabel("Username:");
        userL.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JTextField userF = new JTextField(30);

        JLabel passL = new JLabel("Password:");
        passL.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JPasswordField passF = new JPasswordField(30);

        JButton login = glossyButton("Login", 16);
        login.setBackground(new Color(0, 120, 215));
        login.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0; center.add(userL, gbc);
        gbc.gridx = 1; gbc.gridy = 0; center.add(userF, gbc);
        gbc.gridx = 0; gbc.gridy = 1; center.add(passL, gbc);
        gbc.gridx = 1; gbc.gridy = 1; center.add(passF, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        center.add(login, gbc);

        fram.add(header, BorderLayout.NORTH);
        fram.add(center, BorderLayout.CENTER);

        login.addActionListener(e -> {
            String u = userF.getText().trim();
            String p = new String(passF.getPassword());
            if (authenticate(u, p)) {
                fram.dispose();
                showDashboard();
            } else {
                JOptionPane.showMessageDialog(fram, "Invalid credentials", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        fram.setLocationRelativeTo(null);
        fram.setVisible(true);
    }

    private static boolean authenticate(String username, String password) {
        String sql = "SELECT * FROM staff WHERE username=? AND password=?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "DB Error: " + ex.getMessage());
            return false;
        }
    }

    // ========== DASHBOARD (glossy layout like your previous design) ==========
    private static void showDashboard() {
        JFrame f = new JFrame("Hospital Management System - Dashboard");
        f.setSize(1000, 720);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        JPanel header = gradientPanel(new Color(230, 240, 250), new Color(210, 225, 240));
        header.setPreferredSize(new Dimension(0, 100));
        header.setLayout(new BorderLayout());
        JLabel hLabel = new JLabel("Welcome to Hospital Management Dashboard", SwingConstants.CENTER);
        hLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        hLabel.setBorder(BorderFactory.createEmptyBorder(18, 0, 18, 0));
        header.add(hLabel, BorderLayout.CENTER);

        JPanel center = new JPanel(new GridLayout(6, 1, 10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(16, 50, 20, 50));

        center.add(glossyPanelButton("➕ Add / Manage Patients", e -> showPatientManagement()));
        center.add(glossyPanelButton("👨‍⚕️ Manage Doctors", e -> showDoctorManagement()));
        center.add(glossyPanelButton("📅 Doctor Schedules", e -> showScheduleManagement()));
        center.add(glossyPanelButton("🗓 Appointments", e -> showAppointmentManagement()));
        center.add(glossyPanelButton("💳 Billing", e -> showBillingManagement()));
        center.add(glossyPanelButton("🚪 Logout", e -> {
            int ch = JOptionPane.showConfirmDialog(f, "Logout and return to login?", "Logout", JOptionPane.YES_NO_OPTION);
            if (ch == JOptionPane.YES_OPTION) { f.dispose(); showLoginPage(); }
        }));
        // 💳 Billing Tab
        JPanel billingPanel = new JPanel(new GridLayout(2, 1, 20, 20));
        billingPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        JButton openBillingBtn = new JButton("💳 Open Billing System");
        billingPanel.add(openBillingBtn);
        openBillingBtn.addActionListener(e -> new BillingFrame().setVisible(true));
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Billing", billingPanel);

        f.add(header, BorderLayout.NORTH);
        f.add(center, BorderLayout.CENTER);

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    private static JPanel glossyPanelButton(String label, ActionListener action) {
        JPanel p = gradientPanel(new Color(245, 250, 255), new Color(220, 235, 245));
        p.setLayout(new GridBagLayout());
        JButton b = glossyButton(label, 18);
        b.addActionListener(action);
        p.add(b);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(170, 185, 200)),
                BorderFactory.createEmptyBorder(8,8,8,8)
        ));
        return p;
    }

    // ========== PATIENT MANAGEMENT (form + table, glossy header) ==========
    private static void showPatientManagement() {
        JFrame f = new JFrame("Patient Management");
        f.setSize(920, 520);
        f.setLayout(new BorderLayout(8,8));
        f.setLocationRelativeTo(null);

        JPanel head = gradientPanel(new Color(235,245,255), new Color(210,225,240));
        head.setPreferredSize(new Dimension(0,70));
        head.setLayout(new GridBagLayout());
        JLabel title = new JLabel("Manage Patients");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        head.add(title);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(10,16,10,16));
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(8,8,8,8); gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel nL = new JLabel("Name:"); JTextField nF = new JTextField();
        JLabel dL = new JLabel("Disease:"); JTextField dF = new JTextField();
        JLabel gL = new JLabel("Gender:"); JTextField gF = new JTextField();
        JLabel aL = new JLabel("Age:"); JTextField aF = new JTextField();
        JButton add = glossyButton("Add Patient", 14);
        JButton view = glossyButton("View All", 14);

        gbc.gridx=0; gbc.gridy=0; form.add(nL, gbc); gbc.gridx=1; form.add(nF, gbc);
        gbc.gridx=0; gbc.gridy=1; form.add(dL, gbc); gbc.gridx=1; form.add(dF, gbc);
        gbc.gridx=0; gbc.gridy=2; form.add(gL, gbc); gbc.gridx=1; form.add(gF, gbc);
        gbc.gridx=0; gbc.gridy=3; form.add(aL, gbc); gbc.gridx=1; form.add(aF, gbc);
        gbc.gridx=0; gbc.gridy=4; gbc.gridwidth=2; JPanel row = new JPanel(new GridLayout(1,2,10,10)); row.add(add); row.add(view); form.add(row, gbc);

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Name","Disease","Gender","Age"}, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // actions
        add.addActionListener(e -> {
            String name = nF.getText().trim();
            String disease = dF.getText().trim();
            String gender = gF.getText().trim();
            String ageS = aF.getText().trim();
            if (name.isEmpty() || ageS.isEmpty()) { JOptionPane.showMessageDialog(f, "Name & Age required"); return; }
            try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("INSERT INTO patient(name, disease, gender, age) VALUES(?,?,?,?)")) {
                ps.setString(1, name); ps.setString(2, disease); ps.setString(3, gender); ps.setInt(4, Integer.parseInt(ageS));
                ps.executeUpdate();
                JOptionPane.showMessageDialog(f, "Patient added");
                nF.setText(""); dF.setText(""); gF.setText(""); aF.setText("");
                loadPatientsIntoModel(model);
            } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(f, "DB Error: "+ex.getMessage()); }
        });

        view.addActionListener(e -> loadPatientsIntoModel(model));
        loadPatientsIntoModel(model);

        f.add(head, BorderLayout.NORTH);
        f.add(form, BorderLayout.WEST);
        f.add(scroll, BorderLayout.CENTER);
        f.setVisible(true);
    }

    private static void loadPatientsIntoModel(DefaultTableModel model) {
        model.setRowCount(0);
        try (Connection c = getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM patient ORDER BY id")) {
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("id"), rs.getString("name"), rs.getString("disease"), rs.getString("gender"), rs.getInt("age")});
            }
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(null, "DB Error: "+ex.getMessage()); }
    }

    // ========== DOCTOR MANAGEMENT ==========
    private static void showDoctorManagement() {
        JFrame f = new JFrame("Doctor Management");
        f.setSize(920, 500);
        f.setLayout(new BorderLayout(8,8));
        f.setLocationRelativeTo(null);

        JPanel head = gradientPanel(new Color(235,245,255), new Color(210,225,240));
        head.setPreferredSize(new Dimension(0,70));
        head.setLayout(new GridBagLayout());
        head.add(new JLabel("Manage Doctors"), new GridBagConstraints());

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(10,16,10,16));
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(8,8,8,8); gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel nL = new JLabel("Name:"); JTextField nF = new JTextField();
        JLabel sL = new JLabel("Specialization:"); JTextField sF = new JTextField();
        JLabel pL = new JLabel("Phone:"); JTextField pF = new JTextField();
        JButton add = glossyButton("Add Doctor", 14); JButton view = glossyButton("View All", 14);

        gbc.gridx=0; gbc.gridy=0; form.add(nL, gbc); gbc.gridx=1; form.add(nF, gbc);
        gbc.gridx=0; gbc.gridy=1; form.add(sL, gbc); gbc.gridx=1; form.add(sF, gbc);
        gbc.gridx=0; gbc.gridy=2; form.add(pL, gbc); gbc.gridx=1; form.add(pF, gbc);
        gbc.gridx=0; gbc.gridy=3; gbc.gridwidth=2; JPanel row = new JPanel(new GridLayout(1,2,10,10)); row.add(add); row.add(view); form.add(row, gbc);

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Name","Specialization","Phone"}, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add.addActionListener(e -> {
            String name = nF.getText().trim(); String spec = sF.getText().trim(); String phone = pF.getText().trim();
            if (name.isEmpty()) { JOptionPane.showMessageDialog(f, "Name required"); return; }
            try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("INSERT INTO doctor(name, specialization, phone) VALUES(?,?,?)")) {
                ps.setString(1, name); ps.setString(2, spec); ps.setString(3, phone); ps.executeUpdate();
                JOptionPane.showMessageDialog(f, "Doctor added"); nF.setText(""); sF.setText(""); pF.setText("");
                loadDoctorsIntoModel(model);
            } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(f, "DB Error: "+ex.getMessage()); }
        });

        view.addActionListener(e -> loadDoctorsIntoModel(model));
        loadDoctorsIntoModel(model);

        f.add(head, BorderLayout.NORTH);
        f.add(form, BorderLayout.WEST);
        f.add(scroll, BorderLayout.CENTER);
        f.setVisible(true);
    }

    private static void loadDoctorsIntoModel(DefaultTableModel model) {
        model.setRowCount(0);
        try (Connection c = getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM doctor ORDER BY id")) {
            while (rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("name"), rs.getString("specialization"), rs.getString("phone")});
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(null, "DB Error: "+ex.getMessage()); }
    }

    // ========== SCHEDULE MANAGEMENT ==========
    private static void showScheduleManagement() {
        JFrame f = new JFrame("Doctor Schedule Management");
        f.setSize(920, 520);
        f.setLayout(new BorderLayout(8,8));
        f.setLocationRelativeTo(null);

        JPanel head = gradientPanel(new Color(235,245,255), new Color(210,225,240));
        head.setPreferredSize(new Dimension(0,70));
        head.setLayout(new GridBagLayout());
        head.add(new JLabel("Doctor Schedules"));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(10,16,10,16));
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(8,8,8,8); gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel docL = new JLabel("Doctor:");
        JComboBox<String> cbDoc = new JComboBox<>();
        populateDoctorCombo(cbDoc);

        JLabel dayL = new JLabel("Day:");
        JComboBox<String> cbDay = new JComboBox<>(new String[]{"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"});

        JLabel timeL = new JLabel("Time (eg 10:00-14:00):");
        JTextField tF = new JTextField();
        JButton add = glossyButton("Add Schedule", 14); JButton view = glossyButton("View All", 14);

        gbc.gridx=0; gbc.gridy=0; form.add(docL, gbc); gbc.gridx=1; form.add(cbDoc, gbc);
        gbc.gridx=0; gbc.gridy=1; form.add(dayL, gbc); gbc.gridx=1; form.add(cbDay, gbc);
        gbc.gridx=0; gbc.gridy=2; form.add(timeL, gbc); gbc.gridx=1; form.add(tF, gbc);
        gbc.gridx=0; gbc.gridy=3; gbc.gridwidth=2; JPanel row = new JPanel(new GridLayout(1,2,10,10)); row.add(add); row.add(view); form.add(row, gbc);

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Doctor","Day","Time"}, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add.addActionListener(e -> {
            String docName = (String) cbDoc.getSelectedItem();
            String day = (String) cbDay.getSelectedItem();
            String time = tF.getText().trim();
            if (docName == null || time.isEmpty()) { JOptionPane.showMessageDialog(f, "Choose doctor and time"); return; }
            try (Connection c = getConnection(); PreparedStatement psd = c.prepareStatement("SELECT id FROM doctor WHERE name=?")) {
                psd.setString(1, docName);
                ResultSet rs = psd.executeQuery();
                if (rs.next()) {
                    int docId = rs.getInt("id");
                    try (PreparedStatement ps = c.prepareStatement("INSERT INTO schedule(doctor_id, day, time) VALUES(?,?,?)")) {
                        ps.setInt(1, docId); ps.setString(2, day); ps.setString(3, time); ps.executeUpdate();
                        JOptionPane.showMessageDialog(f, "Schedule added");
                        tF.setText("");
                        loadSchedulesIntoModel(model);
                    }
                } else JOptionPane.showMessageDialog(f, "Doctor not found");
            } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(f, "DB Error: "+ex.getMessage()); }
        });

        view.addActionListener(e -> { populateDoctorCombo(cbDoc); loadSchedulesIntoModel(model); });

        loadSchedulesIntoModel(model);
        f.add(head, BorderLayout.NORTH);
        f.add(form, BorderLayout.WEST);
        f.add(scroll, BorderLayout.CENTER);
        f.setVisible(true);
    }

    private static void populateDoctorCombo(JComboBox<String> cb) {
        cb.removeAllItems();
        try (Connection c = getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT name FROM doctor ORDER BY name")) {
            while (rs.next()) cb.addItem(rs.getString("name"));
        } catch (Exception ex) { ex.printStackTrace(); }
    }

    private static void loadSchedulesIntoModel(DefaultTableModel model) {
        model.setRowCount(0);
        String sql = "SELECT s.id, d.name, s.day, s.time FROM schedule s JOIN doctor d ON s.doctor_id=d.id ORDER BY s.id";
        try (Connection c = getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)});
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(null, "DB Error: "+ex.getMessage()); }
    }

    // ========== APPOINTMENTS ==========
    private static void showAppointmentManagement() {
        JFrame f = new JFrame("Appointment Management");
        f.setSize(940, 560);
        f.setLayout(new BorderLayout(8,8));
        f.setLocationRelativeTo(null);

        JPanel head = gradientPanel(new Color(235,245,255), new Color(210,225,240));
        head.setPreferredSize(new Dimension(0,70));
        Component appointments = head.add(new JLabel("Appointments"));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(10,16,10,16));
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(8,8,8,8); gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel pL = new JLabel("Patient ID:"); JTextField pF = new JTextField();
        JLabel dL = new JLabel("Doctor ID:"); JTextField dF = new JTextField();
        JLabel dtL = new JLabel("Date (YYYY-MM-DD):"); JTextField dtF = new JTextField();
        JLabel rL = new JLabel("Remarks:"); JTextField rF = new JTextField();

        JButton add = glossyButton("Schedule Appointment", 14); JButton view = glossyButton("View All", 14);

        gbc.gridx=0; gbc.gridy=0; form.add(pL, gbc); gbc.gridx=1; form.add(pF, gbc);
        gbc.gridx=0; gbc.gridy=1; form.add(dL, gbc); gbc.gridx=1; form.add(dF, gbc);
        gbc.gridx=0; gbc.gridy=2; form.add(dtL, gbc); gbc.gridx=1; form.add(dtF, gbc);
        gbc.gridx=0; gbc.gridy=3; form.add(rL, gbc); gbc.gridx=1; form.add(rF, gbc);
        gbc.gridx=0; gbc.gridy=4; gbc.gridwidth=2; JPanel row = new JPanel(new GridLayout(1,2,10,10)); row.add(add); row.add(view); form.add(row, gbc);

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Patient","Doctor","Date","Remarks"}, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add.addActionListener(e -> {
            try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("INSERT INTO appointment(patient_id, doctor_id, appointment_date, remarks) VALUES (?,?,?,?)")) {
                ps.setInt(1, Integer.parseInt(pF.getText().trim()));
                ps.setInt(2, Integer.parseInt(dF.getText().trim()));
                ps.setString(3, dtF.getText().trim());
                ps.setString(4, rF.getText().trim());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(f, "Appointment scheduled");
                pF.setText(""); dF.setText(""); dtF.setText(""); rF.setText("");
                loadAppointmentsIntoModel(model);
            } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(f, "Error: "+ex.getMessage()); }
        });

        view.addActionListener(e -> loadAppointmentsIntoModel(model));
        loadAppointmentsIntoModel(model);

        f.add(head, BorderLayout.NORTH);
        f.add(form, BorderLayout.WEST);
        f.add(scroll, BorderLayout.CENTER);
        f.setVisible(true);
    }

    private static void loadAppointmentsIntoModel(DefaultTableModel model) {
        model.setRowCount(0);
        String sql = "SELECT a.id, COALESCE(p.name, CONCAT('ID:',a.patient_id)), COALESCE(d.name, CONCAT('ID:',a.doctor_id)), a.appointment_date, a.remarks " +
                "FROM appointment a LEFT JOIN patient p ON a.patient_id=p.id LEFT JOIN doctor d ON a.doctor_id=d.id ORDER BY a.id";
        try (Connection c = getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)});
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(null, "DB Error: "+ex.getMessage()); }
    }

    // ========== BILLING ==========
    private static void showBillingManagement() {
        JFrame f = new JFrame("Billing Management");
        f.setSize(920, 520);
        f.setLayout(new BorderLayout(8,8));
        f.setLocationRelativeTo(null);

        JPanel head = gradientPanel(new Color(235,245,255), new Color(210,225,240));
        head.setPreferredSize(new Dimension(0,70));
        head.add(new JLabel("Billing"));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(10,16,10,16));
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(8,8,8,8); gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel appL = new JLabel("Appointment ID:"); JTextField appF = new JTextField();
        JLabel amtL = new JLabel("Amount:"); JTextField amtF = new JTextField();
        JLabel stL = new JLabel("Status (Paid/Unpaid):"); JTextField stF = new JTextField();

        JButton gen = glossyButton("Generate Bill", 14); JButton view = glossyButton("View Bills", 14);

        gbc.gridx=0; gbc.gridy=0; form.add(appL, gbc); gbc.gridx=1; form.add(appF, gbc);
        gbc.gridx=0; gbc.gridy=1; form.add(amtL, gbc); gbc.gridx=1; form.add(amtF, gbc);
        gbc.gridx=0; gbc.gridy=2; form.add(stL, gbc); gbc.gridx=1; form.add(stF, gbc);
        gbc.gridx=0; gbc.gridy=3; gbc.gridwidth=2; JPanel row = new JPanel(new GridLayout(1,2,10,10)); row.add(gen); row.add(view); form.add(row, gbc);

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID","AppointmentID","Amount","Status","BillDate"}, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        gen.addActionListener(e -> {
            try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("INSERT INTO billing(appointment_id, amount, status) VALUES(?,?,?)")) {
                ps.setInt(1, Integer.parseInt(appF.getText().trim()));
                ps.setDouble(2, Double.parseDouble(amtF.getText().trim()));
                ps.setString(3, stF.getText().trim());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(f, "Bill generated");
                appF.setText(""); amtF.setText(""); stF.setText("");
                loadBillsIntoModel(model);
            } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(f, "Error: "+ex.getMessage()); }
        });

        view.addActionListener(e -> loadBillsIntoModel(model));
        loadBillsIntoModel(model);

        f.add(head, BorderLayout.NORTH);
        f.add(form, BorderLayout.WEST);
        f.add(scroll, BorderLayout.CENTER);
        f.setVisible(true);
    }

    private static void loadBillsIntoModel(DefaultTableModel model) {
        model.setRowCount(0);
        String sql = "SELECT id, appointment_id, amount, status, bill_date FROM billing ORDER BY id";
        try (Connection c = getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getInt("appointment_id"), rs.getDouble("amount"), rs.getString("status"), rs.getTimestamp("bill_date")});
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(null, "DB Error: "+ex.getMessage()); }
    }
    // 💳 Billing Section (Integrated with MySQL)
    public static class BillingFrame extends JFrame {
        private final JTextField patientIdField;
        private final JTextField patientNameField;
        private final JTextField treatmentField;
        private final JTextField amountField;
        private final JTextField dateField;
        private final DefaultTableModel model;
        private Connection conn;

        public BillingFrame() {
            setTitle("💳 Hospital Billing System");
            setSize(900, 600);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLayout(new BorderLayout(10, 10));

            JLabel titleLabel = new JLabel("💳 Billing Section", JLabel.CENTER);
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
            add(titleLabel, BorderLayout.NORTH);

            // ---------- Input Panel ----------
            JPanel inputPanel = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            patientIdField = new JTextField(20);
            patientNameField = new JTextField(20);
            treatmentField = new JTextField(20);
            amountField = new JTextField(20);
            dateField = new JTextField(20);

            gbc.gridx = 0; gbc.gridy = 0; inputPanel.add(new JLabel("Patient ID:"), gbc);
            gbc.gridx = 1; inputPanel.add(patientIdField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; inputPanel.add(new JLabel("Patient Name:"), gbc);
            gbc.gridx = 1; inputPanel.add(patientNameField, gbc);
            gbc.gridx = 0; gbc.gridy = 2; inputPanel.add(new JLabel("Treatment:"), gbc);
            gbc.gridx = 1; inputPanel.add(treatmentField, gbc);
            gbc.gridx = 0; gbc.gridy = 3; inputPanel.add(new JLabel("Amount (₹):"), gbc);
            gbc.gridx = 1; inputPanel.add(amountField, gbc);
            gbc.gridx = 0; gbc.gridy = 4; inputPanel.add(new JLabel("Date (YYYY-MM-DD):"), gbc);
            gbc.gridx = 1; inputPanel.add(dateField, gbc);

            add(inputPanel, BorderLayout.WEST);

            // ---------- Table ----------
            model = new DefaultTableModel(new String[]{"ID", "Patient ID", "Name", "Treatment", "Amount", "Date"}, 0);
            JTable billsTable = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(billsTable);
            add(scrollPane, BorderLayout.CENTER);

            // ---------- Buttons ----------
            JPanel buttonPanel = new JPanel();
            JButton addBillBtn = new JButton("Generate Bill");
            JButton viewBillBtn = new JButton("View All Bills");
            JButton clearBtn = new JButton("Clear");

            buttonPanel.add(addBillBtn);
            buttonPanel.add(viewBillBtn);
            buttonPanel.add(clearBtn);
            add(buttonPanel, BorderLayout.SOUTH);

            connectDatabase();

            addBillBtn.addActionListener(e -> addBill());
            viewBillBtn.addActionListener(e -> viewBills());
            clearBtn.addActionListener(e -> clearFields());
        }

        private void connectDatabase() {
            try {
                conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/hospital_db",
                        "root",
                        "Manav123@#$12"
                );
                System.out.println("✅ Database Connected");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "DB Connection Failed: " + ex.getMessage());
            }
        }

        private void addBill() {
            try {
                String sql = "INSERT INTO billing (patient_id, patient_name, treatment, amount, billing_date) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, patientIdField.getText());
                ps.setString(2, patientNameField.getText());
                ps.setString(3, treatmentField.getText());
                ps.setDouble(4, Double.parseDouble(amountField.getText()));
                ps.setString(5, dateField.getText());
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "✅ Bill Generated Successfully!");
                viewBills();
            } catch (SQLException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }

        private void viewBills() {
            model.setRowCount(0);
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM billing ORDER BY id DESC")) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("id"),
                            rs.getString("patient_id"),
                            rs.getString("patient_name"),
                            rs.getString("treatment"),
                            rs.getDouble("amount"),
                            rs.getDate("billing_date")
                    });
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Failed to load bills: " + ex.getMessage());
            }
        }

        private void clearFields() {
            patientIdField.setText("");
            patientNameField.setText("");
            treatmentField.setText("");
            amountField.setText("");
            dateField.setText("");
        }
    }

}
