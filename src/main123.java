
import com.mysql.jdbc.PreparedStatement;
import java.awt.Color;
import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class main123 extends javax.swing.JFrame {
    Connection conn = null;
    Statement stmt = null;
    ResultSet rs = null;
   function m = new function();
    public main123() {
        super("main123");
        initComponents();
        conn = Connections.connection();
        loginForm.setVisible(true);
        GCMISystem.setVisible(false);
        login.setVisible(true);
        register.setVisible(false);
        forgot1.setVisible(false);
        forgot2.setVisible(false);
        panel.setVisible(true);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot.setBackground(new Color(13,71,161));
        bot.setForeground(Color.white);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot6.setBackground(Color.white);
        bot6.setForeground(Color.black);
        bot7.setBackground(Color.white);
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        Clearfield();
        add.setEnabled(true);
        sucUpdate.setEnabled(false);
        update.setEnabled(false);
        delete.setEnabled(false);
        add1.setEnabled(true);
        update1.setEnabled(false);
        delete1.setEnabled(false);
        add2.setEnabled(true);
        update2.setEnabled(false);
        delete2.setEnabled(false);
        add3.setEnabled(true);
        update3.setEnabled(false);
        delete3.setEnabled(false);
        add4.setEnabled(true);
        update4.setEnabled(false);
        delete4.setEnabled(false);
        m.searchData(jTable1,"");
        m.searchData1(jTable2,"");
        m.searchData2(jTable3,"");
        m.searchData3(jTable4,"");
        m.searchData4(jTable5,"");
        far();
        fart();
        farty();
        farto();
        recent();
        lr.setBackground(new Color(220,53,69));
        lr.setForeground(Color.white);
        rr.setBackground(new Color(13, 71, 161));
        rr.setForeground(Color.white);
    }
   
    public void tbload() {
        try {
            DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
            dt.setRowCount(0);
            stmt = conn.createStatement();
            String sql = "SELECT * FROM student";
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString(1));
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(4));
                v.add(rs.getString(5));
                v.add(rs.getString(6));
                v.add(rs.getString(7));
                v.add(rs.getString(8));
                dt.addRow(v);
            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void tbload1() {
        try {
            DefaultTableModel dt = (DefaultTableModel) jTable2.getModel();
            dt.setRowCount(0);
            stmt = conn.createStatement();
            String sql = "SELECT * FROM counselor";
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString(1));
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(4));
                dt.addRow(v);
            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void tbload2() {
        try {
            DefaultTableModel dt = (DefaultTableModel) jTable3.getModel();
            dt.setRowCount(0);
            stmt = conn.createStatement();
            String sql = "SELECT * FROM session";
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString(1));
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(4));
                v.add(rs.getString(5));
                v.add(rs.getString(6));
                dt.addRow(v);
            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void tbload3() {
        try {
            DefaultTableModel dt = (DefaultTableModel) jTable4.getModel();
            dt.setRowCount(0);
            stmt = conn.createStatement();
            String sql = "SELECT * FROM cases";
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString(1));
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(4));
                v.add(rs.getString(5));
                v.add(rs.getString(6));
                v.add(rs.getString(7));
                dt.addRow(v);
            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void tbload4() {
        try {
            DefaultTableModel dt = (DefaultTableModel) jTable5.getModel();
            
            dt.setRowCount(0);
            stmt = conn.createStatement();
            String sql = "SELECT * FROM account";
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString(1));
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(4));
                v.add(rs.getString(5));
                
                dt.addRow(v);
            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void recent() {
        try {
            DefaultTableModel dt = (DefaultTableModel) jTable6.getModel();
            dt.setRowCount(0);
            stmt = conn.createStatement();
            String sql = "SELECT * FROM account order by id desc limit 5";
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(7));
                dt.addRow(v);
            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void far() {
        try {
            stmt = conn.createStatement();
            String sql = "SELECT * FROM student";
            rs = stmt.executeQuery(sql);
            combo.removeAllItems();
            String sql2 = "SELECT * FROM student";
            rs = stmt.executeQuery(sql2);
            combo2.removeAllItems();
            while (rs.next()) {
                combo.addItem(rs.getString(2));
                combo2.addItem(rs.getString(2));
            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void farty() {
        try {
            stmt = conn.createStatement();
            String sql = "SELECT * FROM student";
            rs = stmt.executeQuery(sql);
            combo.removeAllItems();
            String sql2 = "SELECT * FROM student";
            rs = stmt.executeQuery(sql2);
            combo2.removeAllItems();
            while (rs.next()) {
                combo3.addItem(rs.getString(2));
                combo4.addItem(rs.getString(2));
            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void fart() {
        try {
            stmt = conn.createStatement();
            String sql = "SELECT * FROM counselor";
            rs = stmt.executeQuery(sql);
            combo1.removeAllItems();
            while (rs.next()) {
                combo1.addItem(rs.getString(2));

            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void farto() {
        try {
            stmt = conn.createStatement();
            String sql = "SELECT * FROM counselor";
            rs = stmt.executeQuery(sql);
            combo1.removeAllItems();
            while (rs.next()) {
                combo5.addItem(rs.getString(2));

            }
        } catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    public void Clearfield() {
        recent();
        far();
        fart();
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        rdate.setDate(null);
        dater.setDate(null);
        jButton14.setEnabled(true);
        update.setEnabled(false);
        delete.setEnabled(false);
        add1.setEnabled(true);
        update1.setEnabled(false);
        delete1.setEnabled(false);
        add2.setEnabled(true);
        update2.setEnabled(false);
        delete2.setEnabled(false);
        add3.setEnabled(true);
        update3.setEnabled(false);
        delete3.setEnabled(false);
        jButton21.setEnabled(true);
        jButton23.setEnabled(false);
        delete4.setEnabled(false);
        Id.setText("");
        fullname.setText("");
        gender.setSelectedIndex(-1);
        bdate.setDate(null);
        course1.setSelectedIndex(-1);
        level.setSelectedIndex(-1);
        contact.setText("");
        address.setText("");
        jTable1.clearSelection();
        jTable2.clearSelection();
        jTable3.clearSelection();
        jTable4.clearSelection();
        jTable5.clearSelection();
        Id1.setText("");
        name.setText("");
        quali.setText("");
        special.setText("");
        Id2.setText("");
        combo.setSelectedIndex(-1);
        combo1.setSelectedIndex(-1);
        combo3.setSelectedIndex(-1);
        combo4.setSelectedIndex(-1);
        combo5.setSelectedIndex(-1);
        type.setSelectedIndex(-1);
        note.setText("");
        Id3.setText("");
        combo2.setSelectedIndex(-1);
        type1.setSelectedIndex(-1);
        desc.setText("");
        sts.setSelectedIndex(-1);
        prt.setSelectedIndex(-1);
        Id4.setText("");
        name3.setText("");
        name5.setText("");
        pass.setText("");
        contact1.setText("");
        gender1.setSelectedIndex(-1);
        textfield.setText("");
        textfield1.setText("");
        textfield2.setText("");
        textfield3.setText("");
        textfield4.setText("");
        Id.setVisible(false);
        Id1.setVisible(false);
        Id2.setVisible(false);
        Id3.setVisible(false);
        Id4.setVisible(false);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        GCMISystem = new javax.swing.JPanel();
        taskBar = new javax.swing.JPanel();
        bot = new javax.swing.JButton();
        bot1 = new javax.swing.JButton();
        bot2 = new javax.swing.JButton();
        bot3 = new javax.swing.JButton();
        bot4 = new javax.swing.JButton();
        bot5 = new javax.swing.JButton();
        jLabel77 = new javax.swing.JLabel();
        jLabel79 = new javax.swing.JLabel();
        bot6 = new javax.swing.JButton();
        bot7 = new javax.swing.JButton();
        updateAccount = new javax.swing.JPanel();
        jLabel48 = new javax.swing.JLabel();
        name3 = new javax.swing.JTextField();
        jLabel50 = new javax.swing.JLabel();
        contact1 = new javax.swing.JTextField();
        jLabel51 = new javax.swing.JLabel();
        name5 = new javax.swing.JTextField();
        jLabel105 = new javax.swing.JLabel();
        gender1 = new javax.swing.JComboBox<>();
        jLabel49 = new javax.swing.JLabel();
        pass = new javax.swing.JPasswordField();
        showpass = new javax.swing.JCheckBox();
        jLabel17 = new javax.swing.JLabel();
        jLabel95 = new javax.swing.JLabel();
        pass2 = new javax.swing.JPasswordField();
        showpass3 = new javax.swing.JCheckBox();
        update4 = new javax.swing.JButton();
        jButton20 = new javax.swing.JButton();
        jLabel116 = new javax.swing.JLabel();
        addAccount = new javax.swing.JPanel();
        jLabel96 = new javax.swing.JLabel();
        name6 = new javax.swing.JTextField();
        jLabel100 = new javax.swing.JLabel();
        name7 = new javax.swing.JTextField();
        jLabel101 = new javax.swing.JLabel();
        pass3 = new javax.swing.JPasswordField();
        showpass5 = new javax.swing.JCheckBox();
        pass4 = new javax.swing.JPasswordField();
        jLabel111 = new javax.swing.JLabel();
        showpass7 = new javax.swing.JCheckBox();
        gender3 = new javax.swing.JComboBox<>();
        contact3 = new javax.swing.JTextField();
        jLabel112 = new javax.swing.JLabel();
        jLabel113 = new javax.swing.JLabel();
        jLabel114 = new javax.swing.JLabel();
        jButton17 = new javax.swing.JButton();
        clear4 = new javax.swing.JButton();
        add4 = new javax.swing.JButton();
        jLabel115 = new javax.swing.JLabel();
        panel5 = new javax.swing.JPanel();
        Id4 = new javax.swing.JTextField();
        delete4 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jScrollPane10 = new javax.swing.JScrollPane();
        jTable5 = new javax.swing.JTable();
        jLabel92 = new javax.swing.JLabel();
        jLabel93 = new javax.swing.JLabel();
        textfield4 = new javax.swing.JTextField();
        jButton21 = new javax.swing.JButton();
        jButton22 = new javax.swing.JButton();
        jButton23 = new javax.swing.JButton();
        panel4 = new javax.swing.JPanel();
        Id3 = new javax.swing.JTextField();
        jScrollPane9 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        textfield3 = new javax.swing.JTextField();
        jLabel91 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        delete3 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        add3 = new javax.swing.JButton();
        update3 = new javax.swing.JButton();
        jButton27 = new javax.swing.JButton();
        insertStud = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        fullname1 = new javax.swing.JTextField();
        bdate1 = new de.wannawork.jcalendar.JCalendarComboBox();
        jLabel69 = new javax.swing.JLabel();
        gender2 = new javax.swing.JComboBox<>();
        jLabel72 = new javax.swing.JLabel();
        contact2 = new javax.swing.JTextField();
        jScrollPane11 = new javax.swing.JScrollPane();
        address1 = new javax.swing.JTextArea();
        jLabel73 = new javax.swing.JLabel();
        level1 = new javax.swing.JComboBox<>();
        jLabel80 = new javax.swing.JLabel();
        course2 = new javax.swing.JComboBox<>();
        jLabel81 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        clear = new javax.swing.JButton();
        add = new javax.swing.JButton();
        jLabel94 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        clear5 = new javax.swing.JButton();
        panel = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        std_total = new javax.swing.JLabel();
        jLabel83 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        case_total = new javax.swing.JLabel();
        jLabel86 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        acc_total = new javax.swing.JLabel();
        jLabel87 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        user124 = new javax.swing.JLabel();
        jScrollPane13 = new javax.swing.JScrollPane();
        jTable6 = new javax.swing.JTable();
        user123 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        panel3 = new javax.swing.JPanel();
        Id2 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jLabel90 = new javax.swing.JLabel();
        textfield2 = new javax.swing.JTextField();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        delete2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        update2 = new javax.swing.JButton();
        add2 = new javax.swing.JButton();
        jButton26 = new javax.swing.JButton();
        panel2 = new javax.swing.JPanel();
        Id1 = new javax.swing.JTextField();
        delete1 = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel89 = new javax.swing.JLabel();
        textfield1 = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        update1 = new javax.swing.JButton();
        add1 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        panel1 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel88 = new javax.swing.JLabel();
        textfield = new javax.swing.JTextField();
        Id = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        update = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        addCase = new javax.swing.JPanel();
        jLabel130 = new javax.swing.JLabel();
        jLabel131 = new javax.swing.JLabel();
        jLabel132 = new javax.swing.JLabel();
        combo5 = new javax.swing.JComboBox<>();
        type3 = new javax.swing.JComboBox<>();
        jLabel133 = new javax.swing.JLabel();
        jLabel134 = new javax.swing.JLabel();
        jScrollPane16 = new javax.swing.JScrollPane();
        desc1 = new javax.swing.JTextArea();
        jLabel135 = new javax.swing.JLabel();
        sts1 = new javax.swing.JComboBox<>();
        prt1 = new javax.swing.JComboBox<>();
        jLabel136 = new javax.swing.JLabel();
        rdate1 = new de.wannawork.jcalendar.JCalendarComboBox();
        jLabel137 = new javax.swing.JLabel();
        jButton25 = new javax.swing.JButton();
        clear3 = new javax.swing.JButton();
        GHD = new javax.swing.JButton();
        updateCounsel = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        name = new javax.swing.JTextField();
        jLabel35 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        quali = new javax.swing.JTextArea();
        jLabel36 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        special = new javax.swing.JTextArea();
        edit = new javax.swing.JButton();
        jLabel119 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jLabel120 = new javax.swing.JLabel();
        updateStud = new javax.swing.JPanel();
        fullname = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        bdate = new de.wannawork.jcalendar.JCalendarComboBox();
        course1 = new javax.swing.JComboBox<>();
        jLabel21 = new javax.swing.JLabel();
        gender = new javax.swing.JComboBox<>();
        jLabel32 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        level = new javax.swing.JComboBox<>();
        jLabel28 = new javax.swing.JLabel();
        contact = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        address = new javax.swing.JTextArea();
        jLabel29 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        sucUpdate = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        sucUpdate1 = new javax.swing.JButton();
        addCounsel = new javax.swing.JPanel();
        insert = new javax.swing.JButton();
        clear1 = new javax.swing.JButton();
        jLabel47 = new javax.swing.JLabel();
        name1 = new javax.swing.JTextField();
        jLabel117 = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        quali1 = new javax.swing.JTextArea();
        jLabel118 = new javax.swing.JLabel();
        jScrollPane14 = new javax.swing.JScrollPane();
        special1 = new javax.swing.JTextArea();
        jButton4 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        updateCase = new javax.swing.JPanel();
        combo2 = new javax.swing.JComboBox<>();
        jLabel42 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        type1 = new javax.swing.JComboBox<>();
        jLabel43 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        desc = new javax.swing.JTextArea();
        jLabel45 = new javax.swing.JLabel();
        rdate = new de.wannawork.jcalendar.JCalendarComboBox();
        jLabel85 = new javax.swing.JLabel();
        sts = new javax.swing.JComboBox<>();
        jLabel44 = new javax.swing.JLabel();
        prt = new javax.swing.JComboBox<>();
        dfg = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jLabel41 = new javax.swing.JLabel();
        jLabel129 = new javax.swing.JLabel();
        updateSession = new javax.swing.JPanel();
        jLabel38 = new javax.swing.JLabel();
        combo = new javax.swing.JComboBox<>();
        jLabel84 = new javax.swing.JLabel();
        combo1 = new javax.swing.JComboBox<>();
        jLabel71 = new javax.swing.JLabel();
        dater = new de.wannawork.jcalendar.JCalendarComboBox();
        jLabel39 = new javax.swing.JLabel();
        type = new javax.swing.JComboBox<>();
        jLabel40 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        note = new javax.swing.JTextArea();
        edit2 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jLabel37 = new javax.swing.JLabel();
        jLabel121 = new javax.swing.JLabel();
        addSession = new javax.swing.JPanel();
        jLabel122 = new javax.swing.JLabel();
        jLabel123 = new javax.swing.JLabel();
        combo3 = new javax.swing.JComboBox<>();
        jLabel124 = new javax.swing.JLabel();
        dater1 = new de.wannawork.jcalendar.JCalendarComboBox();
        jLabel125 = new javax.swing.JLabel();
        jScrollPane15 = new javax.swing.JScrollPane();
        note1 = new javax.swing.JTextArea();
        jButton24 = new javax.swing.JButton();
        type2 = new javax.swing.JComboBox<>();
        jLabel126 = new javax.swing.JLabel();
        combo4 = new javax.swing.JComboBox<>();
        jLabel127 = new javax.swing.JLabel();
        jLabel128 = new javax.swing.JLabel();
        clear2 = new javax.swing.JButton();
        insert2 = new javax.swing.JButton();
        panel6 = new javax.swing.JPanel();
        jLabel60 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        jLabel67 = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        loginForm = new javax.swing.JPanel();
        jPanel26 = new javax.swing.JPanel();
        login = new javax.swing.JPanel();
        lgn3 = new javax.swing.JButton();
        showpass1 = new javax.swing.JCheckBox();
        name4 = new javax.swing.JTextField();
        pass1 = new javax.swing.JPasswordField();
        jLabel106 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        register = new javax.swing.JPanel();
        jLabel52 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        jLabel76 = new javax.swing.JLabel();
        gender19 = new javax.swing.JComboBox<>();
        reg = new javax.swing.JButton();
        showpass2 = new javax.swing.JCheckBox();
        name19 = new javax.swing.JTextField();
        pass19 = new javax.swing.JPasswordField();
        contact19 = new javax.swing.JTextField();
        cpass19 = new javax.swing.JPasswordField();
        jLabel102 = new javax.swing.JLabel();
        jLabel103 = new javax.swing.JLabel();
        jLabel104 = new javax.swing.JLabel();
        rname = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        forgot1 = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        fmobile = new javax.swing.JTextField();
        jButton18 = new javax.swing.JButton();
        jLabel107 = new javax.swing.JLabel();
        showpass4 = new javax.swing.JCheckBox();
        npass = new javax.swing.JPasswordField();
        jLabel108 = new javax.swing.JLabel();
        cfpass = new javax.swing.JPasswordField();
        jLabel78 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel138 = new javax.swing.JLabel();
        forgot2 = new javax.swing.JPanel();
        jLabel97 = new javax.swing.JLabel();
        femail = new javax.swing.JTextField();
        jButton15 = new javax.swing.JButton();
        showpass6 = new javax.swing.JCheckBox();
        npass1 = new javax.swing.JPasswordField();
        jLabel109 = new javax.swing.JLabel();
        jLabel110 = new javax.swing.JLabel();
        cfpass1 = new javax.swing.JPasswordField();
        jLabel99 = new javax.swing.JLabel();
        jLabel98 = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel139 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel82 = new javax.swing.JLabel();
        lr = new javax.swing.JButton();
        rr = new javax.swing.JButton();
        jButton31 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setExtendedState(100);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        GCMISystem.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        taskBar.setBackground(new java.awt.Color(21, 101, 192));
        taskBar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bot.setBackground(new java.awt.Color(245, 247, 250));
        bot.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bot.setForeground(new java.awt.Color(51, 51, 51));
        bot.setIcon(new javax.swing.ImageIcon(getClass().getResource("/newIcon/dashboard (1).png"))); // NOI18N
        bot.setToolTipText("Go to Dashboard");
        bot.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bot.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bot.setFocusable(false);
        bot.setVerifyInputWhenFocusTarget(false);
        bot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botActionPerformed(evt);
            }
        });
        taskBar.add(bot, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 20, 30, 30));

        bot1.setBackground(new java.awt.Color(245, 247, 250));
        bot1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bot1.setForeground(new java.awt.Color(51, 51, 51));
        bot1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/graduated.png"))); // NOI18N
        bot1.setToolTipText("Go to Student");
        bot1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bot1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bot1.setFocusable(false);
        bot1.setVerifyInputWhenFocusTarget(false);
        bot1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bot1ActionPerformed(evt);
            }
        });
        taskBar.add(bot1, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 20, 30, 30));

        bot2.setBackground(new java.awt.Color(245, 247, 250));
        bot2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bot2.setForeground(new java.awt.Color(51, 51, 51));
        bot2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/newIcon/auditor.png"))); // NOI18N
        bot2.setToolTipText("Go to Counselor");
        bot2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bot2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bot2.setFocusable(false);
        bot2.setVerifyInputWhenFocusTarget(false);
        bot2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bot2ActionPerformed(evt);
            }
        });
        taskBar.add(bot2, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 20, 30, 30));

        bot3.setBackground(new java.awt.Color(245, 247, 250));
        bot3.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bot3.setForeground(new java.awt.Color(51, 51, 51));
        bot3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/health-advice.png"))); // NOI18N
        bot3.setToolTipText("Go to Counselling session");
        bot3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bot3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bot3.setFocusable(false);
        bot3.setVerifyInputWhenFocusTarget(false);
        bot3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bot3ActionPerformed(evt);
            }
        });
        taskBar.add(bot3, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 20, 30, 30));

        bot4.setBackground(new java.awt.Color(245, 247, 250));
        bot4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bot4.setForeground(new java.awt.Color(51, 51, 51));
        bot4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/newIcon/case-study.png"))); // NOI18N
        bot4.setToolTipText("Go to Cases");
        bot4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bot4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bot4.setFocusable(false);
        bot4.setVerifyInputWhenFocusTarget(false);
        bot4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bot4ActionPerformed(evt);
            }
        });
        taskBar.add(bot4, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 20, 30, 30));

        bot5.setBackground(new java.awt.Color(245, 247, 250));
        bot5.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bot5.setForeground(new java.awt.Color(51, 51, 51));
        bot5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/permission-management.png"))); // NOI18N
        bot5.setToolTipText("Go to Account");
        bot5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bot5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bot5.setFocusable(false);
        bot5.setVerifyInputWhenFocusTarget(false);
        bot5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bot5ActionPerformed(evt);
            }
        });
        taskBar.add(bot5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 20, 30, 30));

        jLabel77.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel77.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/CIT1.png"))); // NOI18N
        jLabel77.setToolTipText("BSIT LOGO");
        taskBar.add(jLabel77, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 70));

        jLabel79.setBackground(new java.awt.Color(255, 255, 255));
        jLabel79.setFont(new java.awt.Font("Arial Black", 1, 36)); // NOI18N
        jLabel79.setForeground(new java.awt.Color(255, 255, 255));
        jLabel79.setText("GMS");
        taskBar.add(jLabel79, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, 110, 50));

        bot6.setBackground(new java.awt.Color(220, 53, 69));
        bot6.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bot6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/logout (1).png"))); // NOI18N
        bot6.setToolTipText("Go to Log Out");
        bot6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bot6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bot6.setFocusable(false);
        bot6.setVerifyInputWhenFocusTarget(false);
        bot6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bot6ActionPerformed(evt);
            }
        });
        taskBar.add(bot6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 20, 30, 30));

        bot7.setBackground(new java.awt.Color(204, 204, 204));
        bot7.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bot7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/information-button.png"))); // NOI18N
        bot7.setToolTipText("Go to Information");
        bot7.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bot7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bot7.setFocusable(false);
        bot7.setVerifyInputWhenFocusTarget(false);
        bot7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bot7ActionPerformed(evt);
            }
        });
        taskBar.add(bot7, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 20, 30, 30));

        GCMISystem.add(taskBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1150, 70));

        updateAccount.setBackground(new java.awt.Color(245, 247, 250));
        updateAccount.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel48.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(51, 51, 51));
        jLabel48.setText("Email address");
        updateAccount.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 70, 120, 30));

        name3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        name3.setForeground(new java.awt.Color(51, 51, 51));
        name3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        name3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                name3KeyTyped(evt);
            }
        });
        updateAccount.add(name3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 100, 340, 30));

        jLabel50.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(51, 51, 51));
        jLabel50.setText("Mobile number");
        updateAccount.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 70, 130, 30));

        contact1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        contact1.setForeground(new java.awt.Color(51, 51, 51));
        contact1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        contact1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                contact1KeyTyped(evt);
            }
        });
        updateAccount.add(contact1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 100, 340, 30));

        jLabel51.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel51.setForeground(new java.awt.Color(51, 51, 51));
        jLabel51.setText("Name");
        updateAccount.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, 70, 30));

        name5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        name5.setForeground(new java.awt.Color(51, 51, 51));
        name5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateAccount.add(name5, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 180, 340, 30));

        jLabel105.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel105.setForeground(new java.awt.Color(51, 51, 51));
        jLabel105.setText("Gender");
        updateAccount.add(jLabel105, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 150, 80, 30));

        gender1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        gender1.setForeground(new java.awt.Color(51, 51, 51));
        gender1.setMaximumRowCount(2);
        gender1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female", "" }));
        gender1.setSelectedIndex(-1);
        gender1.setToolTipText("Select Gender");
        gender1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateAccount.add(gender1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 180, 340, 30));

        jLabel49.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(51, 51, 51));
        jLabel49.setText(" Confirm password");
        updateAccount.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 230, 170, 30));

        pass.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        pass.setForeground(new java.awt.Color(51, 51, 51));
        pass.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        pass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                passKeyTyped(evt);
            }
        });
        updateAccount.add(pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 260, 310, 30));

        showpass.setBackground(new java.awt.Color(255, 255, 255));
        showpass.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        showpass.setForeground(new java.awt.Color(255, 255, 255));
        showpass.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        showpass.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showpass.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/eye.png"))); // NOI18N
        showpass.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/hidden.png"))); // NOI18N
        showpass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpassActionPerformed(evt);
            }
        });
        updateAccount.add(showpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 260, 30, 30));

        jLabel17.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(51, 51, 51));
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        jLabel17.setText(" UPDATE ACCOUNT");
        updateAccount.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 0, -1, 50));

        jLabel95.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel95.setForeground(new java.awt.Color(51, 51, 51));
        jLabel95.setText("Password");
        updateAccount.add(jLabel95, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 230, 100, 30));

        pass2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        pass2.setForeground(new java.awt.Color(51, 51, 51));
        pass2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        pass2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                pass2KeyTyped(evt);
            }
        });
        updateAccount.add(pass2, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 260, 310, 30));

        showpass3.setBackground(new java.awt.Color(255, 255, 255));
        showpass3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        showpass3.setForeground(new java.awt.Color(255, 255, 255));
        showpass3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        showpass3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showpass3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/eye.png"))); // NOI18N
        showpass3.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/hidden.png"))); // NOI18N
        showpass3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpass3ActionPerformed(evt);
            }
        });
        updateAccount.add(showpass3, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 260, 30, 30));

        update4.setBackground(new java.awt.Color(0, 123, 255));
        update4.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        update4.setForeground(new java.awt.Color(255, 255, 255));
        update4.setText("Update Record");
        update4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        update4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        update4.setFocusable(false);
        update4.setPreferredSize(new java.awt.Dimension(100, 25));
        update4.setVerifyInputWhenFocusTarget(false);
        update4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                update4ActionPerformed(evt);
            }
        });
        updateAccount.add(update4, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 370, 150, 30));

        jButton20.setBackground(new java.awt.Color(52, 58, 64));
        jButton20.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton20.setForeground(new java.awt.Color(255, 255, 255));
        jButton20.setText("Cancel");
        jButton20.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton20.setFocusable(false);
        jButton20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton20ActionPerformed(evt);
            }
        });
        updateAccount.add(jButton20, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 370, 150, 30));

        jLabel116.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel116.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel116.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel116MouseClicked(evt);
            }
        });
        updateAccount.add(jLabel116, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 40, 30));

        GCMISystem.add(updateAccount, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        addAccount.setBackground(new java.awt.Color(245, 247, 250));
        addAccount.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel96.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel96.setForeground(new java.awt.Color(51, 51, 51));
        jLabel96.setText("Email address");
        addAccount.add(jLabel96, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, 120, 30));

        name6.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        name6.setForeground(new java.awt.Color(51, 51, 51));
        name6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        name6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                name6KeyTyped(evt);
            }
        });
        addAccount.add(name6, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 120, 340, 30));

        jLabel100.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel100.setForeground(new java.awt.Color(51, 51, 51));
        jLabel100.setText("Name");
        addAccount.add(jLabel100, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 70, 30));

        name7.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        name7.setForeground(new java.awt.Color(51, 51, 51));
        name7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        addAccount.add(name7, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 190, 340, 30));

        jLabel101.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel101.setForeground(new java.awt.Color(51, 51, 51));
        jLabel101.setText("Password");
        addAccount.add(jLabel101, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, 100, 30));

        pass3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        pass3.setForeground(new java.awt.Color(51, 51, 51));
        pass3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        pass3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                pass3KeyTyped(evt);
            }
        });
        addAccount.add(pass3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 270, 310, 30));

        showpass5.setBackground(new java.awt.Color(255, 255, 255));
        showpass5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        showpass5.setForeground(new java.awt.Color(255, 255, 255));
        showpass5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        showpass5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showpass5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/eye.png"))); // NOI18N
        showpass5.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/hidden.png"))); // NOI18N
        showpass5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpass5ActionPerformed(evt);
            }
        });
        addAccount.add(showpass5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 270, 30, 30));

        pass4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        pass4.setForeground(new java.awt.Color(51, 51, 51));
        pass4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        pass4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                pass4KeyTyped(evt);
            }
        });
        addAccount.add(pass4, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 270, 310, 30));

        jLabel111.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel111.setForeground(new java.awt.Color(51, 51, 51));
        jLabel111.setText(" Confirm password");
        addAccount.add(jLabel111, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 240, 170, 30));

        showpass7.setBackground(new java.awt.Color(255, 255, 255));
        showpass7.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        showpass7.setForeground(new java.awt.Color(255, 255, 255));
        showpass7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        showpass7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showpass7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/eye.png"))); // NOI18N
        showpass7.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/hidden.png"))); // NOI18N
        showpass7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpass7ActionPerformed(evt);
            }
        });
        addAccount.add(showpass7, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 270, 30, 30));

        gender3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        gender3.setForeground(new java.awt.Color(51, 51, 51));
        gender3.setMaximumRowCount(2);
        gender3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female", "" }));
        gender3.setSelectedIndex(-1);
        gender3.setToolTipText("Select Gender");
        gender3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        addAccount.add(gender3, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 190, 340, 30));

        contact3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        contact3.setForeground(new java.awt.Color(51, 51, 51));
        contact3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        contact3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                contact3KeyTyped(evt);
            }
        });
        addAccount.add(contact3, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 120, 340, 30));

        jLabel112.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel112.setForeground(new java.awt.Color(51, 51, 51));
        jLabel112.setText("Gender");
        addAccount.add(jLabel112, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 160, 80, 30));

        jLabel113.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel113.setForeground(new java.awt.Color(51, 51, 51));
        jLabel113.setText("Mobile number");
        addAccount.add(jLabel113, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 90, 130, 30));

        jLabel114.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel114.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel114.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/plus.png"))); // NOI18N
        jLabel114.setText(" ADD ACCOUNT");
        addAccount.add(jLabel114, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, -1, 50));

        jButton17.setBackground(new java.awt.Color(52, 58, 64));
        jButton17.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton17.setForeground(new java.awt.Color(255, 255, 255));
        jButton17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/close.png"))); // NOI18N
        jButton17.setText("Cancel");
        jButton17.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton17ActionPerformed(evt);
            }
        });
        addAccount.add(jButton17, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 380, 140, 30));

        clear4.setBackground(new java.awt.Color(108, 117, 125));
        clear4.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        clear4.setForeground(new java.awt.Color(255, 255, 255));
        clear4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/clean.png"))); // NOI18N
        clear4.setText("Clear Form");
        clear4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        clear4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clear4.setFocusable(false);
        clear4.setPreferredSize(new java.awt.Dimension(100, 25));
        clear4.setVerifyInputWhenFocusTarget(false);
        clear4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear4ActionPerformed(evt);
            }
        });
        addAccount.add(clear4, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 380, 140, 30));

        add4.setBackground(new java.awt.Color(40, 167, 69));
        add4.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        add4.setForeground(new java.awt.Color(255, 255, 255));
        add4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/diskette.png"))); // NOI18N
        add4.setText("Save Account");
        add4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        add4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        add4.setFocusable(false);
        add4.setPreferredSize(new java.awt.Dimension(100, 25));
        add4.setVerifyInputWhenFocusTarget(false);
        add4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add4ActionPerformed(evt);
            }
        });
        addAccount.add(add4, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 380, 150, 30));

        jLabel115.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel115.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel115.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel115MouseClicked(evt);
            }
        });
        addAccount.add(jLabel115, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 40, 30));

        GCMISystem.add(addAccount, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        panel5.setBackground(new java.awt.Color(245, 247, 250));
        panel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Id4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        Id4.setForeground(new java.awt.Color(51, 51, 51));
        Id4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Id4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        Id4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                Id4KeyTyped(evt);
            }
        });
        panel5.add(Id4, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 10, 50, 30));

        delete4.setBackground(new java.awt.Color(220, 53, 69));
        delete4.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        delete4.setForeground(new java.awt.Color(255, 255, 255));
        delete4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/bin.png"))); // NOI18N
        delete4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        delete4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        delete4.setFocusable(false);
        delete4.setPreferredSize(new java.awt.Dimension(100, 25));
        delete4.setVerifyInputWhenFocusTarget(false);
        delete4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete4ActionPerformed(evt);
            }
        });
        panel5.add(delete4, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 40, 40, 40));

        jButton10.setBackground(new java.awt.Color(23, 162, 184));
        jButton10.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/printer.png"))); // NOI18N
        jButton10.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton10.setFocusable(false);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        panel5.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 40, 40, 40));

        jTable5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jTable5.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable5.setForeground(new java.awt.Color(51, 51, 51));
        jTable5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                " ID", "EMAIL", "MOBILE NUMBER", "NAME", "GENDER"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTable5.setFocusable(false);
        jTable5.setGridColor(new java.awt.Color(204, 204, 204));
        jTable5.setRowHeight(25);
        jTable5.setSelectionBackground(new java.awt.Color(21, 101, 192));
        jTable5.setShowGrid(true);
        jTable5.setShowVerticalLines(false);
        jTable5.getTableHeader().setReorderingAllowed(false);
        jTable5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable5MouseClicked(evt);
            }
        });
        jScrollPane10.setViewportView(jTable5);

        panel5.add(jScrollPane10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 1110, 300));

        jLabel92.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel92.setForeground(new java.awt.Color(51, 51, 51));
        jLabel92.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel92.setText("Account record list");
        panel5.add(jLabel92, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 280, 40));

        jLabel93.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel93.setForeground(new java.awt.Color(51, 51, 51));
        jLabel93.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel93.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/people.png"))); // NOI18N
        jLabel93.setText(" Type here to search");
        panel5.add(jLabel93, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 120, 150, 30));

        textfield4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        textfield4.setForeground(new java.awt.Color(51, 51, 51));
        textfield4.setToolTipText("Type to search");
        textfield4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        textfield4.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        textfield4.setDragEnabled(true);
        textfield4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                textfield4KeyReleased(evt);
            }
        });
        panel5.add(textfield4, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 120, 210, 30));

        jButton21.setBackground(new java.awt.Color(40, 167, 69));
        jButton21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/plus.png"))); // NOI18N
        jButton21.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton21.setFocusable(false);
        jButton21.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton21ActionPerformed(evt);
            }
        });
        panel5.add(jButton21, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, 40, 40));

        jButton22.setBackground(new java.awt.Color(108, 117, 125));
        jButton22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/loading-arrow.png"))); // NOI18N
        jButton22.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton22.setFocusable(false);
        jButton22.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton22ActionPerformed(evt);
            }
        });
        panel5.add(jButton22, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 40, 40));

        jButton23.setBackground(new java.awt.Color(0, 123, 255));
        jButton23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        jButton23.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton23.setFocusable(false);
        jButton23.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton23ActionPerformed(evt);
            }
        });
        panel5.add(jButton23, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, 40, 40));

        GCMISystem.add(panel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        panel4.setBackground(new java.awt.Color(245, 247, 250));
        panel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Id3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Id3.setForeground(new java.awt.Color(51, 51, 51));
        Id3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Id3.setToolTipText("Enter your Id\n");
        Id3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        Id3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                Id3KeyTyped(evt);
            }
        });
        panel4.add(Id3, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 10, 70, 30));

        jTable4.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable4.setForeground(new java.awt.Color(51, 51, 51));
        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "CASE ID", "STUDENT NAME", "TYPE", "DESCRIPTION", "DATE REPORTED", "STATUS", "PRIORITY"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTable4.setGridColor(new java.awt.Color(204, 204, 204));
        jTable4.setRowHeight(25);
        jTable4.setSelectionBackground(new java.awt.Color(21, 101, 192));
        jTable4.setShowGrid(true);
        jTable4.setShowVerticalLines(false);
        jTable4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable4MouseClicked(evt);
            }
        });
        jScrollPane9.setViewportView(jTable4);

        panel4.add(jScrollPane9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 1090, 320));

        textfield3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        textfield3.setToolTipText("Type to search");
        textfield3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        textfield3.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        textfield3.setDragEnabled(true);
        textfield3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textfield3ActionPerformed(evt);
            }
        });
        textfield3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                textfield3KeyReleased(evt);
            }
        });
        panel4.add(textfield3, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 100, 220, 30));

        jLabel91.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel91.setForeground(new java.awt.Color(51, 51, 51));
        jLabel91.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel91.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/paper.png"))); // NOI18N
        jLabel91.setText("Type here to search ");
        panel4.add(jLabel91, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 100, 150, 30));

        jLabel25.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(51, 51, 51));
        jLabel25.setText("Case record list");
        panel4.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, 40));

        delete3.setBackground(new java.awt.Color(220, 53, 69));
        delete3.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        delete3.setForeground(new java.awt.Color(204, 0, 0));
        delete3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/bin.png"))); // NOI18N
        delete3.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        delete3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        delete3.setFocusable(false);
        delete3.setPreferredSize(new java.awt.Dimension(100, 25));
        delete3.setVerifyInputWhenFocusTarget(false);
        delete3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete3ActionPerformed(evt);
            }
        });
        panel4.add(delete3, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 30, 40, 40));

        jButton9.setBackground(new java.awt.Color(23, 162, 184));
        jButton9.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/printer.png"))); // NOI18N
        jButton9.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton9.setFocusable(false);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        panel4.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 30, 40, 40));

        add3.setBackground(new java.awt.Color(40, 167, 69));
        add3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/plus.png"))); // NOI18N
        add3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        add3.setFocusable(false);
        add3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add3ActionPerformed(evt);
            }
        });
        panel4.add(add3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 30, 40, 40));

        update3.setBackground(new java.awt.Color(0, 123, 255));
        update3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        update3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        update3.setFocusable(false);
        update3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                update3ActionPerformed(evt);
            }
        });
        panel4.add(update3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 30, 40, 40));

        jButton27.setBackground(new java.awt.Color(108, 117, 125));
        jButton27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/loading-arrow.png"))); // NOI18N
        jButton27.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton27.setFocusable(false);
        jButton27.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton27ActionPerformed(evt);
            }
        });
        panel4.add(jButton27, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 40, 40));

        GCMISystem.add(panel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        insertStud.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel24.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(51, 51, 51));
        jLabel24.setText("Fullname");
        insertStud.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 60, -1, -1));

        fullname1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        fullname1.setForeground(new java.awt.Color(51, 51, 51));
        fullname1.setToolTipText("Enter your fullname");
        fullname1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        insertStud.add(fullname1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, 320, 30));

        bdate1.setBackground(new java.awt.Color(255, 255, 255));
        bdate1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        bdate1.setAutoscrolls(true);
        bdate1.setCalendar(null);
        bdate1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        insertStud.add(bdate1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 140, 320, 30));

        jLabel69.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel69.setForeground(new java.awt.Color(51, 51, 51));
        jLabel69.setText("Birth Date");
        insertStud.add(jLabel69, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, -1, -1));

        gender2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        gender2.setForeground(new java.awt.Color(51, 51, 51));
        gender2.setMaximumRowCount(2);
        gender2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female", " " }));
        gender2.setSelectedIndex(-1);
        gender2.setToolTipText("Select your gender");
        gender2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        insertStud.add(gender2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 210, 320, 30));

        jLabel72.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel72.setForeground(new java.awt.Color(51, 51, 51));
        jLabel72.setText("Contact");
        insertStud.add(jLabel72, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 250, -1, -1));

        contact2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        contact2.setForeground(new java.awt.Color(51, 51, 51));
        contact2.setToolTipText("Enter your number");
        contact2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        contact2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                contact2KeyTyped(evt);
            }
        });
        insertStud.add(contact2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 270, 320, 30));

        address1.setColumns(20);
        address1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        address1.setForeground(new java.awt.Color(51, 51, 51));
        address1.setRows(2);
        address1.setToolTipText("Enter your address");
        address1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane11.setViewportView(address1);

        insertStud.add(jScrollPane11, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 220, 310, 80));

        jLabel73.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel73.setForeground(new java.awt.Color(51, 51, 51));
        jLabel73.setText("Address");
        insertStud.add(jLabel73, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 200, -1, -1));

        level1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        level1.setForeground(new java.awt.Color(51, 51, 51));
        level1.setMaximumRowCount(4);
        level1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1st yr", "2nd yr", "3rd yr", "4rt yr" }));
        level1.setSelectedIndex(-1);
        level1.setToolTipText("Select your year level");
        level1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        insertStud.add(level1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 150, 310, 30));

        jLabel80.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel80.setForeground(new java.awt.Color(51, 51, 51));
        jLabel80.setText("Year level");
        insertStud.add(jLabel80, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 130, 90, -1));

        course2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        course2.setForeground(new java.awt.Color(51, 51, 51));
        course2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BSIT", "BSBA", "BSED", "BEED", "BS Agriculture", "BS Fisheries", "BS Forestry", "BS Criminology", " ", " " }));
        course2.setSelectedIndex(-1);
        course2.setToolTipText("Select your course");
        course2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        insertStud.add(course2, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 80, 310, 30));

        jLabel81.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel81.setForeground(new java.awt.Color(51, 51, 51));
        jLabel81.setText("Course");
        insertStud.add(jLabel81, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 60, -1, -1));

        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9MouseClicked(evt);
            }
        });
        insertStud.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 50, 30));

        clear.setBackground(new java.awt.Color(108, 117, 125));
        clear.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        clear.setForeground(new java.awt.Color(51, 51, 51));
        clear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/clean.png"))); // NOI18N
        clear.setText("Clear Form");
        clear.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        clear.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clear.setFocusable(false);
        clear.setVerifyInputWhenFocusTarget(false);
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        insertStud.add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 380, 130, 30));

        add.setBackground(new java.awt.Color(40, 167, 69));
        add.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        add.setForeground(new java.awt.Color(255, 255, 255));
        add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/diskette.png"))); // NOI18N
        add.setText("Save Student");
        add.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        add.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        add.setFocusable(false);
        add.setVerifyInputWhenFocusTarget(false);
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        insertStud.add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 380, 140, 30));

        jLabel94.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel94.setForeground(new java.awt.Color(51, 51, 51));
        jLabel94.setText("Gender");
        insertStud.add(jLabel94, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 190, -1, -1));

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/user_3.png"))); // NOI18N
        jLabel1.setText(" ADD STUDENT");
        insertStud.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, -1, 50));

        clear5.setBackground(new java.awt.Color(52, 58, 64));
        clear5.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        clear5.setForeground(new java.awt.Color(255, 255, 255));
        clear5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/close.png"))); // NOI18N
        clear5.setText("Cancel");
        clear5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        clear5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clear5.setFocusable(false);
        clear5.setVerifyInputWhenFocusTarget(false);
        clear5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear5ActionPerformed(evt);
            }
        });
        insertStud.add(clear5, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 380, 130, 30));

        GCMISystem.add(insertStud, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        panel.setBackground(new java.awt.Color(245, 247, 250));
        panel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(21, 101, 192));
        jPanel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.setPreferredSize(new java.awt.Dimension(150, 120));
        jPanel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel4MouseClicked(evt);
            }
        });
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        std_total.setFont(new java.awt.Font("SansSerif", 1, 38)); // NOI18N
        std_total.setForeground(new java.awt.Color(255, 255, 255));
        std_total.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        std_total.setText("90");
        std_total.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel4.add(std_total, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 80));

        jLabel83.setFont(new java.awt.Font("Arial", 2, 14)); // NOI18N
        jLabel83.setForeground(new java.awt.Color(255, 255, 255));
        jLabel83.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel83.setText("Total of Student list");
        jPanel4.add(jLabel83, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 150, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/graduated_1.png"))); // NOI18N
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, -1, -1));

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 51, 51));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("STUDENT");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 0, 230, 40));

        jPanel4.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 230, 40));

        panel.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 80, 230, 170));

        jPanel10.setBackground(new java.awt.Color(21, 101, 192));
        jPanel10.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel10.setPreferredSize(new java.awt.Dimension(150, 120));
        jPanel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel10MouseClicked(evt);
            }
        });
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        case_total.setFont(new java.awt.Font("SansSerif", 1, 38)); // NOI18N
        case_total.setForeground(new java.awt.Color(255, 255, 255));
        case_total.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        case_total.setText("90");
        case_total.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel10.add(case_total, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 130, 80));

        jLabel86.setFont(new java.awt.Font("Arial", 2, 14)); // NOI18N
        jLabel86.setForeground(new java.awt.Color(255, 255, 255));
        jLabel86.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel86.setText("Total of counselor list");
        jPanel10.add(jLabel86, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 150, 30));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/operator.png"))); // NOI18N
        jPanel10.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 20, -1, -1));

        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(51, 51, 51));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("COUNSELOR");
        jPanel5.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 0, 220, 40));

        jPanel10.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 230, 40));

        panel.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 80, 220, 170));

        jPanel12.setBackground(new java.awt.Color(21, 101, 192));
        jPanel12.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel12MouseClicked(evt);
            }
        });
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        acc_total.setFont(new java.awt.Font("SansSerif", 1, 38)); // NOI18N
        acc_total.setForeground(new java.awt.Color(255, 255, 255));
        acc_total.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        acc_total.setText("90");
        acc_total.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel12.add(acc_total, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 130, 80));

        jLabel87.setFont(new java.awt.Font("Arial", 2, 14)); // NOI18N
        jLabel87.setForeground(new java.awt.Color(255, 255, 255));
        jLabel87.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel87.setText("Total of Account list");
        jPanel12.add(jLabel87, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 150, 30));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/account_1.png"))); // NOI18N
        jPanel12.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 20, -1, -1));

        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(51, 51, 51));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("ACCOUNT");
        jPanel7.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 0, 220, 40));

        jPanel12.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 230, 40));

        panel.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 80, 220, 170));

        user124.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        user124.setForeground(new java.awt.Color(51, 51, 51));
        user124.setText("Recent account created");
        user124.setToolTipText("Username");
        panel.add(user124, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 260, 280, 40));

        jTable6.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable6.setForeground(new java.awt.Color(51, 51, 51));
        jTable6.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Email", "Mobile number", "Created at"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable6.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTable6.setFocusable(false);
        jTable6.setGridColor(new java.awt.Color(204, 204, 204));
        jTable6.setRowHeight(25);
        jTable6.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jTable6.setSelectionForeground(new java.awt.Color(21, 101, 192));
        jTable6.setShowGrid(true);
        jScrollPane13.setViewportView(jTable6);

        panel.add(jScrollPane13, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 300, 790, 150));

        user123.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        user123.setForeground(new java.awt.Color(51, 51, 51));
        user123.setText("USER");
        user123.setToolTipText("Username");
        panel.add(user123, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 0, 420, 70));

        jLabel22.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(51, 51, 51));
        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/contact-us.png"))); // NOI18N
        jLabel22.setText("Welcome ,");
        panel.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 200, 70));

        GCMISystem.add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        panel3.setBackground(new java.awt.Color(245, 247, 250));
        panel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Id2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Id2.setForeground(new java.awt.Color(51, 51, 51));
        Id2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Id2.setToolTipText("Enter your Id ");
        Id2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        Id2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                Id2KeyTyped(evt);
            }
        });
        panel3.add(Id2, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 10, 50, 30));

        jLabel16.setFont(new java.awt.Font("Arial Black", 1, 20)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(51, 51, 51));
        jLabel16.setText("Counselling session record list");
        panel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, -1, 40));

        jLabel90.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel90.setForeground(new java.awt.Color(51, 51, 51));
        jLabel90.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel90.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/paper.png"))); // NOI18N
        jLabel90.setText("Type here to search");
        panel3.add(jLabel90, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 110, 150, 30));

        textfield2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        textfield2.setToolTipText("Type to search");
        textfield2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        textfield2.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        textfield2.setDragEnabled(true);
        textfield2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                textfield2KeyReleased(evt);
            }
        });
        panel3.add(textfield2, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 110, 240, 30));

        jTable3.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable3.setForeground(new java.awt.Color(51, 51, 51));
        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "SESSION ID", "STUDENT NAME", "COUNSELOR NAME", "SESSION DATE", "SESSION TYPE", "SESSION NOTES"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTable3.setGridColor(new java.awt.Color(204, 204, 204));
        jTable3.setRowHeight(25);
        jTable3.setSelectionBackground(new java.awt.Color(21, 101, 192));
        jTable3.setShowGrid(true);
        jTable3.setShowVerticalLines(false);
        jTable3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable3MouseClicked(evt);
            }
        });
        jScrollPane7.setViewportView(jTable3);

        panel3.add(jScrollPane7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 1110, 310));

        delete2.setBackground(new java.awt.Color(220, 53, 69));
        delete2.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        delete2.setForeground(new java.awt.Color(204, 0, 0));
        delete2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/bin.png"))); // NOI18N
        delete2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        delete2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        delete2.setFocusable(false);
        delete2.setPreferredSize(new java.awt.Dimension(100, 25));
        delete2.setVerifyInputWhenFocusTarget(false);
        delete2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete2ActionPerformed(evt);
            }
        });
        panel3.add(delete2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 30, 40, 40));

        jButton3.setBackground(new java.awt.Color(23, 162, 184));
        jButton3.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/printer.png"))); // NOI18N
        jButton3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.setFocusable(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        panel3.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 30, 40, 40));

        update2.setBackground(new java.awt.Color(0, 123, 255));
        update2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        update2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        update2.setFocusable(false);
        update2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                update2ActionPerformed(evt);
            }
        });
        panel3.add(update2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 30, 40, 40));

        add2.setBackground(new java.awt.Color(40, 167, 69));
        add2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/plus.png"))); // NOI18N
        add2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        add2.setFocusable(false);
        add2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add2ActionPerformed(evt);
            }
        });
        panel3.add(add2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 30, 40, 40));

        jButton26.setBackground(new java.awt.Color(108, 117, 125));
        jButton26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/loading-arrow.png"))); // NOI18N
        jButton26.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton26.setFocusable(false);
        jButton26.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton26ActionPerformed(evt);
            }
        });
        panel3.add(jButton26, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 40, 40));

        GCMISystem.add(panel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        panel2.setBackground(new java.awt.Color(245, 247, 250));
        panel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Id1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Id1.setForeground(new java.awt.Color(51, 51, 51));
        Id1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Id1.setToolTipText("Enter your Id to Search");
        Id1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        Id1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                Id1KeyTyped(evt);
            }
        });
        panel2.add(Id1, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 10, 80, 30));

        delete1.setBackground(new java.awt.Color(220, 53, 69));
        delete1.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        delete1.setForeground(new java.awt.Color(255, 51, 51));
        delete1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/bin.png"))); // NOI18N
        delete1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        delete1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        delete1.setFocusable(false);
        delete1.setPreferredSize(new java.awt.Dimension(100, 25));
        delete1.setVerifyInputWhenFocusTarget(false);
        delete1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete1ActionPerformed(evt);
            }
        });
        panel2.add(delete1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 40, 40, 40));

        jLabel13.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(51, 51, 51));
        jLabel13.setText("Counselor record list");
        panel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, -1, 40));

        jLabel89.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel89.setForeground(new java.awt.Color(51, 51, 51));
        jLabel89.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/paper.png"))); // NOI18N
        jLabel89.setText(" Type here to search");
        jLabel89.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        panel2.add(jLabel89, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 120, 150, 30));

        textfield1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        textfield1.setForeground(new java.awt.Color(51, 51, 51));
        textfield1.setToolTipText("Type to search");
        textfield1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        textfield1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        textfield1.setDragEnabled(true);
        textfield1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                textfield1KeyReleased(evt);
            }
        });
        panel2.add(textfield1, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 120, 270, 30));

        jTable2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jTable2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable2.setForeground(new java.awt.Color(51, 51, 51));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "COUNSELOR ID", "FULLNAME", "QUALIFICATION", "SPECIALICIALIZATION"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTable2.setGridColor(new java.awt.Color(204, 204, 204));
        jTable2.setRowHeight(25);
        jTable2.setSelectionBackground(new java.awt.Color(21, 101, 192));
        jTable2.setShowGrid(true);
        jTable2.setShowVerticalLines(false);
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(jTable2);

        panel2.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 1110, 300));

        jButton1.setBackground(new java.awt.Color(23, 162, 184));
        jButton1.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/printer.png"))); // NOI18N
        jButton1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.setFocusable(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        panel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 40, 40, 40));

        update1.setBackground(new java.awt.Color(0, 123, 255));
        update1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        update1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        update1.setFocusable(false);
        update1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        update1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                update1ActionPerformed(evt);
            }
        });
        panel2.add(update1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, 40, 40));

        add1.setBackground(new java.awt.Color(40, 167, 69));
        add1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/plus.png"))); // NOI18N
        add1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        add1.setFocusable(false);
        add1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add1ActionPerformed(evt);
            }
        });
        panel2.add(add1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, 40, 40));

        jButton5.setBackground(new java.awt.Color(108, 117, 125));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/loading-arrow.png"))); // NOI18N
        jButton5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton5.setFocusable(false);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        panel2.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 40, 40));

        GCMISystem.add(panel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        panel1.setBackground(new java.awt.Color(245, 247, 250));
        panel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(51, 51, 51));
        jLabel10.setText("Student record list");
        panel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, -1, 30));

        jTable1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable1.setForeground(new java.awt.Color(51, 51, 51));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "NAME", "GENDER", "BIRTH DATE", "COURSE", "LEVEL", "CONTACT", "ADDRESS"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTable1.setGridColor(new java.awt.Color(204, 204, 204));
        jTable1.setRowHeight(26);
        jTable1.setSelectionBackground(new java.awt.Color(21, 101, 192));
        jTable1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTable1.setShowGrid(false);
        jTable1.setShowHorizontalLines(true);
        jTable1.setSurrendersFocusOnKeystroke(true);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTable1);

        panel1.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 1100, 290));

        jLabel88.setBackground(new java.awt.Color(255, 153, 51));
        jLabel88.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel88.setForeground(new java.awt.Color(51, 51, 51));
        jLabel88.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel88.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/people.png"))); // NOI18N
        jLabel88.setText("Type here to search ");
        panel1.add(jLabel88, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 120, 150, 30));

        textfield.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        textfield.setForeground(new java.awt.Color(51, 51, 51));
        textfield.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        textfield.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                textfieldKeyReleased(evt);
            }
        });
        panel1.add(textfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 120, 260, 30));

        Id.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Id.setForeground(new java.awt.Color(51, 51, 51));
        Id.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Id.setToolTipText("Enter your Id number to Search");
        Id.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        Id.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                IdKeyTyped(evt);
            }
        });
        panel1.add(Id, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 10, 110, 30));

        jButton2.setBackground(new java.awt.Color(23, 162, 184));
        jButton2.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/printer.png"))); // NOI18N
        jButton2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.setFocusable(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        panel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 40, 40, 40));

        delete.setBackground(new java.awt.Color(220, 53, 59));
        delete.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        delete.setForeground(new java.awt.Color(255, 51, 51));
        delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/bin.png"))); // NOI18N
        delete.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        delete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        delete.setFocusable(false);
        delete.setVerifyInputWhenFocusTarget(false);
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        panel1.add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 40, 40, 40));

        update.setBackground(new java.awt.Color(0, 123, 255));
        update.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        update.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        update.setFocusable(false);
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });
        panel1.add(update, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, 40, 40));

        jButton14.setBackground(new java.awt.Color(40, 167, 69));
        jButton14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/plus.png"))); // NOI18N
        jButton14.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton14.setFocusable(false);
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        panel1.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, 40, 40));

        jButton13.setBackground(new java.awt.Color(108, 117, 125));
        jButton13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/loading-arrow.png"))); // NOI18N
        jButton13.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton13.setFocusable(false);
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        panel1.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 40, 40));

        GCMISystem.add(panel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        addCase.setBackground(new java.awt.Color(245, 247, 250));
        addCase.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel130.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel130.setForeground(new java.awt.Color(51, 51, 51));
        jLabel130.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/to-do-list.png"))); // NOI18N
        jLabel130.setText(" ADD CASE");
        addCase.add(jLabel130, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 0, -1, 60));

        jLabel131.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel131.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel131.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel131MouseClicked(evt);
            }
        });
        addCase.add(jLabel131, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 40, 30));

        jLabel132.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel132.setForeground(new java.awt.Color(51, 51, 51));
        jLabel132.setText("Student name");
        addCase.add(jLabel132, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 90, -1, 30));

        combo5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        combo5.setMaximumRowCount(5000);
        combo5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        addCase.add(combo5, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 120, 290, 30));

        type3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        type3.setForeground(new java.awt.Color(51, 51, 51));
        type3.setMaximumRowCount(3);
        type3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Academic", "Personal", "Career", " " }));
        type3.setSelectedIndex(-1);
        type3.setToolTipText("Select your Type");
        type3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        addCase.add(type3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 120, 290, 30));

        jLabel133.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel133.setForeground(new java.awt.Color(51, 51, 51));
        jLabel133.setText("Case Type");
        addCase.add(jLabel133, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 90, -1, 30));

        jLabel134.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel134.setForeground(new java.awt.Color(51, 51, 51));
        jLabel134.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel134.setText("Case Description");
        addCase.add(jLabel134, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 160, 120, -1));

        desc1.setColumns(20);
        desc1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        desc1.setForeground(new java.awt.Color(51, 51, 51));
        desc1.setRows(2);
        desc1.setToolTipText("Enter your description");
        desc1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane16.setViewportView(desc1);

        addCase.add(jScrollPane16, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, 290, 60));

        jLabel135.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel135.setForeground(new java.awt.Color(51, 51, 51));
        jLabel135.setText("Status");
        addCase.add(jLabel135, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 250, -1, 30));

        sts1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sts1.setForeground(new java.awt.Color(51, 51, 51));
        sts1.setMaximumRowCount(3);
        sts1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Open", "Closed", "Pending", " " }));
        sts1.setSelectedIndex(-1);
        sts1.setToolTipText("Select your Type");
        sts1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        addCase.add(sts1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 280, 290, 30));

        prt1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        prt1.setForeground(new java.awt.Color(51, 51, 51));
        prt1.setMaximumRowCount(3);
        prt1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "High", "Medium", "Low", " " }));
        prt1.setSelectedIndex(-1);
        prt1.setToolTipText("Select your Type");
        prt1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        addCase.add(prt1, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 280, 290, 30));

        jLabel136.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel136.setForeground(new java.awt.Color(51, 51, 51));
        jLabel136.setText("Priority");
        addCase.add(jLabel136, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 250, -1, 30));

        rdate1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153), 2));
        rdate1.setForeground(new java.awt.Color(51, 51, 51));
        rdate1.setDate(null);
        rdate1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        addCase.add(rdate1, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 190, 290, 30));

        jLabel137.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel137.setForeground(new java.awt.Color(51, 51, 51));
        jLabel137.setText("Date reported");
        addCase.add(jLabel137, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 160, -1, 30));

        jButton25.setBackground(new java.awt.Color(52, 58, 64));
        jButton25.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton25.setForeground(new java.awt.Color(255, 255, 255));
        jButton25.setText("Cancel");
        jButton25.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton25.setFocusable(false);
        jButton25.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton25ActionPerformed(evt);
            }
        });
        addCase.add(jButton25, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 360, 160, 30));

        clear3.setBackground(new java.awt.Color(108, 117, 125));
        clear3.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        clear3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/clean.png"))); // NOI18N
        clear3.setText("Clear");
        clear3.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        clear3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clear3.setFocusable(false);
        clear3.setPreferredSize(new java.awt.Dimension(100, 25));
        clear3.setVerifyInputWhenFocusTarget(false);
        clear3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear3ActionPerformed(evt);
            }
        });
        addCase.add(clear3, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 360, 170, 30));

        GHD.setBackground(new java.awt.Color(40, 167, 69));
        GHD.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        GHD.setForeground(new java.awt.Color(255, 255, 255));
        GHD.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/diskette.png"))); // NOI18N
        GHD.setText("Save");
        GHD.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        GHD.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        GHD.setFocusable(false);
        GHD.setPreferredSize(new java.awt.Dimension(100, 25));
        GHD.setVerifyInputWhenFocusTarget(false);
        GHD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GHDActionPerformed(evt);
            }
        });
        addCase.add(GHD, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 360, 170, 30));

        GCMISystem.add(addCase, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        updateCounsel.setBackground(new java.awt.Color(245, 247, 250));
        updateCounsel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel34.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(51, 51, 51));
        jLabel34.setText("Fullname");
        updateCounsel.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 80, -1, -1));

        name.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        name.setForeground(new java.awt.Color(51, 51, 51));
        name.setToolTipText("Enter your name");
        name.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153), 2));
        updateCounsel.add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 100, 370, 30));

        jLabel35.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(51, 51, 51));
        jLabel35.setText("Qualification");
        updateCounsel.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 140, -1, -1));

        quali.setColumns(20);
        quali.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        quali.setForeground(new java.awt.Color(51, 51, 51));
        quali.setRows(2);
        quali.setTabSize(2);
        quali.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane2.setViewportView(quali);

        updateCounsel.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 160, 370, 70));

        jLabel36.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(51, 51, 51));
        jLabel36.setText("Specialization");
        updateCounsel.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 240, -1, -1));

        special.setColumns(20);
        special.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        special.setForeground(new java.awt.Color(51, 51, 51));
        special.setRows(2);
        special.setTabSize(2);
        special.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane5.setViewportView(special);

        updateCounsel.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 260, 370, 70));

        edit.setBackground(new java.awt.Color(0, 123, 255));
        edit.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        edit.setForeground(new java.awt.Color(255, 255, 255));
        edit.setText("Update Record");
        edit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        edit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        edit.setFocusable(false);
        edit.setPreferredSize(new java.awt.Dimension(100, 25));
        edit.setVerifyInputWhenFocusTarget(false);
        edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editActionPerformed(evt);
            }
        });
        updateCounsel.add(edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 400, 160, 30));

        jLabel119.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel119.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel119.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel119MouseClicked(evt);
            }
        });
        updateCounsel.add(jLabel119, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 40, 30));

        jButton8.setBackground(new java.awt.Color(52, 58, 64));
        jButton8.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Cancel");
        jButton8.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        updateCounsel.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 400, 180, 30));

        jLabel120.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel120.setForeground(new java.awt.Color(51, 51, 51));
        jLabel120.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel120.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        jLabel120.setText(" UPDATE COUNSELOR");
        updateCounsel.add(jLabel120, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 0, -1, 50));

        GCMISystem.add(updateCounsel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        updateStud.setBackground(new java.awt.Color(245, 247, 250));
        updateStud.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        fullname.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        fullname.setForeground(new java.awt.Color(51, 51, 51));
        fullname.setToolTipText("Enter your fullname");
        fullname.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateStud.add(fullname, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, 320, 30));

        jLabel20.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(51, 51, 51));
        jLabel20.setText("Fullname");
        updateStud.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 60, -1, -1));

        jLabel31.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(51, 51, 51));
        jLabel31.setText("Birth date");
        updateStud.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, -1, -1));

        bdate.setBackground(new java.awt.Color(255, 255, 255));
        bdate.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        bdate.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        updateStud.add(bdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 140, 320, 30));

        course1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        course1.setForeground(new java.awt.Color(51, 51, 51));
        course1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BSIT", "BSBA", "BSED", "BEED", "BS Agriculture", "BS Fisheries", "BS Forestry", "BS Criminology", " ", " " }));
        course1.setSelectedIndex(-1);
        course1.setToolTipText("Select your course");
        course1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateStud.add(course1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 80, 310, 30));

        jLabel21.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(51, 51, 51));
        jLabel21.setText("Course");
        updateStud.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 60, -1, -1));

        gender.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        gender.setForeground(new java.awt.Color(51, 51, 51));
        gender.setMaximumRowCount(2);
        gender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female", " " }));
        gender.setSelectedIndex(-1);
        gender.setToolTipText("Select your gender");
        gender.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateStud.add(gender, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 210, 320, 30));

        jLabel32.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(51, 51, 51));
        jLabel32.setText("Gender");
        updateStud.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 190, -1, -1));

        jLabel27.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(51, 51, 51));
        jLabel27.setText("Year level");
        updateStud.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 130, 90, -1));

        level.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        level.setForeground(new java.awt.Color(51, 51, 51));
        level.setMaximumRowCount(4);
        level.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1st yr", "2nd yr", "3rd yr", "4rt yr" }));
        level.setSelectedIndex(-1);
        level.setToolTipText("Select your year level");
        level.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateStud.add(level, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 150, 310, 30));

        jLabel28.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(51, 51, 51));
        jLabel28.setText("Contact");
        updateStud.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 250, -1, -1));

        contact.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        contact.setForeground(new java.awt.Color(51, 51, 51));
        contact.setToolTipText("Enter your number");
        contact.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        contact.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                contactKeyTyped(evt);
            }
        });
        updateStud.add(contact, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 270, 320, 30));

        address.setColumns(20);
        address.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        address.setForeground(new java.awt.Color(51, 51, 51));
        address.setRows(2);
        address.setToolTipText("Enter your address");
        address.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane1.setViewportView(address);

        updateStud.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 220, 310, 80));

        jLabel29.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(51, 51, 51));
        jLabel29.setText("Address");
        updateStud.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 200, -1, -1));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        updateStud.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 50, 30));

        sucUpdate.setBackground(new java.awt.Color(0, 123, 255));
        sucUpdate.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        sucUpdate.setForeground(new java.awt.Color(255, 255, 255));
        sucUpdate.setText("Update Record");
        sucUpdate.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        sucUpdate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        sucUpdate.setFocusable(false);
        sucUpdate.setVerifyInputWhenFocusTarget(false);
        sucUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sucUpdateActionPerformed(evt);
            }
        });
        updateStud.add(sucUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 380, 170, 30));

        jLabel11.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(51, 51, 51));
        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        jLabel11.setText(" UPDATE STUDENT");
        updateStud.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 0, -1, 50));

        sucUpdate1.setBackground(new java.awt.Color(52, 58, 64));
        sucUpdate1.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        sucUpdate1.setForeground(new java.awt.Color(255, 255, 255));
        sucUpdate1.setText("Cancel");
        sucUpdate1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        sucUpdate1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        sucUpdate1.setFocusable(false);
        sucUpdate1.setVerifyInputWhenFocusTarget(false);
        sucUpdate1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sucUpdate1ActionPerformed(evt);
            }
        });
        updateStud.add(sucUpdate1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 380, 170, 30));

        GCMISystem.add(updateStud, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        addCounsel.setBackground(new java.awt.Color(245, 247, 250));
        addCounsel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        insert.setBackground(new java.awt.Color(40, 167, 69));
        insert.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        insert.setForeground(new java.awt.Color(255, 255, 255));
        insert.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/diskette.png"))); // NOI18N
        insert.setText("Save");
        insert.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        insert.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        insert.setFocusable(false);
        insert.setPreferredSize(new java.awt.Dimension(100, 25));
        insert.setVerifyInputWhenFocusTarget(false);
        insert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertActionPerformed(evt);
            }
        });
        addCounsel.add(insert, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 390, 120, 30));

        clear1.setBackground(new java.awt.Color(108, 117, 125));
        clear1.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        clear1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/clean.png"))); // NOI18N
        clear1.setText("Clear");
        clear1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        clear1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clear1.setFocusable(false);
        clear1.setPreferredSize(new java.awt.Dimension(100, 25));
        clear1.setVerifyInputWhenFocusTarget(false);
        clear1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear1ActionPerformed(evt);
            }
        });
        addCounsel.add(clear1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 390, 110, 30));

        jLabel47.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(51, 51, 51));
        jLabel47.setText("Fullname");
        addCounsel.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 80, -1, -1));

        name1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        name1.setForeground(new java.awt.Color(51, 51, 51));
        name1.setToolTipText("Enter your name");
        name1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153), 2));
        addCounsel.add(name1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 100, 370, 30));

        jLabel117.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel117.setForeground(new java.awt.Color(51, 51, 51));
        jLabel117.setText("Qualification");
        addCounsel.add(jLabel117, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 150, -1, -1));

        quali1.setEditable(false);
        quali1.setColumns(20);
        quali1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        quali1.setForeground(new java.awt.Color(51, 51, 51));
        quali1.setRows(2);
        quali1.setTabSize(2);
        quali1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane12.setViewportView(quali1);

        addCounsel.add(jScrollPane12, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 170, 370, 70));

        jLabel118.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel118.setForeground(new java.awt.Color(51, 51, 51));
        jLabel118.setText("Specialization");
        addCounsel.add(jLabel118, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 250, -1, -1));

        special1.setColumns(20);
        special1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        special1.setForeground(new java.awt.Color(51, 51, 51));
        special1.setRows(2);
        special1.setTabSize(2);
        special1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane14.setViewportView(special1);

        addCounsel.add(jScrollPane14, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 280, 370, 70));

        jButton4.setBackground(new java.awt.Color(52, 58, 64));
        jButton4.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/close.png"))); // NOI18N
        jButton4.setText("Cancel");
        jButton4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        addCounsel.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 390, 100, 30));

        jLabel7.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/user_3.png"))); // NOI18N
        jLabel7.setText(" ADD COUNSELOR");
        addCounsel.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, -1, 60));

        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel33.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel33MouseClicked(evt);
            }
        });
        addCounsel.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 40, 30));

        GCMISystem.add(addCounsel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        updateCase.setBackground(new java.awt.Color(245, 247, 250));
        updateCase.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        combo2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        combo2.setMaximumRowCount(5000);
        combo2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateCase.add(combo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 120, 290, 30));

        jLabel42.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(51, 51, 51));
        jLabel42.setText("Student name");
        updateCase.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 90, -1, 30));

        jLabel46.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(51, 51, 51));
        jLabel46.setText("Case Type");
        updateCase.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 90, -1, 30));

        type1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        type1.setForeground(new java.awt.Color(51, 51, 51));
        type1.setMaximumRowCount(3);
        type1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Academic", "Personal", "Career", " " }));
        type1.setSelectedIndex(-1);
        type1.setToolTipText("Select your Type");
        type1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateCase.add(type1, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 120, 290, 30));

        jLabel43.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(51, 51, 51));
        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel43.setText("Case Description");
        updateCase.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 160, 120, -1));

        desc.setColumns(20);
        desc.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        desc.setForeground(new java.awt.Color(51, 51, 51));
        desc.setRows(2);
        desc.setToolTipText("Enter your description");
        desc.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane8.setViewportView(desc);

        updateCase.add(jScrollPane8, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, 290, 60));

        jLabel45.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(51, 51, 51));
        jLabel45.setText("Date reported");
        updateCase.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 160, -1, 30));

        rdate.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153), 2));
        rdate.setForeground(new java.awt.Color(51, 51, 51));
        rdate.setDate(null);
        rdate.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        updateCase.add(rdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 190, 290, 30));

        jLabel85.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel85.setForeground(new java.awt.Color(51, 51, 51));
        jLabel85.setText("Status");
        updateCase.add(jLabel85, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 250, -1, 30));

        sts.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sts.setForeground(new java.awt.Color(51, 51, 51));
        sts.setMaximumRowCount(3);
        sts.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Open", "Closed", "Pending", " " }));
        sts.setSelectedIndex(-1);
        sts.setToolTipText("Select your Type");
        sts.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateCase.add(sts, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 280, 290, 30));

        jLabel44.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(51, 51, 51));
        jLabel44.setText("Priority");
        updateCase.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 250, -1, 30));

        prt.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        prt.setForeground(new java.awt.Color(51, 51, 51));
        prt.setMaximumRowCount(3);
        prt.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "High", "Medium", "Low", " " }));
        prt.setSelectedIndex(-1);
        prt.setToolTipText("Select your Type");
        prt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        updateCase.add(prt, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 280, 290, 30));

        dfg.setBackground(new java.awt.Color(0, 123, 255));
        dfg.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        dfg.setForeground(new java.awt.Color(255, 255, 255));
        dfg.setText("Update Record");
        dfg.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        dfg.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dfg.setFocusable(false);
        dfg.setPreferredSize(new java.awt.Dimension(100, 25));
        dfg.setVerifyInputWhenFocusTarget(false);
        dfg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dfgActionPerformed(evt);
            }
        });
        updateCase.add(dfg, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 360, 160, 30));

        jButton7.setBackground(new java.awt.Color(52, 58, 64));
        jButton7.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Cancel");
        jButton7.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton7.setFocusable(false);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        updateCase.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 360, 160, 30));

        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel41.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel41.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel41MouseClicked(evt);
            }
        });
        updateCase.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 40, 30));

        jLabel129.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel129.setForeground(new java.awt.Color(51, 51, 51));
        jLabel129.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/to-do-list.png"))); // NOI18N
        jLabel129.setText(" UPDATE CASE");
        updateCase.add(jLabel129, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 0, -1, 60));

        GCMISystem.add(updateCase, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        updateSession.setBackground(new java.awt.Color(245, 247, 250));
        updateSession.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel38.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(51, 51, 51));
        jLabel38.setText("Student name");
        updateSession.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 90, -1, 30));

        combo.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        combo.setMaximumRowCount(5000);
        combo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        combo.setFocusable(false);
        updateSession.add(combo, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, 280, 30));

        jLabel84.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel84.setForeground(new java.awt.Color(51, 51, 51));
        jLabel84.setText("Counselor name");
        updateSession.add(jLabel84, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 90, -1, 30));

        combo1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        combo1.setMaximumRowCount(5000);
        combo1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        combo1.setFocusable(false);
        updateSession.add(combo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 120, 290, 30));

        jLabel71.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel71.setForeground(new java.awt.Color(51, 51, 51));
        jLabel71.setText("Session date");
        updateSession.add(jLabel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, -1, 30));

        dater.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        dater.setForeground(new java.awt.Color(51, 51, 51));
        dater.setDate(null);
        dater.setFocusable(false);
        dater.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        updateSession.add(dater, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 190, 280, 30));

        jLabel39.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(51, 51, 51));
        jLabel39.setText("Session type");
        updateSession.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 160, -1, 30));

        type.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        type.setForeground(new java.awt.Color(51, 51, 51));
        type.setMaximumRowCount(3);
        type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Academic", "Personal", "Career", " " }));
        type.setSelectedIndex(-1);
        type.setToolTipText("select your type");
        type.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        type.setFocusable(false);
        updateSession.add(type, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 190, 290, 30));

        jLabel40.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(51, 51, 51));
        jLabel40.setText("Session notes");
        updateSession.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 230, -1, 30));

        note.setColumns(20);
        note.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        note.setForeground(new java.awt.Color(51, 51, 51));
        note.setRows(2);
        note.setTabSize(5);
        note.setToolTipText("Enter your notes");
        note.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane6.setViewportView(note);

        updateSession.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 260, 630, 60));

        edit2.setBackground(new java.awt.Color(0, 123, 255));
        edit2.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        edit2.setForeground(new java.awt.Color(255, 255, 255));
        edit2.setText("Update Record");
        edit2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        edit2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        edit2.setFocusable(false);
        edit2.setPreferredSize(new java.awt.Dimension(100, 25));
        edit2.setVerifyInputWhenFocusTarget(false);
        edit2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                edit2ActionPerformed(evt);
            }
        });
        updateSession.add(edit2, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 370, 150, 30));

        jButton6.setBackground(new java.awt.Color(52, 58, 64));
        jButton6.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Cancel");
        jButton6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton6.setFocusable(false);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        updateSession.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 370, 140, 30));

        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel37.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel37MouseClicked(evt);
            }
        });
        updateSession.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 40, 30));

        jLabel121.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel121.setForeground(new java.awt.Color(51, 51, 51));
        jLabel121.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel121.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/edit.png"))); // NOI18N
        jLabel121.setText(" UPDATE COUNSELING SESSION");
        updateSession.add(jLabel121, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 0, -1, 50));

        GCMISystem.add(updateSession, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        addSession.setBackground(new java.awt.Color(245, 247, 250));
        addSession.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel122.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel122.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel122.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel122MouseClicked(evt);
            }
        });
        addSession.add(jLabel122, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 40, 30));

        jLabel123.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel123.setForeground(new java.awt.Color(51, 51, 51));
        jLabel123.setText("Student name");
        addSession.add(jLabel123, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 90, -1, 30));

        combo3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        combo3.setMaximumRowCount(5000);
        combo3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        combo3.setFocusable(false);
        addSession.add(combo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, 280, 30));

        jLabel124.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel124.setForeground(new java.awt.Color(51, 51, 51));
        jLabel124.setText("Session date");
        addSession.add(jLabel124, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, -1, 30));

        dater1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        dater1.setForeground(new java.awt.Color(51, 51, 51));
        dater1.setDate(null);
        dater1.setFocusable(false);
        dater1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        addSession.add(dater1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 190, 280, 30));

        jLabel125.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel125.setForeground(new java.awt.Color(51, 51, 51));
        jLabel125.setText("Session notes");
        addSession.add(jLabel125, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 230, -1, 30));

        note1.setColumns(20);
        note1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        note1.setForeground(new java.awt.Color(51, 51, 51));
        note1.setRows(2);
        note1.setTabSize(5);
        note1.setToolTipText("Enter your notes");
        note1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jScrollPane15.setViewportView(note1);

        addSession.add(jScrollPane15, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 260, 630, 60));

        jButton24.setBackground(new java.awt.Color(52, 58, 64));
        jButton24.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jButton24.setForeground(new java.awt.Color(255, 255, 255));
        jButton24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/close.png"))); // NOI18N
        jButton24.setText("Cancel");
        jButton24.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton24.setFocusable(false);
        jButton24.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton24ActionPerformed(evt);
            }
        });
        addSession.add(jButton24, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 380, 140, 30));

        type2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        type2.setForeground(new java.awt.Color(51, 51, 51));
        type2.setMaximumRowCount(3);
        type2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Academic", "Personal", "Career", " " }));
        type2.setSelectedIndex(-1);
        type2.setToolTipText("select your type");
        type2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        type2.setFocusable(false);
        addSession.add(type2, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 190, 280, 30));

        jLabel126.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel126.setForeground(new java.awt.Color(51, 51, 51));
        jLabel126.setText("Session type");
        addSession.add(jLabel126, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 160, -1, 30));

        combo4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        combo4.setMaximumRowCount(5000);
        combo4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        combo4.setFocusable(false);
        addSession.add(combo4, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 120, 280, 30));

        jLabel127.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel127.setForeground(new java.awt.Color(51, 51, 51));
        jLabel127.setText("Counselor name");
        addSession.add(jLabel127, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 90, -1, 30));

        jLabel128.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel128.setForeground(new java.awt.Color(51, 51, 51));
        jLabel128.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/to-do-list.png"))); // NOI18N
        jLabel128.setText(" ADD COUNSELING SESSION");
        addSession.add(jLabel128, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 0, -1, 50));

        clear2.setBackground(new java.awt.Color(108, 117, 125));
        clear2.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        clear2.setForeground(new java.awt.Color(255, 255, 255));
        clear2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/clean.png"))); // NOI18N
        clear2.setText("Clear");
        clear2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        clear2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clear2.setFocusable(false);
        clear2.setPreferredSize(new java.awt.Dimension(100, 25));
        clear2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear2ActionPerformed(evt);
            }
        });
        addSession.add(clear2, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 380, 140, 30));

        insert2.setBackground(new java.awt.Color(40, 167, 69));
        insert2.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        insert2.setForeground(new java.awt.Color(255, 255, 255));
        insert2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/diskette.png"))); // NOI18N
        insert2.setText("Save");
        insert2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        insert2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        insert2.setFocusable(false);
        insert2.setPreferredSize(new java.awt.Dimension(100, 25));
        insert2.setVerifyInputWhenFocusTarget(false);
        insert2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insert2ActionPerformed(evt);
            }
        });
        addSession.add(insert2, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 380, 160, 30));

        GCMISystem.add(addSession, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        panel6.setBackground(new java.awt.Color(245, 247, 250));
        panel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel60.setFont(new java.awt.Font("Arial Black", 1, 20)); // NOI18N
        jLabel60.setForeground(new java.awt.Color(51, 51, 51));
        jLabel60.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/task-management.png"))); // NOI18N
        jLabel60.setText("CAPSTONE TITLE :");
        panel6.add(jLabel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, -1, 40));

        jLabel53.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel53.setForeground(new java.awt.Color(51, 51, 51));
        jLabel53.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel53.setText("GUIDANCE  MANAGEMENT  SYSTEM");
        panel6.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 50, 340, 40));

        jLabel74.setFont(new java.awt.Font("Arial Black", 1, 20)); // NOI18N
        jLabel74.setForeground(new java.awt.Color(51, 51, 51));
        jLabel74.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/curriculum.png"))); // NOI18N
        jLabel74.setText("COURSE :");
        panel6.add(jLabel74, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 100, -1, -1));

        jLabel54.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(51, 51, 51));
        jLabel54.setText(" BACHELOR SCIENCE IN INFORMATION TECHNOLOGY");
        panel6.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 90, -1, 50));

        jLabel70.setFont(new java.awt.Font("Arial Black", 1, 20)); // NOI18N
        jLabel70.setForeground(new java.awt.Color(51, 51, 51));
        jLabel70.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/target.png"))); // NOI18N
        jLabel70.setText("PURPOSE :");
        panel6.add(jLabel70, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 150, -1, -1));

        jLabel61.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel61.setForeground(new java.awt.Color(51, 51, 51));
        jLabel61.setText("GMS is designed to provide administrators with a secure and efficient way to manage");
        panel6.add(jLabel61, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 150, -1, 30));

        jLabel62.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel62.setForeground(new java.awt.Color(51, 51, 51));
        jLabel62.setText("guidance counselling data.The system allows administrator to perform CRUD operation and print report.");
        panel6.add(jLabel62, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 180, -1, 30));

        jLabel64.setFont(new java.awt.Font("Arial Black", 1, 20)); // NOI18N
        jLabel64.setForeground(new java.awt.Color(51, 51, 51));
        jLabel64.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/requirements.png"))); // NOI18N
        jLabel64.setText("SYSTEM REQUIREMENT :");
        panel6.add(jLabel64, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 250, -1, 40));

        jLabel65.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel65.setForeground(new java.awt.Color(51, 51, 51));
        jLabel65.setText("- Operating System : Windows");
        panel6.add(jLabel65, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 290, -1, 30));

        jLabel68.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel68.setForeground(new java.awt.Color(51, 51, 51));
        jLabel68.setText("- IDE : Apache netbeans 23 ");
        panel6.add(jLabel68, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 320, 250, 30));

        jLabel67.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel67.setForeground(new java.awt.Color(51, 51, 51));
        jLabel67.setText("- Runtime Environment : Java Development Kit (jdk) 23 ");
        panel6.add(jLabel67, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 350, -1, 30));

        jLabel66.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel66.setForeground(new java.awt.Color(51, 51, 51));
        jLabel66.setText("- Database : XAMPP CONTROL PANEL ");
        panel6.add(jLabel66, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 380, -1, -1));

        jLabel55.setFont(new java.awt.Font("Arial Black", 1, 20)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(51, 51, 51));
        jLabel55.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/meeting.png"))); // NOI18N
        jLabel55.setText("DEVELOPERS :");
        panel6.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 250, -1, 40));

        jLabel56.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel56.setForeground(new java.awt.Color(51, 51, 51));
        jLabel56.setText("1. MAHDI A. DIACAT");
        panel6.add(jLabel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 290, 270, 30));

        jLabel57.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(51, 51, 51));
        jLabel57.setText("2. ABDULRAHMAN C. MUSLIM");
        panel6.add(jLabel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 320, 270, 30));

        jLabel58.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(51, 51, 51));
        jLabel58.setText("3. BASRIMA M. ABDULBASHIT");
        panel6.add(jLabel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 350, 270, 30));

        jLabel59.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel59.setForeground(new java.awt.Color(51, 51, 51));
        jLabel59.setText("4. TAHANIE G.  DIDA-AGUN");
        panel6.add(jLabel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 380, 250, -1));

        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/OK.jpg"))); // NOI18N
        jLabel19.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel19.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        panel6.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 260, 200, 140));

        GCMISystem.add(panel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1150, 470));

        getContentPane().add(GCMISystem, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1150, 540));

        loginForm.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel26.setBackground(new java.awt.Color(245, 247, 250));
        jPanel26.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        login.setBackground(new java.awt.Color(255, 255, 255));
        login.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lgn3.setBackground(new java.awt.Color(21, 101, 192));
        lgn3.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        lgn3.setForeground(new java.awt.Color(255, 255, 255));
        lgn3.setText("LOGIN");
        lgn3.setToolTipText("Click to  Login");
        lgn3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        lgn3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lgn3.setFocusable(false);
        lgn3.setVerifyInputWhenFocusTarget(false);
        lgn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lgn3ActionPerformed(evt);
            }
        });
        login.add(lgn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 330, 330, 50));

        showpass1.setBackground(new java.awt.Color(102, 102, 102));
        showpass1.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        showpass1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        showpass1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        showpass1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showpass1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/eye.png"))); // NOI18N
        showpass1.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/icon1/hidden.png"))); // NOI18N
        showpass1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpass1ActionPerformed(evt);
            }
        });
        login.add(showpass1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 210, 30, 40));

        name4.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        name4.setToolTipText("Enter your username");
        name4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        name4.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        name4.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                name4FocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                name4FocusLost(evt);
            }
        });
        name4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                name4KeyTyped(evt);
            }
        });
        login.add(name4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, 290, 40));

        pass1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        pass1.setToolTipText("Enter your Password");
        pass1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        pass1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        pass1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                pass1FocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                pass1FocusLost(evt);
            }
        });
        pass1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pass1MouseEntered(evt);
            }
        });
        pass1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pass1ActionPerformed(evt);
            }
        });
        pass1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                pass1KeyTyped(evt);
            }
        });
        login.add(pass1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 210, 260, 40));

        jLabel106.setFont(new java.awt.Font("Segoe UI Black", 0, 16)); // NOI18N
        jLabel106.setForeground(new java.awt.Color(51, 51, 51));
        jLabel106.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel106.setText("Forgot password?");
        jLabel106.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(51, 51, 51)));
        jLabel106.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel106MouseClicked(evt);
            }
        });
        login.add(jLabel106, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 280, -1, 20));

        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/contact-us (1).png"))); // NOI18N
        jLabel12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        login.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 130, 40, 40));

        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/reset-password (1).png"))); // NOI18N
        jLabel18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        login.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 210, 40, 40));

        jLabel23.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(21, 101, 192));
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("LOGIN YOUR ACCOUNT");
        jLabel23.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        login.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 510, 40));

        jSeparator1.setBackground(new java.awt.Color(21, 101, 192));
        jSeparator1.setForeground(new java.awt.Color(21, 101, 192));
        login.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 490, 20));

        jPanel26.add(login, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 70, 510, 440));

        register.setBackground(new java.awt.Color(255, 255, 255));
        register.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel52.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel52.setForeground(new java.awt.Color(51, 51, 51));
        jLabel52.setText("Confirm password");
        register.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 260, -1, 20));

        jLabel75.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel75.setForeground(new java.awt.Color(51, 51, 51));
        jLabel75.setText("Mobile Number");
        register.add(jLabel75, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 110, -1, 20));

        jLabel76.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel76.setForeground(new java.awt.Color(51, 51, 51));
        jLabel76.setText("Name");
        register.add(jLabel76, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 160, 60, 20));

        gender19.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        gender19.setMaximumRowCount(2);
        gender19.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female", " " }));
        gender19.setSelectedIndex(-1);
        gender19.setToolTipText("Select gender");
        gender19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        gender19.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        gender19.setLightWeightPopupEnabled(false);
        gender19.setRequestFocusEnabled(false);
        register.add(gender19, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 340, 360, 30));

        reg.setBackground(new java.awt.Color(21, 101, 192));
        reg.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        reg.setForeground(new java.awt.Color(255, 255, 255));
        reg.setText("Register");
        reg.setToolTipText("Click to Register Account");
        reg.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        reg.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        reg.setFocusable(false);
        reg.setVerifyInputWhenFocusTarget(false);
        reg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                regActionPerformed(evt);
            }
        });
        register.add(reg, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 390, 360, 40));

        showpass2.setBackground(new java.awt.Color(255, 255, 255));
        showpass2.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        showpass2.setForeground(new java.awt.Color(51, 51, 51));
        showpass2.setText("Show Password");
        showpass2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        showpass2.setFocusable(false);
        showpass2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        showpass2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpass2ActionPerformed(evt);
            }
        });
        register.add(showpass2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 310, -1, 20));

        name19.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        name19.setToolTipText("Enter username");
        name19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        name19.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                name19KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                name19KeyTyped(evt);
            }
        });
        register.add(name19, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, 360, 30));

        pass19.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        pass19.setToolTipText("Enter password");
        pass19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        pass19.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                pass19KeyTyped(evt);
            }
        });
        register.add(pass19, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, 360, 30));

        contact19.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        contact19.setToolTipText("Enter contact number");
        contact19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        contact19.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                contact19KeyTyped(evt);
            }
        });
        register.add(contact19, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, 360, 30));

        cpass19.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cpass19.setToolTipText("Enter password");
        cpass19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        cpass19.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cpass19KeyTyped(evt);
            }
        });
        register.add(cpass19, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 280, 360, 30));

        jLabel102.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel102.setForeground(new java.awt.Color(51, 51, 51));
        jLabel102.setText("Email address");
        register.add(jLabel102, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 60, -1, 20));

        jLabel103.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel103.setForeground(new java.awt.Color(51, 51, 51));
        jLabel103.setText("Gender");
        register.add(jLabel103, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 320, -1, 20));

        jLabel104.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel104.setForeground(new java.awt.Color(51, 51, 51));
        jLabel104.setText("Password");
        register.add(jLabel104, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 210, -1, 20));

        rname.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        rname.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        register.add(rname, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 180, 360, 30));

        jLabel26.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(21, 101, 192));
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("CREATE YOUR ACCOUNT");
        jLabel26.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        register.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 510, 40));

        jSeparator2.setBackground(new java.awt.Color(21, 101, 192));
        jSeparator2.setForeground(new java.awt.Color(21, 101, 192));
        register.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 490, 20));

        jPanel26.add(register, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 70, 510, 440));

        forgot1.setBackground(new java.awt.Color(255, 255, 255));
        forgot1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel30.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(51, 51, 51));
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setText("Search by email instead");
        jLabel30.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel30MouseClicked(evt);
            }
        });
        forgot1.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 390, 300, -1));

        fmobile.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        fmobile.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        fmobile.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                fmobileKeyTyped(evt);
            }
        });
        forgot1.add(fmobile, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 120, 300, 30));

        jButton18.setBackground(new java.awt.Color(21, 101, 192));
        jButton18.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jButton18.setForeground(new java.awt.Color(255, 255, 255));
        jButton18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/reset-password (1).png"))); // NOI18N
        jButton18.setText("Reset password");
        jButton18.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton18.setFocusable(false);
        jButton18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton18ActionPerformed(evt);
            }
        });
        forgot1.add(jButton18, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 340, 300, 40));

        jLabel107.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel107.setForeground(new java.awt.Color(51, 51, 51));
        jLabel107.setText("New password");
        forgot1.add(jLabel107, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 170, -1, -1));

        showpass4.setBackground(new java.awt.Color(255, 255, 255));
        showpass4.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        showpass4.setForeground(new java.awt.Color(51, 51, 51));
        showpass4.setText("Show Password");
        showpass4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        showpass4.setFocusable(false);
        showpass4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        showpass4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpass4ActionPerformed(evt);
            }
        });
        forgot1.add(showpass4, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 300, 140, 20));

        npass.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        npass.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        npass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                npassKeyTyped(evt);
            }
        });
        forgot1.add(npass, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 190, 300, 30));

        jLabel108.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel108.setForeground(new java.awt.Color(51, 51, 51));
        jLabel108.setText("Confirm password");
        forgot1.add(jLabel108, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 240, -1, -1));

        cfpass.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cfpass.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        cfpass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cfpassKeyTyped(evt);
            }
        });
        forgot1.add(cfpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 260, 300, 30));

        jLabel78.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel78.setForeground(new java.awt.Color(51, 51, 51));
        jLabel78.setText("Enter your mobile number");
        forgot1.add(jLabel78, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, -1, -1));

        jLabel63.setBackground(new java.awt.Color(255, 255, 255));
        jLabel63.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel63.setForeground(new java.awt.Color(21, 101, 192));
        jLabel63.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel63.setText("FIND YOUR ACCOUNT");
        jLabel63.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        forgot1.add(jLabel63, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 510, 40));

        jSeparator3.setBackground(new java.awt.Color(21, 101, 192));
        jSeparator3.setForeground(new java.awt.Color(21, 101, 192));
        forgot1.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 490, 20));

        jLabel138.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel138.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel138.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel138MouseClicked(evt);
            }
        });
        forgot1.add(jLabel138, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 50, 30));

        jPanel26.add(forgot1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 70, 510, 440));

        forgot2.setBackground(new java.awt.Color(255, 255, 255));
        forgot2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel97.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel97.setForeground(new java.awt.Color(51, 51, 51));
        jLabel97.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel97.setText("Search by mobile number instead");
        jLabel97.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel97MouseClicked(evt);
            }
        });
        forgot2.add(jLabel97, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 390, 290, -1));

        femail.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        femail.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        femail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                femailKeyTyped(evt);
            }
        });
        forgot2.add(femail, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 120, 300, 30));

        jButton15.setBackground(new java.awt.Color(21, 101, 192));
        jButton15.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jButton15.setForeground(new java.awt.Color(255, 255, 255));
        jButton15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/reset-password (1).png"))); // NOI18N
        jButton15.setText("Reset password");
        jButton15.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton15.setFocusable(false);
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        forgot2.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 340, 300, 40));

        showpass6.setBackground(new java.awt.Color(255, 255, 255));
        showpass6.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        showpass6.setForeground(new java.awt.Color(51, 51, 51));
        showpass6.setText("Show Password");
        showpass6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        showpass6.setFocusable(false);
        showpass6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        showpass6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpass6ActionPerformed(evt);
            }
        });
        forgot2.add(showpass6, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 300, 140, 20));

        npass1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        npass1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        npass1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                npass1KeyTyped(evt);
            }
        });
        forgot2.add(npass1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 190, 300, 30));

        jLabel109.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel109.setForeground(new java.awt.Color(51, 51, 51));
        jLabel109.setText("New password");
        forgot2.add(jLabel109, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 170, -1, -1));

        jLabel110.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel110.setForeground(new java.awt.Color(51, 51, 51));
        jLabel110.setText("Confirm password");
        forgot2.add(jLabel110, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 240, -1, -1));

        cfpass1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cfpass1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        cfpass1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cfpass1KeyTyped(evt);
            }
        });
        forgot2.add(cfpass1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 260, 300, 30));

        jLabel99.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel99.setForeground(new java.awt.Color(51, 51, 51));
        jLabel99.setText("Enter your email address");
        forgot2.add(jLabel99, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, -1, -1));

        jLabel98.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel98.setForeground(new java.awt.Color(21, 101, 192));
        jLabel98.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel98.setText("FIND YOUR ACCOUNT");
        jLabel98.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        forgot2.add(jLabel98, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 510, 40));

        jSeparator4.setBackground(new java.awt.Color(21, 101, 192));
        jSeparator4.setForeground(new java.awt.Color(21, 101, 192));
        forgot2.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 490, 20));

        jLabel139.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel139.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/arrow.png"))); // NOI18N
        jLabel139.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel139MouseClicked(evt);
            }
        });
        forgot2.add(jLabel139, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 50, 30));

        jPanel26.add(forgot2, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 70, 510, 440));

        jPanel3.setBackground(new java.awt.Color(21, 101, 192));
        jPanel3.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/CIT1.png"))); // NOI18N
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, 60));

        jLabel82.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        jLabel82.setForeground(new java.awt.Color(255, 255, 255));
        jLabel82.setText("GMS");
        jPanel3.add(jLabel82, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 0, -1, 60));

        lr.setBackground(new java.awt.Color(0, 51, 153));
        lr.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        lr.setForeground(new java.awt.Color(255, 255, 255));
        lr.setText("LOGIN");
        lr.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        lr.setFocusable(false);
        lr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lrActionPerformed(evt);
            }
        });
        jPanel3.add(lr, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 15, 70, 30));

        rr.setBackground(new java.awt.Color(0, 51, 153));
        rr.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        rr.setForeground(new java.awt.Color(255, 255, 255));
        rr.setText("REGSTER");
        rr.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        rr.setFocusable(false);
        rr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rrActionPerformed(evt);
            }
        });
        jPanel3.add(rr, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 15, 80, 30));

        jButton31.setBackground(new java.awt.Color(255, 255, 255));
        jButton31.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jButton31.setForeground(new java.awt.Color(255, 255, 255));
        jButton31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/close.png"))); // NOI18N
        jButton31.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton31.setFocusable(false);
        jButton31.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton31.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton31ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton31, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 13, 40, 30));

        jPanel26.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1150, 60));

        loginForm.add(jPanel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1150, 540));

        getContentPane().add(loginForm, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1150, 540));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        add.setEnabled(false);
        sucUpdate.setEnabled(true);
        update.setEnabled(true);
        delete.setEnabled(true);
        int r = jTable1.getSelectedRow();
        if (r != -1) {
            String datestr4 = (String) jTable1.getValueAt(r, 3).toString();
            try {
                String id = jTable1.getValueAt(r, 0).toString();
                String fullname1 = jTable1.getValueAt(r, 1).toString();
                String gender1 = jTable1.getValueAt(r, 2).toString();
                Date date7 = new SimpleDateFormat("yyyy-MM-dd").parse(datestr4);
                String course = jTable1.getValueAt(r, 4).toString();
                String level1 = jTable1.getValueAt(r, 5).toString();
                String contact1 = jTable1.getValueAt(r, 6).toString();
                String address1 = jTable1.getValueAt(r, 7).toString();
                Id.setText(id);
                fullname.setText(fullname1);
                gender.setSelectedItem(gender1);
                bdate.setDate(date7);
                course1.setSelectedItem(course);
                level.setSelectedItem(level1);
                contact.setText(contact1);
                address.setText(address1);

            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }

    }//GEN-LAST:event_jTable1MouseClicked

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        if (Id.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID is required!");
        } else {
            try {
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id.getText());
                String sql = "DELETE FROM student WHERE sid = '" + stdId + "' ";
                int a = JOptionPane.showConfirmDialog(null, "Student data Deleted Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    String sql1 = "SELECT COUNT(*) AS 'total' FROM student";
                    rs = stmt.executeQuery(sql1);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        std_total.setText(Integer.toString(total));
                    }
                    tbload();
                    Clearfield();
                    add.setEnabled(true);
                    update.setEnabled(false);
                    delete.setEnabled(false);
                    Id.setText("");
                    fullname.setText("");
                    gender.setSelectedIndex(-1);
                    bdate.setDate(null);
                    course1.setSelectedIndex(-1);
                    level.setSelectedIndex(-1);
                    contact.setText("");
                    address.setText("");
                    jTable1.clearSelection();
                    textfield.setText("");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_deleteActionPerformed

    private void sucUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sucUpdateActionPerformed
        if (Id.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID is required!");
        } else if (fullname.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Fullname is required!");
        } else if (bdate.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Choose birth date!");
        } else if (gender.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (course1.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (level.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (contact.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Contact is required!");
        } else if (address.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Address is required!");
        } else {
            try {
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id.getText());
                String stdname = fullname.getText();
                String stdgender = (String) gender.getSelectedItem();
                SimpleDateFormat df4 = new SimpleDateFormat("yyyy-MM-dd");
                String date5 = df4.format(bdate.getDate());
                String stdcourse = (String) course1.getSelectedItem();
                String stdyearlevel = (String) level.getSelectedItem();
                String stdcontact = contact.getText();
                String stdaddress = address.getText();
                String sql = "UPDATE student SET sname='" + stdname + "', gender='" + stdgender + "', bdate='" + date5 + "', course='" + stdcourse + "', level='" + stdyearlevel + "', contact='" + stdcontact + "', address ='" + stdaddress + "' WHERE sid='" + stdId + "'";
                int a = JOptionPane.showConfirmDialog(null, "Student data updated Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    tbload();
                    jTable1.clearSelection();
                    add.setEnabled(true);
                    update.setEnabled(false);
                    delete.setEnabled(false);
                    textfield.setText("");
                    panel.setVisible(false);
                    panel1.setVisible(true);
                    panel2.setVisible(false);
                    panel3.setVisible(false);
                    panel4.setVisible(false);
                    panel5.setVisible(false);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    bot1.setBackground(new Color(13, 71, 161));
                    bot1.setForeground(Color.white);
                    bot.setBackground(Color.white);
                    bot.setForeground(Color.black);
                    bot2.setBackground(Color.white);
                    bot2.setForeground(Color.black);
                    bot3.setBackground(Color.white);
                    bot3.setForeground(Color.black);
                    bot4.setBackground(Color.white);
                    bot4.setForeground(Color.black);
                    bot5.setBackground(Color.white);
                    bot5.setForeground(Color.black);
                    bot7.setBackground(Color.white);
                    bot7.setForeground(Color.black);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_sucUpdateActionPerformed

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed

        if (fullname1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Fullname is required!");
        } else if (m.isStudentExist(fullname1.getText())) {
            JOptionPane.showMessageDialog(null, "Student already Exist!");
        } else if (bdate1.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Choose birth date!");
        } else if (gender2.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (course2.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (level1.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (contact2.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Contact is required!");
        } else if (address1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Address is required!");
        } else {
            try {
                stmt = conn.createStatement();
                String stdname = fullname1.getText();
                String stdgender = (String) gender2.getSelectedItem();
                SimpleDateFormat df3 = new SimpleDateFormat("yyyy-MM-dd");
                String date5 = df3.format(bdate1.getDate());
                String stdcourse = (String) course2.getSelectedItem();
                String stdyearlevel = (String) level1.getSelectedItem();
                String stdcontact = contact2.getText();
                String stdaddress = address1.getText();

                String sql = "INSERT INTO student(sname,gender,bdate,course,level,contact,address)VALUES('" + stdname + "','" + stdgender + "','" + date5 + "','" + stdcourse + "','" + stdyearlevel + "','" + stdcontact + "','" + stdaddress + "')";
                int k = stmt.executeUpdate(sql);
                if (k == 1) {
                    String sql1 = "SELECT COUNT(*) AS 'total' FROM student";
                    rs = stmt.executeQuery(sql1);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        std_total.setText(Integer.toString(total));
                    }
                    JOptionPane.showMessageDialog(null, "New student data Inserted Successfully.");
                    Clearfield();
                    Id.setText("");
                    fullname1.setText("");
                    gender2.setSelectedIndex(-1);
                    bdate1.setDate(null);
                    course2.setSelectedIndex(-1);
                    level1.setSelectedIndex(-1);
                    contact2.setText("");
                    address1.setText("");
                    jTable1.clearSelection();
                    tbload();
                    textfield.setText("");
                    panel.setVisible(false);
                    panel1.setVisible(true);
                    panel2.setVisible(false);
                    panel3.setVisible(false);
                    panel4.setVisible(false);
                    panel5.setVisible(false);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    bot1.setBackground(new Color(13, 71, 161));
                    bot1.setForeground(Color.white);
                    bot.setBackground(Color.white);
                    bot.setForeground(Color.black);
                    bot2.setBackground(Color.white);
                    bot2.setForeground(Color.black);
                    bot3.setBackground(Color.white);
                    bot3.setForeground(Color.black);
                    bot4.setBackground(Color.white);
                    bot4.setForeground(Color.black);
                    bot5.setBackground(Color.white);
                    bot5.setForeground(Color.black);
                    bot7.setBackground(Color.white);
                    bot7.setForeground(Color.black);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_addActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        // TODO add your handling code here:
        fullname1.setFocusable(true);
        textfield.setText("");
        Id.setText("");
        fullname1.setText("");
        gender2.setSelectedIndex(-1);
        bdate1.setDate(null);
        course2.setSelectedIndex(-1);
        level1.setSelectedIndex(-1);
        contact2.setText("");
        address1.setText("");
        jTable1.clearSelection();
        add.setEnabled(true);
        update.setEnabled(false);
        delete.setEnabled(false);
        tbload();
    }//GEN-LAST:event_clearActionPerformed

    private void contactKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contactKeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_contactKeyTyped

    private void IdKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IdKeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_IdKeyTyped

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseClicked
        // TODO add your handling code here:
        add1.setEnabled(true);
        update1.setEnabled(true);
        delete1.setEnabled(true);
        int r = jTable2.getSelectedRow();
        String id = jTable2.getValueAt(r, 0).toString();
        String name1 = jTable2.getValueAt(r, 1).toString();
        String age1 = jTable2.getValueAt(r, 2).toString();
        String contact1 = jTable2.getValueAt(r, 3).toString();
        Id1.setText(id);
        name.setText(name1);
        quali.setText(age1);
        special.setText(contact1);
    }//GEN-LAST:event_jTable2MouseClicked

    private void clear1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear1ActionPerformed
        // TODO add your handling code here:
        name1.setFocusable(true);
        name1.setText("");
        quali1.setText("");
        special1.setText("");

    }//GEN-LAST:event_clear1ActionPerformed

    private void insertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertActionPerformed
        // TODO add your handling code here:
        if (name.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Fullname is required!");
        } else if (m.isCounselorExist(name.getText())) {
            JOptionPane.showMessageDialog(null, "Counselor already Exist!");
        } else if (quali.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Qualifiacation is required!");
        } else if (special.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Special is required!");
        } else {
            try {
                stmt = conn.createStatement();
                String stdname = name.getText();
                String stdage = quali.getText();
                String stdcontact = special.getText();
                String sql = "INSERT INTO counselor(cname,qualification,specialization)VALUES('" + stdname + "','" + stdage + "','" + stdcontact + "')";

                int k = stmt.executeUpdate(sql);
                if (k == 1) {
                    String sql12 = "SELECT COUNT(*) AS 'total' FROM counselor";
                    rs = stmt.executeQuery(sql12);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        case_total.setText(Integer.toString(total));
                    }
                    JOptionPane.showMessageDialog(null, "New Counselor data Inserted Successfully.");
                    Id1.setText("");
                    name.setText("");
                    quali.setText("");
                    special.setText("");
                    tbload1();
                    add1.setEnabled(true);
                    update1.setEnabled(false);
                    delete1.setEnabled(false);
                    tbload1();
                    textfield1.setText("");
                    panel.setVisible(false);
                    panel1.setVisible(false);
                    panel2.setVisible(true);
                    panel3.setVisible(false);
                    panel4.setVisible(false);
                    panel5.setVisible(false);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    addCounsel.setVisible(false);
                    updateCounsel.setVisible(false);
                    addSession.setVisible(false);
                    updateSession.setVisible(false);
                    addCase.setVisible(false);
                    updateCase.setVisible(false);
                    addAccount.setVisible(false);
                    updateAccount.setVisible(false);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_insertActionPerformed

    private void editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editActionPerformed
        // TODO add your handling code here:
        if (Id1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID is required!");
        } else if (name.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Fullname is required!");
        } else if (quali.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Qualifiacation is required!");
        } else if (special.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Special is required!");
        } else {
            try {
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id1.getText());
                String stdname = name.getText();
                String stdage = quali.getText();
                String stdcontact = special.getText();
                String sql = "UPDATE counselor SET cname='" + stdname + "',qualification='" + stdage + "', specialization='" + stdcontact + "' WHERE cid='" + stdId + "'";
                int a = JOptionPane.showConfirmDialog(null, "Counselor data updated Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    tbload1();
                    add1.setEnabled(true);
                    update1.setEnabled(false);
                    delete1.setEnabled(false);
                    textfield1.setText("");
                    panel.setVisible(false);
                    panel1.setVisible(false);
                    panel2.setVisible(true);
                    panel3.setVisible(false);
                    panel4.setVisible(false);
                    panel5.setVisible(false);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    addCounsel.setVisible(false);
                    updateCounsel.setVisible(false);
                    addSession.setVisible(false);
                    updateSession.setVisible(false);
                    addCase.setVisible(false);
                    updateCase.setVisible(false);
                    addAccount.setVisible(false);
                    updateAccount.setVisible(false);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_editActionPerformed

    private void delete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete1ActionPerformed
        // TODO add your handling code here:
        if (Id1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID is required!");
        } else {
            try {
                // TODO add your handling code here:
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id1.getText());
                String sql = "DELETE FROM counselor WHERE cid = '" + stdId + "' ";

                int a = JOptionPane.showConfirmDialog(null, "Counselor data Deleted Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    String sql12 = "SELECT COUNT(*) AS 'total' FROM counselor";
                    rs = stmt.executeQuery(sql12);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        case_total.setText(Integer.toString(total));
                    }
                    textfield1.setText("");
                    tbload1();
                    add1.setEnabled(true);
                    update1.setEnabled(false);
                    delete1.setEnabled(false);
                    Id1.setText("");
                    name.setText("");
                    quali.setText("");
                    special.setText("");

                    jTable2.clearSelection();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_delete1ActionPerformed

    private void Id1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Id1KeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_Id1KeyTyped

    private void jTable3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable3MouseClicked
        // TODO add your handling code here:
        add2.setEnabled(true);
        update2.setEnabled(true);
        delete2.setEnabled(true);
        int r = jTable3.getSelectedRow();
        if (r != -1) {
            String datestr = (String) jTable3.getValueAt(r, 3);
            try {

                String id = jTable3.getValueAt(r, 0).toString();
                String name9 = jTable3.getValueAt(r, 1).toString();
                String age1 = jTable3.getValueAt(r, 2).toString();
                Date date = new SimpleDateFormat("yyyy-MM-dd").parse(datestr);
                String types = jTable3.getValueAt(r, 4).toString();
                String notes = jTable3.getValueAt(r, 5).toString();

                Id2.setText(id);
                combo.setSelectedItem(name9);
                combo1.setSelectedItem(age1);
                dater.setDate(date);
                type.setSelectedItem(types);
                note.setText(notes);
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_jTable3MouseClicked

    private void delete2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete2ActionPerformed
        // TODO add your handling code here:
        if (Id2.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID is required!");
        } else {
            try {
                // TODO add your handling code here:
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id2.getText());
                String sql = "DELETE FROM session WHERE csid = '" + stdId + "' ";
                int a = JOptionPane.showConfirmDialog(null, "Counseling session data Deleted Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    String sql13 = "SELECT COUNT(*) AS 'total' FROM session";
                    rs = stmt.executeQuery(sql13);

                }
                tbload2();
                Clearfield();
                add2.setEnabled(true);
                update2.setEnabled(false);
                delete2.setEnabled(false);
                textfield2.setText("");
                jTable3.clearSelection();

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_delete2ActionPerformed

    private void edit2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_edit2ActionPerformed
        // TODO add your handling code here:
        if ((combo.getSelectedIndex() == -1) && (combo1.getSelectedIndex() == -1)) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (dater.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Choose session date!");
        } else if (type.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (note.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Note is required!");
        } else {
            try {
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id2.getText());
                String stdname5 = (String) combo.getSelectedItem();
                String couname1 = (String) combo1.getSelectedItem();
                SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
                String date9 = df1.format(dater.getDate());
                String cstype1 = (String) type.getSelectedItem();
                String stdage = note.getText();
                String sql = "UPDATE session SET stdName='" + stdname5 + "',csname='" + couname1 + "',dateCreate='" + date9 + "', cstype='" + cstype1 + "', csnote='" + stdage + "' WHERE csid='" + stdId + "'";
                int a = JOptionPane.showConfirmDialog(null, "Counseling session data updated Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    tbload2();
                    panel.setVisible(false);
                    panel1.setVisible(false);
                    panel2.setVisible(false);
                    panel3.setVisible(true);
                    panel4.setVisible(false);
                    panel5.setVisible(false);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    addCounsel.setVisible(false);
                    updateCounsel.setVisible(false);
                    addSession.setVisible(false);
                    updateSession.setVisible(false);
                    addCase.setVisible(false);
                    updateCase.setVisible(false);
                    addAccount.setVisible(false);
                    updateAccount.setVisible(false);
                    add2.setEnabled(true);
                    update2.setEnabled(false);
                    delete2.setEnabled(false);
                    textfield2.setText("");
                    jTable3.clearSelection();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_edit2ActionPerformed

    private void insert2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insert2ActionPerformed
        // TODO add your handling code here:
        if ((combo.getSelectedIndex() == -1) && (combo1.getSelectedIndex() == -1)) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (dater.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Choose session date!");
        } else if (type.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (note.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Note is required!");
        } else {
            try {
                stmt = conn.createStatement();
                String stdname = (String) combo.getSelectedItem();
                String couname = (String) combo1.getSelectedItem();
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                String date = df.format(dater.getDate());
                String cstype15 = (String) type.getSelectedItem();
                String stdage5 = note.getText();

                String sql = "INSERT INTO session(stdName,csname,dateCreate,cstype,csnote)VALUES('" + stdname + "','" + couname + "','" + date + "','" + cstype15 + "','" + stdage5 + "')";

                int k = stmt.executeUpdate(sql);
                if (k == 1) {
                    String sql13 = "SELECT COUNT(*) AS 'total' FROM session";
                    rs = stmt.executeQuery(sql13);

                    JOptionPane.showMessageDialog(null, "New Coundeling session data Inserted Successfully.");
                    textfield2.setText("");
                    Id2.setText("");
                    combo.setSelectedIndex(-1);
                    combo1.setSelectedIndex(-1);
                    dater.setDate(null);
                    type.setSelectedIndex(-1);
                    note.setText("");
                    tbload2();
                    panel.setVisible(false);
                    panel1.setVisible(false);
                    panel2.setVisible(false);
                    panel3.setVisible(true);
                    panel4.setVisible(false);
                    panel5.setVisible(false);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    addCounsel.setVisible(false);
                    updateCounsel.setVisible(false);
                    addSession.setVisible(false);
                    updateSession.setVisible(false);
                    addCase.setVisible(false);
                    updateCase.setVisible(false);
                    addAccount.setVisible(false);
                    updateAccount.setVisible(false);
                    add2.setEnabled(true);
                    update2.setEnabled(false);
                    delete2.setEnabled(false);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);

            }
        }
    }//GEN-LAST:event_insert2ActionPerformed

    private void clear2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear2ActionPerformed
        // TODO add your handling code here:
        textfield2.setText("");
        combo3.setSelectedIndex(-1);
        combo4.setSelectedIndex(-1);
        dater1.setDate(null);
        type2.setSelectedIndex(-1);
        note1.setText("");

        tbload2();
    }//GEN-LAST:event_clear2ActionPerformed

    private void Id2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Id2KeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_Id2KeyTyped

    private void jTable4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable4MouseClicked
        // TODO add your handling code here:
        add3.setEnabled(true);
        update3.setEnabled(true);
        delete3.setEnabled(true);
        int r = jTable4.getSelectedRow();
        if (r != -1) {
            String datestr4 = (String) jTable4.getValueAt(r, 4);
            try {
                String id = jTable4.getValueAt(r, 0).toString();
                String name11 = jTable4.getValueAt(r, 1).toString();
                String age1 = jTable4.getValueAt(r, 2).toString();
                String desc1 = jTable4.getValueAt(r, 3).toString();
                Date date7 = new SimpleDateFormat("yyyy-MM-dd").parse(datestr4);
                String level1 = jTable4.getValueAt(r, 5).toString();
                String prior = jTable4.getValueAt(r, 6).toString();

                Id3.setText(id);
                combo2.setSelectedItem(name11);
                type1.setSelectedItem(age1);
                desc.setText(desc1);
                rdate.setDate(date7);
                sts.setSelectedItem(level1);
                prt.setSelectedItem(prior);
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_jTable4MouseClicked

    private void delete3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete3ActionPerformed
        // TODO add your handling code here:
        if (Id3.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID is required!");
        } else {
            try {
                // TODO add your handling code here:
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id3.getText());
                String sql = "DELETE FROM cases WHERE caid = '" + stdId + "' ";

                int a = JOptionPane.showConfirmDialog(null, "Cases data Deleted Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    add3.setEnabled(true);
                    update3.setEnabled(false);
                    delete3.setEnabled(false);
                    tbload3();
                    Clearfield();
                    Id3.setText("");
                    combo2.setSelectedIndex(-1);
                    type1.setSelectedIndex(-1);
                    desc.setText("");
                    rdate.setDate(null);
                    sts.setSelectedIndex(-1);
                    prt.setSelectedIndex(-1);
                    textfield3.setText("");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_delete3ActionPerformed

    private void dfgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dfgActionPerformed
        // TODO add your handling code here:
        if (Id3.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID is required!");
        } else if ((combo2.getSelectedIndex() == -1) && (type1.getSelectedIndex() == -1)) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (desc.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Description is required!");
        } else if (rdate.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Choose session date!");
        } else if (sts.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (prt.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else {
            try {
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id3.getText());
                String stdname = (String) combo2.getSelectedItem();
                String cstype1 = (String) type1.getSelectedItem();
                String stdage = desc.getText();
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                String date1 = df.format(rdate.getDate());
                String status = (String) sts.getSelectedItem();
                String priority = (String) prt.getSelectedItem();
                String sql = "UPDATE cases SET caname='" + stdname + "', catype='" + cstype1 + "', cadesc='" + stdage + "',dateReport='" + date1 + "', castatus='" + status + "', capriority='" + priority + "' WHERE caid='" + stdId + "'";
                int a = JOptionPane.showConfirmDialog(null, "Cases data Updated Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    tbload3();
                    textfield3.setText("");
                    add3.setEnabled(true);
                    update3.setEnabled(false);
                    delete3.setEnabled(false);
                    panel.setVisible(false);
                    panel1.setVisible(false);
                    panel2.setVisible(false);
                    panel3.setVisible(false);
                    panel4.setVisible(true);
                    panel5.setVisible(false);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    addCounsel.setVisible(false);
                    updateCounsel.setVisible(false);
                    addSession.setVisible(false);
                    updateSession.setVisible(false);
                    addCase.setVisible(false);
                    updateCase.setVisible(false);
                    addAccount.setVisible(false);
                    updateAccount.setVisible(false);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_dfgActionPerformed

    private void GHDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GHDActionPerformed
        // TODO add your handling code here:
        if ((combo2.getSelectedIndex() == -1) && (type1.getSelectedIndex() == -1)) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (desc.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Description is required!");
        } else if (rdate.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Choose session date!");
        } else if (sts.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (prt.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else {
            try {
                stmt = conn.createStatement();
                String stdname = (String) combo2.getSelectedItem();
                String cstype1 = (String) type1.getSelectedItem();
                String stdage = desc.getText();
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                String date = df.format(rdate.getDate());
                String status = (String) sts.getSelectedItem();
                String priority = (String) prt.getSelectedItem();

                String sql = "INSERT INTO cases(caname,catype,cadesc,dateReport,castatus,capriority)VALUES('" + stdname + "','" + cstype1 + "','" + stdage + "','" + date + "','" + status + "','" + priority + "')";

                int k = stmt.executeUpdate(sql);
                if (k == 1) {
                    String sql15 = "SELECT COUNT(*) AS 'total' FROM cases";
                    rs = stmt.executeQuery(sql15);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        case_total.setText(Integer.toString(total));
                    }
                    JOptionPane.showMessageDialog(null, "New Cases data Inserted Successfully.");
                    tbload3();
                    textfield3.setText("");
                    add3.setEnabled(true);
                    update3.setEnabled(false);
                    delete3.setEnabled(false);
                    Clearfield();

                    panel.setVisible(false);
                    panel1.setVisible(false);
                    panel2.setVisible(false);
                    panel3.setVisible(false);
                    panel4.setVisible(true);
                    panel5.setVisible(false);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    addCounsel.setVisible(false);
                    updateCounsel.setVisible(false);
                    addSession.setVisible(false);
                    updateSession.setVisible(false);
                    addCase.setVisible(false);
                    updateCase.setVisible(false);
                    addAccount.setVisible(false);
                    updateAccount.setVisible(false);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);

            }
        }
    }//GEN-LAST:event_GHDActionPerformed

    private void clear3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear3ActionPerformed
        // TODO add your handling code here:
        textfield3.setText("");
        Id3.setText("");
        combo5.setSelectedIndex(-1);
        type3.setSelectedIndex(-1);
        desc1.setText("");
        rdate1.setDate(null);
        sts1.setSelectedIndex(-1);
        prt1.setSelectedIndex(-1);

        tbload3();
    }//GEN-LAST:event_clear3ActionPerformed

    private void Id3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Id3KeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_Id3KeyTyped

    private void jTable5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable5MouseClicked
        // TODO add your handling code here:
        try {
            jButton21.setEnabled(true);
            jButton23.setEnabled(true);
            delete4.setEnabled(true);
            add4.setEnabled(false);
            int r = jTable5.getSelectedRow();
            String id = jTable5.getValueAt(r, 0).toString();
            String name12 = jTable5.getValueAt(r, 1).toString();
            String ag3 = jTable5.getValueAt(r, 2).toString();
            String age1 = jTable5.getValueAt(r, 3).toString();
            String gender11 = jTable5.getValueAt(r, 4).toString();

            Id4.setText(id);
            name3.setText(name12);
            contact1.setText(ag3);
            name5.setText(age1);
            gender1.setSelectedItem(gender11);

            stmt = conn.createStatement();
            int stdId2 = Integer.parseInt(Id4.getText());
            String sql1253 = "SELECT password FROM account WHERE id = '" + stdId2 + "'";
            rs = stmt.executeQuery(sql1253);
            while (rs.next()) {
                String passw = rs.getString(1);
                pass.setText(passw);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }//GEN-LAST:event_jTable5MouseClicked

    private void delete4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete4ActionPerformed
        // TODO add your handling code here:
        if (Id4.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID is required!");
        } else {
            try {
                // TODO add your handling code here:
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id4.getText());
                String sql = "DELETE FROM account WHERE id = '" + stdId + "' ";
                int a = JOptionPane.showConfirmDialog(null, "Account data Deleted Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    String sql125 = "SELECT COUNT(*) AS 'total' FROM account";
                    rs = stmt.executeQuery(sql125);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        acc_total.setText(Integer.toString(total));
                    }
                }
                tbload4();
                Clearfield();
                jButton21.setEnabled(true);
                jButton23.setEnabled(false);
                delete4.setEnabled(false);
                textfield4.setText("");
                Id4.setText("");
                name3.setText("");
                name5.setText("");
                pass.setText("");
                contact1.setText("");
                gender1.setSelectedIndex(-1);

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_delete4ActionPerformed

    private void update4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_update4ActionPerformed
        // TODO add your handling code here:
        if (name3.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Email address is required!");
        } else if (!(name3.getText().contains("@gmail.com"))) {
            JOptionPane.showMessageDialog(null, "Invalid Email address!");
        } else if (contact1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Mobile number is required!");
        } else if (contact1.getText().length() < 11) {
            JOptionPane.showMessageDialog(null, "Mobile number must be at least 11 digit long");
        } else if (String.valueOf(pass.getPassword()).isEmpty()) {
            JOptionPane.showMessageDialog(null, "Password is required!");
        } else if (name5.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Name is required!");
        } else if (gender1.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (pass.getText().length() < 8) {
            JOptionPane.showMessageDialog(null, "Password must be at least 8 character long");
        } else if (!(String.valueOf(pass.getPassword()).equals(String.valueOf(pass2.getPassword())))) {
            JOptionPane.showMessageDialog(null, " password does not match!");
        } else {
            try {
                stmt = conn.createStatement();
                int stdId = Integer.parseInt(Id4.getText());
                String stdname = name3.getText();
                String stdage = contact1.getText();
                String userPass = String.valueOf(pass.getPassword());
                String std5 = name5.getText();
                String cstype1 = (String) gender1.getSelectedItem();
                String sql = "UPDATE account SET email='" + stdname + "', phone='" + stdage + "', password='" + userPass + "',name='" + std5 + "', gender='" + cstype1 + "' WHERE id='" + stdId + "'";
                int a = JOptionPane.showConfirmDialog(null, "Account data Updated Successfully.", "SELECT", JOptionPane.YES_NO_OPTION);
                if (a == JOptionPane.YES_OPTION) {
                    stmt.executeUpdate(sql);
                    tbload4();
                    pass2.setText("");
                    textfield4.setText("");
                    jButton21.setEnabled(true);
                    jButton23.setEnabled(false);
                    delete4.setEnabled(false);
                    panel.setVisible(false);
                    panel1.setVisible(false);
                    panel2.setVisible(false);
                    panel3.setVisible(false);
                    panel4.setVisible(false);
                    panel5.setVisible(true);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    addCounsel.setVisible(false);
                    updateCounsel.setVisible(false);
                    addSession.setVisible(false);
                    updateSession.setVisible(false);
                    addCase.setVisible(false);
                    updateCase.setVisible(false);
                    addAccount.setVisible(false);
                    updateAccount.setVisible(false);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_update4ActionPerformed

    private void add4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_add4ActionPerformed
        // TODO add your handling code here:
        if (name6.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Email is required!");
        } else if (!(name6.getText().contains("@gmail.com"))) {
            JOptionPane.showMessageDialog(null, "Invalid Email!");
        } else if (m.isUsernameExist(name6.getText())) {
            JOptionPane.showMessageDialog(null, "Email already Exist!");
        } else if (contact3.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Mobile number is required!");
        } else if (contact3.getText().length() < 11) {
            JOptionPane.showMessageDialog(null, "Mobile number must be at least 11 digit long");
        } else if (name7.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Name is required!");
        } else if (gender3.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else if (String.valueOf(pass3.getPassword()).isEmpty()) {
            JOptionPane.showMessageDialog(null, "Password is required!");
        } else if (pass3.getText().length() < 8) {
            JOptionPane.showMessageDialog(null, "Password must be at least 8 character long");
        } else if (!(String.valueOf(pass3.getPassword()).equals(String.valueOf(pass4.getPassword())))) {
            JOptionPane.showMessageDialog(null, " password does not match!");
        } else {
            try {
                stmt = conn.createStatement();
                String stdname = name6.getText();
                String stdage = contact3.getText();
                String pass1 = String.valueOf(pass3.getPassword());
                String std5 = name7.getText();
                String cstype1 = (String) gender3.getSelectedItem();

                String sql = "INSERT INTO account(email,phone,password,name,gender)VALUES('" + stdname + "','" + stdage + "','" + pass1 + "','" + std5 + "','" + cstype1 + "')";

                int k = stmt.executeUpdate(sql);
                if (k == 1) {
                    String sql125 = "SELECT COUNT(*) AS 'total' FROM account";
                    rs = stmt.executeQuery(sql125);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        acc_total.setText(Integer.toString(total));
                    }
                    JOptionPane.showMessageDialog(null, "New Account data Inserted Successfully.");
                    Id4.setText("");
                    name6.setText("");
                    name7.setText("");
                    pass3.setText("");
                    pass4.setText("");
                    contact3.setText("");
                    gender3.setSelectedIndex(-1);
                    tbload4();
                    textfield4.setText("");
                    panel.setVisible(false);
                    panel1.setVisible(false);
                    panel2.setVisible(false);
                    panel3.setVisible(false);
                    panel4.setVisible(false);
                    panel5.setVisible(true);
                    panel6.setVisible(false);
                    updateStud.setVisible(false);
                    insertStud.setVisible(false);
                    addCounsel.setVisible(false);
                    updateCounsel.setVisible(false);
                    addSession.setVisible(false);
                    updateSession.setVisible(false);
                    addCase.setVisible(false);
                    updateCase.setVisible(false);
                    addAccount.setVisible(false);
                    updateAccount.setVisible(false);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);

            }
        }
    }//GEN-LAST:event_add4ActionPerformed

    private void clear4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear4ActionPerformed
        // TODO add your handling code here:
        textfield4.setText("");
        pass4.setText("");
        name6.setText("");
        name7.setText("");
        pass3.setText("");
        contact3.setText("");
        gender3.setSelectedIndex(-1);
        add4.setEnabled(true);
        update4.setEnabled(false);
        delete4.setEnabled(false);
        tbload4();
    }//GEN-LAST:event_clear4ActionPerformed

    private void contact1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contact1KeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_contact1KeyTyped

    private void Id4KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Id4KeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_Id4KeyTyped

    private void jPanel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel12MouseClicked
        // TODO add your handling code here:
        name3.requestFocus();
        name3.setFocusable(true);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(true);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot5.setBackground(new Color(13, 71, 161));
        bot5.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_jPanel12MouseClicked

    private void jPanel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel10MouseClicked
        // TODO add your handling code here:
        name.setFocusable(true);
        name.requestFocus();
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        Clearfield();
        name.requestFocus();
        name.setFocusable(true);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(true);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot2.setBackground(new Color(13, 71, 161));
        bot2.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_jPanel10MouseClicked

    private void jPanel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel4MouseClicked
        // TODO add your handling code here:
        fullname.requestFocus();
        fullname.setFocusable(true);
        panel.setVisible(false);
        panel1.setVisible(true);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot1.setBackground(new Color(13, 71, 161));
        bot1.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_jPanel4MouseClicked

    private void bot5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bot5ActionPerformed
        // TODO add your handling code here:
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        Clearfield();
        name3.requestFocus();
        name3.setFocusable(true);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(true);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot5.setBackground(new Color(13, 71, 161));
        bot5.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_bot5ActionPerformed

    private void bot4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bot4ActionPerformed
        // TODO add your handling code here:
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        Clearfield();
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(true);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot4.setBackground(new Color(13, 71, 161));
        bot4.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_bot4ActionPerformed

    private void bot3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bot3ActionPerformed
        // TODO add your handling code here:
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        Clearfield();
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(true);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot3.setBackground(new Color(13, 71, 161));
        bot3.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_bot3ActionPerformed

    private void bot2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bot2ActionPerformed
        // TODO add your handling code here:
        name.setFocusable(true);
        name.requestFocus();
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        Clearfield();
        name.requestFocus();
        name.setFocusable(true);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(true);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot2.setBackground(new Color(13, 71, 161));
        bot2.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_bot2ActionPerformed

    private void bot1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bot1ActionPerformed
        // TODO add your handling code here:
        fullname.setFocusable(true);
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        Clearfield();
        fullname.requestFocus();
        fullname.setFocusable(true);
        panel.setVisible(false);
        panel1.setVisible(true);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot1.setBackground(new Color(13, 71, 161));
        bot1.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_bot1ActionPerformed

    private void botActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botActionPerformed
        // TODO add your handling code here:
        tbload();
        tbload1();
        tbload2();
        tbload3();
        tbload4();
        Clearfield();
        panel.setVisible(true);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        bot.setBackground(new Color(13, 71, 161));
        bot.setForeground(Color.white);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);


    }//GEN-LAST:event_botActionPerformed

    private void lgn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lgn3ActionPerformed

        if ((name4.getText().isEmpty() && (String.valueOf(pass1.getPassword()).isEmpty()))) {
            JOptionPane.showMessageDialog(null, "Field is required!");
        } else {
            try {
                stmt = conn.createStatement();
                String userEmail = name4.getText();
                String userPass = String.valueOf(pass1.getPassword());

                String sql56 = "SELECT * FROM account WHERE (email='" + userEmail + "' OR phone='" + userEmail + "') && (password = '" + userPass + "')";

                rs = stmt.executeQuery(sql56);
                if (rs.next()) {
                    tbload();
                    tbload1();
                    tbload2();
                    tbload3();
                    tbload4();
                    loginForm.setVisible(false);
                    GCMISystem.setVisible(true);
                    user123.setText("" + name4.getText() + "");
                    name4.setText("");
                    pass1.setText("");

                    String sql1 = "SELECT COUNT(*) AS 'total' FROM student";
                    rs = stmt.executeQuery(sql1);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        std_total.setText(Integer.toString(total));
                    }
                    String sql15 = "SELECT COUNT(*) AS 'total' FROM counselor";
                    rs = stmt.executeQuery(sql15);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        case_total.setText(Integer.toString(total));
                    }
                    String sql125 = "SELECT COUNT(*) AS 'total' FROM account";
                    rs = stmt.executeQuery(sql125);
                    while (rs.next()) {
                        int total = rs.getInt(1);
                        acc_total.setText(Integer.toString(total));
                    }
                    JOptionPane.showMessageDialog(null, "Login Succesfully.");
                } else {
                    JOptionPane.showMessageDialog(null, "Login failed!");
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }
    }//GEN-LAST:event_lgn3ActionPerformed

    private void showpass1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpass1ActionPerformed
        // TODO add your handling code here:

        if (showpass1.isSelected()) {
            pass1.setEchoChar((char) 0);
        } else {
            pass1.setEchoChar('*');
        }
    }//GEN-LAST:event_showpass1ActionPerformed

    private void regActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regActionPerformed
        // TODO add your handling code here:
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        function m = new function();
        if (name19.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Email is required!");
        } else if (!(name19.getText().contains("@gmail.com"))) {
            JOptionPane.showMessageDialog(null, "Invalid Email!");
        } else if (m.isUsernameExist(name19.getText())) {
            JOptionPane.showMessageDialog(null, "Email already Exist!");
        } else if (String.valueOf(pass19.getPassword()).isEmpty() || String.valueOf(cpass19.getPassword()).isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all password fields");
        } else if (pass19.getText().length() < 8) {
            JOptionPane.showMessageDialog(null, "Password must be at least 8 character long");
        } else if (!(String.valueOf(pass19.getPassword()).equals(String.valueOf(cpass19.getPassword())))) {
            JOptionPane.showMessageDialog(null, " password does not match!");
        } else if (contact19.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Mobile number is required!");
        } else if (contact19.getText().length() < 11) {
            JOptionPane.showMessageDialog(null, "Mobile number must be at least 11 digit long");
        } else if (gender19.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Selection is required!");
        } else {
            try {
                conn = Connections.connection();
                stmt = conn.createStatement();
                String email = name19.getText();
                String pass11 = String.valueOf(pass19.getPassword());
                String cpass11 = String.valueOf(cpass19.getPassword());
                String stdage = contact19.getText();
                String stdrname = rname.getText();
                String cstype1 = (String) gender19.getSelectedItem();

                String sql78 = "INSERT INTO account(email,password,phone,name,gender)VALUES('" + email + "','" + pass11 + "','" + stdage + "','" + stdrname + "','" + cstype1 + "')";

                int k = stmt.executeUpdate(sql78);
                if (k == 1) {
                    JOptionPane.showMessageDialog(null, "You are now Registered Successfully.");

                    name4.setFocusable(true);
                    login.setVisible(true);
                    register.setVisible(false);
                    name19.setText("");
                    pass19.setText("");
                    contact19.setText("");
                    gender19.setSelectedIndex(-1);
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }

        }
    }//GEN-LAST:event_regActionPerformed

    private void showpass2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpass2ActionPerformed
        // TODO add your handling code here:
        if (showpass2.isSelected()) {
            pass19.setEchoChar((char) 0);
            cpass19.setEchoChar((char) 0);
        } else {
            pass19.setEchoChar('*');
            cpass19.setEchoChar('*');
        }
    }//GEN-LAST:event_showpass2ActionPerformed

    private void contact19KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contact19KeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_contact19KeyTyped

    private void textfieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_textfieldKeyReleased
        // TODO add your handling code here:
        function m = new function();
        jTable1.setModel(new DefaultTableModel(null, new Object[]{"ID", "NAME", "GENDER", "BIRTH DATE", "COURSE", "YEAR LEVEL", "CONTACT", "ADDRESS"}));
        m.searchData(jTable1, textfield.getText());
    }//GEN-LAST:event_textfieldKeyReleased

    private void textfield1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_textfield1KeyReleased
        // TODO add your handling code here:
        function m = new function();
        jTable2.setModel(new DefaultTableModel(null, new Object[]{"COUNSELOR ID", "NAME", "QUALIFICATION", "SPECIALIZATION"}));
        m.searchData1(jTable2, textfield1.getText());
    }//GEN-LAST:event_textfield1KeyReleased

    private void textfield2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_textfield2KeyReleased
        // TODO add your handling code here:
        function m = new function();
        jTable3.setModel(new DefaultTableModel(null, new Object[]{"SESSION ID", "STUDENT NAME", "COUNSELOR NAME", "DATE", "TYPE", "NOTE"}));
        m.searchData2(jTable3, textfield2.getText());
    }//GEN-LAST:event_textfield2KeyReleased

    private void textfield3KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_textfield3KeyReleased
        // TODO add your handling code here:
        function m = new function();
        jTable4.setModel(new DefaultTableModel(null, new Object[]{"CASE ID", "STUDENT NAME", "TYPE", "DESCRIPTION", "DATE", "STATUS", "PRIORITY"}));
        m.searchData3(jTable4, textfield3.getText());
    }//GEN-LAST:event_textfield3KeyReleased

    private void textfield4KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_textfield4KeyReleased
        // TODO add your handling code here:
        function m = new function();
        jTable5.setModel(new DefaultTableModel(null, new Object[]{"ID", "EMAIL", "MOBILE NO.", "NAME", "GENDER"}));
        m.searchData4(jTable5, textfield4.getText());
    }//GEN-LAST:event_textfield4KeyReleased

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
// TODO add your handling code here:
            MessageFormat header = new MessageFormat("Counselor list report Print");
            MessageFormat footer = new MessageFormat("Page {0,number,integer}");

            jTable2.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException ex) {
            System.err.format("Cannot print %3%n", ex.getMessage());
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        try {
            MessageFormat header = new MessageFormat("Student list report Print");
            MessageFormat footer = new MessageFormat("Page {0,number,integer}");

            jTable1.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException ex) {
            System.err.format("Cannot print %3%n", ex.getMessage());
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        try {
            MessageFormat header = new MessageFormat("Counselling Session list report Print");
            MessageFormat footer = new MessageFormat("Page {0,number,integer}");

            jTable3.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException ex) {
            System.err.format("Cannot print %3%n", ex.getMessage());
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        try {
            MessageFormat header = new MessageFormat("Cases list report Print");
            MessageFormat footer = new MessageFormat("Page {0,number,integer}");

            jTable4.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException ex) {
            System.err.format("Cannot print %3%n", ex.getMessage());
        }
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // TODO add your handling code here:
        try {
            MessageFormat header = new MessageFormat("Accounts list report Print");
            MessageFormat footer = new MessageFormat("Page {0,number,integer}");

            jTable5.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException ex) {
            System.err.format("Cannot print %3%n", ex.getMessage());
        }
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jLabel97MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel97MouseClicked
        // TODO add your handling code here:
        forgot1.setVisible(true);
        forgot2.setVisible(false);
        login.setVisible(false);
        register.setVisible(false);
        femail.setText("");
        npass1.setText("");
        cfpass1.setText("");
    }//GEN-LAST:event_jLabel97MouseClicked

    private void jLabel30MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel30MouseClicked
        // TODO add your handling code here:
        forgot1.setVisible(false);
        forgot2.setVisible(true);
        login.setVisible(false);
        register.setVisible(false);
        fmobile.setText("");
        npass.setText("");
        cfpass.setText("");
    }//GEN-LAST:event_jLabel30MouseClicked

    private void jLabel106MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel106MouseClicked
        // TODO add your handling code here:
        forgot1.setVisible(true);
        forgot2.setVisible(false);
        login.setVisible(false);
        register.setVisible(false);
    }//GEN-LAST:event_jLabel106MouseClicked

    private void jButton18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton18ActionPerformed
        // TODO add your handling code here:
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        if (fmobile.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter your mobile number.");
        } else if (fmobile.getText().length() < 11) {
            JOptionPane.showMessageDialog(null, "Mobile number must be at least 11 digit long");
        } else if (String.valueOf(npass.getPassword()).isEmpty() || String.valueOf(cfpass.getPassword()).isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all password fields");
        } else if (npass.getText().length() < 8) {
            JOptionPane.showMessageDialog(null, "Password must be at least 8 character long");
        } else if (!(String.valueOf(npass.getPassword()).equals(String.valueOf(cfpass.getPassword())))) {
            JOptionPane.showMessageDialog(null, " password does not match!");
        } else {
            try {
                conn = Connections.connection();
                stmt = conn.createStatement();

                String userEmail17 = fmobile.getText();
                String newPass = String.valueOf(npass.getPassword());
                String sql78 = "SELECT id FROM account WHERE  phone='" + userEmail17 + "'";
                rs = stmt.executeQuery(sql78);
                if (rs.next()) {
                    int userId = rs.getInt("id");
                    String sql45 = "update account set password ='" + newPass + "' where id='" + userId + "'";
                    stmt.executeUpdate(sql45);
                    JOptionPane.showMessageDialog(null, " password reset successfully.");
                    forgot1.setVisible(false);
                    forgot2.setVisible(false);
                    login.setVisible(true);
                    register.setVisible(false);
                    fmobile.setText("");
                    npass.setText("");
                    cfpass.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Mobile number is invalid. Please check and try again!");
                    fmobile.setText("");
                    npass.setText("");
                    cfpass.setText("");
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);

            }
        }

    }//GEN-LAST:event_jButton18ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
        // TODO add your handling code here:
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        if (femail.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter your email address.");
        } else if (!(femail.getText().contains("@gmail.com"))) {
            JOptionPane.showMessageDialog(null, "Invalid Email!");
        } else if (String.valueOf(npass1.getPassword()).isEmpty() || String.valueOf(cfpass1.getPassword()).isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all password fields");
        } else if (npass1.getText().length() < 8) {
            JOptionPane.showMessageDialog(null, "Password must be at least 8 character long");
        } else if (!(String.valueOf(npass1.getPassword()).equals(String.valueOf(cfpass1.getPassword())))) {
            JOptionPane.showMessageDialog(null, " password does not match!");
        } else {
            try {
                conn = Connections.connection();
                stmt = conn.createStatement();
                String userEmail19 = femail.getText();
                String newPass1 = String.valueOf(npass1.getPassword());
                String sql45 = "SELECT id FROM account WHERE  email='" + userEmail19 + "'";
                rs = stmt.executeQuery(sql45);
                if (rs.next()) {
                    int userId3 = rs.getInt("id");
                    String sql455 = "update account set password ='" + newPass1 + "' where id='" + userId3 + "'";
                    stmt.executeUpdate(sql455);
                    JOptionPane.showMessageDialog(null, " password reset successfully.");
                    forgot1.setVisible(false);
                    forgot2.setVisible(false);
                    login.setVisible(true);
                    register.setVisible(false);
                    femail.setText("");
                    npass1.setText("");
                    cfpass1.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Email address is invalid. Please check and try again!");
                    femail.setText("");
                    npass1.setText("");
                    cfpass1.setText("");
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);

            }
        }
    }//GEN-LAST:event_jButton15ActionPerformed

    private void showpass4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpass4ActionPerformed
        // TODO add your handling code here:
        if (showpass4.isSelected()) {
            npass.setEchoChar((char) 0);
            cfpass.setEchoChar((char) 0);
        } else {
            npass.setEchoChar('*');
            cfpass.setEchoChar('*');
        }

    }//GEN-LAST:event_showpass4ActionPerformed

    private void fmobileKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_fmobileKeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_fmobileKeyTyped

    private void showpassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpassActionPerformed
        // TODO add your handling code here:
        if (showpass.isSelected()) {
            pass.setEchoChar((char) 0);
        } else {
            pass.setEchoChar('*');
        }
    }//GEN-LAST:event_showpassActionPerformed

    private void showpass6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpass6ActionPerformed
        // TODO add your handling code here:
        if (showpass6.isSelected()) {
            npass1.setEchoChar((char) 0);
            cfpass1.setEchoChar((char) 0);
        } else {
            npass1.setEchoChar('*');
            cfpass1.setEchoChar('*');
        }
    }//GEN-LAST:event_showpass6ActionPerformed

    private void name4FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_name4FocusGained
        // TODO add your handling code here:
        if (name4.getText().equals("Enter mobile number or email")) {

            name4.setText("");
        }
    }//GEN-LAST:event_name4FocusGained

    private void name4FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_name4FocusLost
        // TODO add your handling code here:
        if (name4.getText().equals("")) {

            name4.setText("Enter mobile number or email");
        }
    }//GEN-LAST:event_name4FocusLost

    private void pass1FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_pass1FocusGained
        // TODO add your handling code here:

        if (pass1.getText().equals("Enter password")) {
            pass1.setText("");

            pass1.setEchoChar('*');
        }


    }//GEN-LAST:event_pass1FocusGained

    private void pass1FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_pass1FocusLost
        // TODO add your handling code here:

        if (pass1.getText().equals("")) {
            pass1.setText("Enter password");

            pass1.setEchoChar((char) 0);
        }
    }//GEN-LAST:event_pass1FocusLost

    private void name19KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_name19KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_name19KeyPressed

    private void name19KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_name19KeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_name19KeyTyped

    private void pass19KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pass19KeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_pass19KeyTyped

    private void cpass19KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cpass19KeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_cpass19KeyTyped

    private void femailKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_femailKeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_femailKeyTyped

    private void npass1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_npass1KeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_npass1KeyTyped

    private void cfpass1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cfpass1KeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_cfpass1KeyTyped

    private void npassKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_npassKeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_npassKeyTyped

    private void cfpassKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cfpassKeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_cfpassKeyTyped

    private void pass1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pass1KeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_pass1KeyTyped

    private void name4KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_name4KeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_name4KeyTyped

    private void name3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_name3KeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_name3KeyTyped

    private void passKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_passKeyTyped
        // TODO add your handling code here:
        if (evt.getKeyChar() == ' ') {
            evt.consume();
        }
    }//GEN-LAST:event_passKeyTyped

    private void bot6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bot6ActionPerformed
        // TODO add your handling code here:
        int a = JOptionPane.showConfirmDialog(null, "Are You Sure, You Want To Log Out?", "SELECT", JOptionPane.YES_NO_OPTION);
        if (a == JOptionPane.YES_OPTION) {
            bot6.setBackground(new Color(13, 71, 161));
            bot6.setForeground(Color.white);
            bot.setBackground(Color.white);
            bot.setForeground(Color.black);
            bot1.setBackground(Color.white);
            bot1.setForeground(Color.black);
            bot2.setBackground(Color.white);
            bot2.setForeground(Color.black);
            bot3.setBackground(Color.white);
            bot3.setForeground(Color.black);
            bot4.setBackground(Color.white);
            bot4.setForeground(Color.black);
            bot5.setBackground(Color.white);
            bot5.setForeground(Color.black);
            bot7.setBackground(Color.white);
            bot7.setForeground(Color.black);

            loginForm.setVisible(true);
            forgot1.setVisible(false);
            forgot2.setVisible(false);
            login.setVisible(true);
            register.setVisible(false);
            GCMISystem.setVisible(false);
            name4.requestFocus();
            name4.setFocusable(true);
        }
    }//GEN-LAST:event_bot6ActionPerformed

    private void bot7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bot7ActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(true);
        bot7.setBackground(new Color(13, 71, 161));
        bot7.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot1.setBackground(Color.white);
        bot1.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
    }//GEN-LAST:event_bot7ActionPerformed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        // TODO add your handling code here:
        jTable1.clearSelection();
        add.setEnabled(true);
        update.setEnabled(false);
        delete.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(true);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        bot1.setBackground(new Color(13, 71, 161));
        bot1.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        // TODO add your handling code here:
        add.setEnabled(true);
        update.setEnabled(false);
        delete.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(true);
        Id.setText("");
        fullname.setText("");
        gender.setSelectedIndex(-1);
        bdate.setDate(null);
        course1.setSelectedIndex(-1);
        level.setSelectedIndex(-1);
        contact.setText("");
        address.setText("");
        jTable1.clearSelection();

    }//GEN-LAST:event_jButton14ActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(true);
        insertStud.setVisible(false);
    }//GEN-LAST:event_updateActionPerformed

    private void contact2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contact2KeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_contact2KeyTyped

    private void jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseClicked
        // TODO add your handling code here:
        jTable1.clearSelection();
        add.setEnabled(true);
        update.setEnabled(false);
        delete.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(true);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        bot1.setBackground(new Color(13, 71, 161));
        bot1.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);

    }//GEN-LAST:event_jLabel9MouseClicked

    private void sucUpdate1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sucUpdate1ActionPerformed
        // TODO add your handling code here:
        jTable1.clearSelection();
        add.setEnabled(true);
        update.setEnabled(false);
        delete.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(true);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        bot1.setBackground(new Color(13, 71, 161));
        bot1.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_sucUpdate1ActionPerformed

    private void clear5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear5ActionPerformed
        // TODO add your handling code here:
        jTable1.clearSelection();
        add.setEnabled(true);
        update.setEnabled(false);
        delete.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(true);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        bot1.setBackground(new Color(13, 71, 161));
        bot1.setForeground(Color.white);
        bot.setBackground(Color.white);
        bot.setForeground(Color.black);
        bot2.setBackground(Color.white);
        bot2.setForeground(Color.black);
        bot3.setBackground(Color.white);
        bot3.setForeground(Color.black);
        bot4.setBackground(Color.white);
        bot4.setForeground(Color.black);
        bot5.setBackground(Color.white);
        bot5.setForeground(Color.black);
        bot7.setBackground(Color.white);
        bot7.setForeground(Color.black);
    }//GEN-LAST:event_clear5ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        // TODO add your handling code here:
        jTable1.clearSelection();
        jButton14.setEnabled(true);
        update.setEnabled(false);
        delete.setEnabled(false);
        Id.setText("");
        textfield.setText("");

    }//GEN-LAST:event_jButton13ActionPerformed

    private void pass2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pass2KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_pass2KeyTyped

    private void showpass3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpass3ActionPerformed
        // TODO add your handling code here:
        if (showpass3.isSelected()) {
            pass2.setEchoChar((char) 0);
        } else {
            pass2.setEchoChar('*');
        }
    }//GEN-LAST:event_showpass3ActionPerformed

    private void name6KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_name6KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_name6KeyTyped

    private void pass3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pass3KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_pass3KeyTyped

    private void showpass5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpass5ActionPerformed
        // TODO add your handling code here:
        if (showpass5.isSelected()) {
            pass3.setEchoChar((char) 0);
        } else {
            pass3.setEchoChar('*');
        }
    }//GEN-LAST:event_showpass5ActionPerformed

    private void pass4KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pass4KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_pass4KeyTyped

    private void showpass7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpass7ActionPerformed
        // TODO add your handling code here:
        if (showpass7.isSelected()) {
            pass4.setEchoChar((char) 0);
        } else {
            pass4.setEchoChar('*');
        }
    }//GEN-LAST:event_showpass7ActionPerformed

    private void contact3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contact3KeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
    }//GEN-LAST:event_contact3KeyTyped

    private void jButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton17ActionPerformed
        // TODO add your handling code here:
        jButton21.setEnabled(true);
        jButton23.setEnabled(false);
        delete4.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(true);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jButton17ActionPerformed

    private void jButton20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton20ActionPerformed
        // TODO add your handling code here:
        pass2.setText("");
        jButton21.setEnabled(true);
        jButton23.setEnabled(false);
        delete4.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(true);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jButton20ActionPerformed

    private void jButton21ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton21ActionPerformed
        // TODO add your handling code here:
        add4.setEnabled(true);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(true);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jButton21ActionPerformed

    private void jButton23ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton23ActionPerformed
        // TODO add your handling code here:
        update4.setEnabled(true);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(true);
    }//GEN-LAST:event_jButton23ActionPerformed

    private void jButton22ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton22ActionPerformed
        // TODO add your handling code here:
        jTable5.clearSelection();
        Id4.setText("");
        textfield4.setText("");
        jButton21.setEnabled(true);
        jButton23.setEnabled(false);
        delete4.setEnabled(false);
    }//GEN-LAST:event_jButton22ActionPerformed

    private void jLabel115MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel115MouseClicked
        // TODO add your handling code here:
        jButton21.setEnabled(true);
        jButton23.setEnabled(false);
        delete4.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(true);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jLabel115MouseClicked

    private void jLabel116MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel116MouseClicked
        // TODO add your handling code here:
        jButton21.setEnabled(true);
        jButton23.setEnabled(false);
        delete4.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(true);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jLabel116MouseClicked

    private void jLabel119MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel119MouseClicked
        // TODO add your handling code here:
        add1.setEnabled(true);
        update1.setEnabled(false);
        delete1.setEnabled(false);
        textfield1.setText("");
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(true);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jLabel119MouseClicked

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        add1.setEnabled(true);
        update1.setEnabled(false);
        delete1.setEnabled(false);
        textfield1.setText("");
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(true);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jLabel33MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel33MouseClicked
        // TODO add your handling code here:
        add1.setEnabled(true);
        update1.setEnabled(false);
        delete1.setEnabled(false);
        textfield1.setText("");
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(true);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jLabel33MouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        add1.setEnabled(true);
        update1.setEnabled(false);
        delete1.setEnabled(false);
        textfield1.setText("");
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(true);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        add1.setEnabled(true);
        update1.setEnabled(false);
        delete1.setEnabled(false);
        textfield1.setText("");
        jTable2.clearSelection();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void add1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_add1ActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(true);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_add1ActionPerformed

    private void update1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_update1ActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(true);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_update1ActionPerformed

    private void jButton24ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton24ActionPerformed
        // TODO add your handling code here:
        add2.setEnabled(true);
        update2.setEnabled(false);
        delete2.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(true);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jButton24ActionPerformed

    private void jLabel122MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel122MouseClicked
        // TODO add your handling code here:
        add2.setEnabled(true);
        update2.setEnabled(false);
        delete2.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(true);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jLabel122MouseClicked

    private void jButton26ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton26ActionPerformed
        // TODO add your handling code here:
        add2.setEnabled(true);
        update2.setEnabled(false);
        delete2.setEnabled(false);
        textfield2.setText("");
        jTable3.clearSelection();
    }//GEN-LAST:event_jButton26ActionPerformed

    private void add2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_add2ActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(true);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_add2ActionPerformed

    private void update2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_update2ActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(true);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_update2ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(true);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        add2.setEnabled(true);
        update2.setEnabled(false);
        delete2.setEnabled(false);
        textfield2.setText("");
        jTable3.clearSelection();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jLabel37MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel37MouseClicked
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(true);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
        add2.setEnabled(true);
        update2.setEnabled(false);
        delete2.setEnabled(false);
        textfield2.setText("");
        jTable3.clearSelection();
    }//GEN-LAST:event_jLabel37MouseClicked

    private void jButton27ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton27ActionPerformed
        // TODO add your handling code here:
        add3.setEnabled(true);
        update3.setEnabled(false);
        delete3.setEnabled(false);
        textfield3.setText("");
        jTable4.clearSelection();
    }//GEN-LAST:event_jButton27ActionPerformed

    private void textfield3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textfield3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textfield3ActionPerformed

    private void jButton25ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton25ActionPerformed
        // TODO add your handling code here:
        add3.setEnabled(true);
        update3.setEnabled(false);
        delete3.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(true);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jButton25ActionPerformed

    private void jLabel131MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel131MouseClicked
        // TODO add your handling code here:
        add3.setEnabled(true);
        update3.setEnabled(false);
        delete3.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(true);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jLabel131MouseClicked

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        add3.setEnabled(true);
        update3.setEnabled(false);
        delete3.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(true);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jLabel41MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel41MouseClicked
        // TODO add your handling code here:
        add3.setEnabled(true);
        update3.setEnabled(false);
        delete3.setEnabled(false);
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(true);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_jLabel41MouseClicked

    private void add3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_add3ActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(true);
        updateCase.setVisible(false);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_add3ActionPerformed

    private void update3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_update3ActionPerformed
        // TODO add your handling code here:
        panel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);
        panel3.setVisible(false);
        panel4.setVisible(false);
        panel5.setVisible(false);
        panel6.setVisible(false);
        updateStud.setVisible(false);
        insertStud.setVisible(false);
        addCounsel.setVisible(false);
        updateCounsel.setVisible(false);
        addSession.setVisible(false);
        updateSession.setVisible(false);
        addCase.setVisible(false);
        updateCase.setVisible(true);
        addAccount.setVisible(false);
        updateAccount.setVisible(false);
    }//GEN-LAST:event_update3ActionPerformed

    private void pass1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pass1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pass1ActionPerformed

    private void pass1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pass1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_pass1MouseEntered

    private void rrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rrActionPerformed
        // TODO add your handling code here:
        rr.setBackground(new Color(220, 53, 69));
        rr.setForeground(Color.white);
        lr.setBackground(new Color(13, 71, 161));
        lr.setForeground(Color.white);
        name19.requestFocus();
        name19.setFocusable(true);
        forgot1.setVisible(false);
        forgot2.setVisible(false);
        login.setVisible(false);
        register.setVisible(true);
        gender19.setSelectedIndex(-1);
        name4.setText("");
        pass1.setText("");
    }//GEN-LAST:event_rrActionPerformed

    private void lrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lrActionPerformed
        // TODO add your handling code here:
        lr.setBackground(new Color(220, 53, 69));
        lr.setForeground(Color.white);
        rr.setBackground(new Color(13, 71, 161));
        rr.setForeground(Color.white);
        name4.requestFocus();
        name4.setFocusable(true);
        login.setVisible(true);
        register.setVisible(false);
        forgot1.setVisible(false);
        forgot2.setVisible(false);
        name19.setText("");
        rname.setText("");
        pass19.setText("");
        cpass19.setText("");
        contact19.setText("");
        gender19.setSelectedIndex(-1);
    }//GEN-LAST:event_lrActionPerformed

    private void jButton31ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton31ActionPerformed
        // TODO add your handling code here:
        int a = JOptionPane.showConfirmDialog(null, "Are You Sure, You Want To Quit?", "SELECT", JOptionPane.YES_NO_OPTION);
        if (a == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_jButton31ActionPerformed

    private void jLabel138MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel138MouseClicked
        // TODO add your handling code here:
        forgot1.setVisible(false);
        forgot2.setVisible(false);
        login.setVisible(true);
        register.setVisible(false);
        fmobile.setText("");
        npass.setText("");
        cfpass.setText("");
    }//GEN-LAST:event_jLabel138MouseClicked

    private void jLabel139MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel139MouseClicked
        // TODO add your handling code here:
        forgot1.setVisible(false);
        forgot2.setVisible(false);
        login.setVisible(true);
        register.setVisible(false);
        femail.setText("");
        npass1.setText("");
        cfpass1.setText("");
    }//GEN-LAST:event_jLabel139MouseClicked

    
    public void main(String args[]) {

    new main123().setVisible(true);
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel GCMISystem;
    private javax.swing.JButton GHD;
    private javax.swing.JTextField Id;
    private javax.swing.JTextField Id1;
    private javax.swing.JTextField Id2;
    private javax.swing.JTextField Id3;
    private javax.swing.JTextField Id4;
    private javax.swing.JLabel acc_total;
    private javax.swing.JButton add;
    private javax.swing.JButton add1;
    private javax.swing.JButton add2;
    private javax.swing.JButton add3;
    private javax.swing.JButton add4;
    private javax.swing.JPanel addAccount;
    private javax.swing.JPanel addCase;
    private javax.swing.JPanel addCounsel;
    private javax.swing.JPanel addSession;
    private javax.swing.JTextArea address;
    private javax.swing.JTextArea address1;
    private de.wannawork.jcalendar.JCalendarComboBox bdate;
    private de.wannawork.jcalendar.JCalendarComboBox bdate1;
    private javax.swing.JButton bot;
    private javax.swing.JButton bot1;
    private javax.swing.JButton bot2;
    private javax.swing.JButton bot3;
    private javax.swing.JButton bot4;
    private javax.swing.JButton bot5;
    private javax.swing.JButton bot6;
    private javax.swing.JButton bot7;
    private javax.swing.JLabel case_total;
    private javax.swing.JPasswordField cfpass;
    private javax.swing.JPasswordField cfpass1;
    private javax.swing.JButton clear;
    private javax.swing.JButton clear1;
    private javax.swing.JButton clear2;
    private javax.swing.JButton clear3;
    private javax.swing.JButton clear4;
    private javax.swing.JButton clear5;
    private javax.swing.JComboBox<String> combo;
    private javax.swing.JComboBox<String> combo1;
    private javax.swing.JComboBox<String> combo2;
    private javax.swing.JComboBox<String> combo3;
    private javax.swing.JComboBox<String> combo4;
    private javax.swing.JComboBox<String> combo5;
    private javax.swing.JTextField contact;
    private javax.swing.JTextField contact1;
    private javax.swing.JTextField contact19;
    private javax.swing.JTextField contact2;
    private javax.swing.JTextField contact3;
    private javax.swing.JComboBox<String> course1;
    private javax.swing.JComboBox<String> course2;
    private javax.swing.JPasswordField cpass19;
    private de.wannawork.jcalendar.JCalendarComboBox dater;
    private de.wannawork.jcalendar.JCalendarComboBox dater1;
    private javax.swing.JButton delete;
    private javax.swing.JButton delete1;
    private javax.swing.JButton delete2;
    private javax.swing.JButton delete3;
    private javax.swing.JButton delete4;
    private javax.swing.JTextArea desc;
    private javax.swing.JTextArea desc1;
    private javax.swing.JButton dfg;
    private javax.swing.JButton edit;
    private javax.swing.JButton edit2;
    private javax.swing.JTextField femail;
    private javax.swing.JTextField fmobile;
    private javax.swing.JPanel forgot1;
    private javax.swing.JPanel forgot2;
    private javax.swing.JTextField fullname;
    private javax.swing.JTextField fullname1;
    private javax.swing.JComboBox<String> gender;
    private javax.swing.JComboBox<String> gender1;
    private javax.swing.JComboBox<String> gender19;
    private javax.swing.JComboBox<String> gender2;
    private javax.swing.JComboBox<String> gender3;
    private javax.swing.JButton insert;
    private javax.swing.JButton insert2;
    private javax.swing.JPanel insertStud;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton17;
    private javax.swing.JButton jButton18;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton20;
    private javax.swing.JButton jButton21;
    private javax.swing.JButton jButton22;
    private javax.swing.JButton jButton23;
    private javax.swing.JButton jButton24;
    private javax.swing.JButton jButton25;
    private javax.swing.JButton jButton26;
    private javax.swing.JButton jButton27;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton31;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel100;
    private javax.swing.JLabel jLabel101;
    private javax.swing.JLabel jLabel102;
    private javax.swing.JLabel jLabel103;
    private javax.swing.JLabel jLabel104;
    private javax.swing.JLabel jLabel105;
    private javax.swing.JLabel jLabel106;
    private javax.swing.JLabel jLabel107;
    private javax.swing.JLabel jLabel108;
    private javax.swing.JLabel jLabel109;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel110;
    private javax.swing.JLabel jLabel111;
    private javax.swing.JLabel jLabel112;
    private javax.swing.JLabel jLabel113;
    private javax.swing.JLabel jLabel114;
    private javax.swing.JLabel jLabel115;
    private javax.swing.JLabel jLabel116;
    private javax.swing.JLabel jLabel117;
    private javax.swing.JLabel jLabel118;
    private javax.swing.JLabel jLabel119;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel120;
    private javax.swing.JLabel jLabel121;
    private javax.swing.JLabel jLabel122;
    private javax.swing.JLabel jLabel123;
    private javax.swing.JLabel jLabel124;
    private javax.swing.JLabel jLabel125;
    private javax.swing.JLabel jLabel126;
    private javax.swing.JLabel jLabel127;
    private javax.swing.JLabel jLabel128;
    private javax.swing.JLabel jLabel129;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel130;
    private javax.swing.JLabel jLabel131;
    private javax.swing.JLabel jLabel132;
    private javax.swing.JLabel jLabel133;
    private javax.swing.JLabel jLabel134;
    private javax.swing.JLabel jLabel135;
    private javax.swing.JLabel jLabel136;
    private javax.swing.JLabel jLabel137;
    private javax.swing.JLabel jLabel138;
    private javax.swing.JLabel jLabel139;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel80;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel86;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel88;
    private javax.swing.JLabel jLabel89;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel90;
    private javax.swing.JLabel jLabel91;
    private javax.swing.JLabel jLabel92;
    private javax.swing.JLabel jLabel93;
    private javax.swing.JLabel jLabel94;
    private javax.swing.JLabel jLabel95;
    private javax.swing.JLabel jLabel96;
    private javax.swing.JLabel jLabel97;
    private javax.swing.JLabel jLabel98;
    private javax.swing.JLabel jLabel99;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JScrollPane jScrollPane16;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable4;
    private javax.swing.JTable jTable5;
    private javax.swing.JTable jTable6;
    private javax.swing.JComboBox<String> level;
    private javax.swing.JComboBox<String> level1;
    private javax.swing.JButton lgn3;
    private javax.swing.JPanel login;
    private javax.swing.JPanel loginForm;
    private javax.swing.JButton lr;
    private javax.swing.JTextField name;
    private javax.swing.JTextField name1;
    private javax.swing.JTextField name19;
    private javax.swing.JTextField name3;
    private javax.swing.JTextField name4;
    private javax.swing.JTextField name5;
    private javax.swing.JTextField name6;
    private javax.swing.JTextField name7;
    private javax.swing.JTextArea note;
    private javax.swing.JTextArea note1;
    private javax.swing.JPasswordField npass;
    private javax.swing.JPasswordField npass1;
    private javax.swing.JPanel panel;
    private javax.swing.JPanel panel1;
    private javax.swing.JPanel panel2;
    private javax.swing.JPanel panel3;
    private javax.swing.JPanel panel4;
    private javax.swing.JPanel panel5;
    private javax.swing.JPanel panel6;
    private javax.swing.JPasswordField pass;
    private javax.swing.JPasswordField pass1;
    private javax.swing.JPasswordField pass19;
    private javax.swing.JPasswordField pass2;
    private javax.swing.JPasswordField pass3;
    private javax.swing.JPasswordField pass4;
    private javax.swing.JComboBox<String> prt;
    private javax.swing.JComboBox<String> prt1;
    private javax.swing.JTextArea quali;
    private javax.swing.JTextArea quali1;
    private de.wannawork.jcalendar.JCalendarComboBox rdate;
    private de.wannawork.jcalendar.JCalendarComboBox rdate1;
    private javax.swing.JButton reg;
    private javax.swing.JPanel register;
    private javax.swing.JTextField rname;
    private javax.swing.JButton rr;
    private javax.swing.JCheckBox showpass;
    private javax.swing.JCheckBox showpass1;
    private javax.swing.JCheckBox showpass2;
    private javax.swing.JCheckBox showpass3;
    private javax.swing.JCheckBox showpass4;
    private javax.swing.JCheckBox showpass5;
    private javax.swing.JCheckBox showpass6;
    private javax.swing.JCheckBox showpass7;
    private javax.swing.JTextArea special;
    private javax.swing.JTextArea special1;
    private javax.swing.JLabel std_total;
    private javax.swing.JComboBox<String> sts;
    private javax.swing.JComboBox<String> sts1;
    private javax.swing.JButton sucUpdate;
    private javax.swing.JButton sucUpdate1;
    private javax.swing.JPanel taskBar;
    private javax.swing.JTextField textfield;
    private javax.swing.JTextField textfield1;
    private javax.swing.JTextField textfield2;
    private javax.swing.JTextField textfield3;
    private javax.swing.JTextField textfield4;
    private javax.swing.JComboBox<String> type;
    private javax.swing.JComboBox<String> type1;
    private javax.swing.JComboBox<String> type2;
    private javax.swing.JComboBox<String> type3;
    private javax.swing.JButton update;
    private javax.swing.JButton update1;
    private javax.swing.JButton update2;
    private javax.swing.JButton update3;
    private javax.swing.JButton update4;
    private javax.swing.JPanel updateAccount;
    private javax.swing.JPanel updateCase;
    private javax.swing.JPanel updateCounsel;
    private javax.swing.JPanel updateSession;
    private javax.swing.JPanel updateStud;
    public static javax.swing.JLabel user123;
    public static javax.swing.JLabel user124;
    // End of variables declaration//GEN-END:variables

    
