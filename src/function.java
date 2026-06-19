
import com.mysql.jdbc.PreparedStatement;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
public class function {
    private static final String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).{8,}";
    public void searchData(JTable table, String Search) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps;
        try {
            conn = Connections.connection();
            ps = (PreparedStatement) conn.prepareStatement("SELECT * FROM student WHERE CONCAT (sid, sname, gender, bdate, course,level, contact, address)LIKE ?");
            ps.setString(1, "%" + Search + "%");
            rs = ps.executeQuery();

            DefaultTableModel dt = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[8];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                row[6] = rs.getString(7);
                row[7] = rs.getString(8);
                dt.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    public void searchData1(JTable table, String Search) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps;
        try {
            conn = Connections.connection();
            ps = (PreparedStatement) conn.prepareStatement("SELECT * FROM counselor WHERE CONCAT (cid, cname, qualification, specialization)LIKE ?");
            ps.setString(1, "%" + Search + "%");
            rs = ps.executeQuery();

            DefaultTableModel dt = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[4];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                dt.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public void searchData2(JTable table, String Search) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps;
        try {
            conn = Connections.connection();
            ps = (PreparedStatement) conn.prepareStatement("SELECT * FROM session WHERE CONCAT (csid,stdName, csname,dateCreate, cstype, csnote)LIKE ?");
            ps.setString(1, "%" + Search + "%");
            rs = ps.executeQuery();

            DefaultTableModel dt = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[6];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                dt.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    public void searchData3(JTable table, String Search) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps;
        try {
            conn = Connections.connection();
            ps = (PreparedStatement) conn.prepareStatement("SELECT * FROM cases WHERE CONCAT (caid, caname, catype, cadesc,dateReport,  castatus, capriority)LIKE ?");
            ps.setString(1, "%" + Search + "%");
            rs = ps.executeQuery();

            DefaultTableModel dt = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[7];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                row[6] = rs.getString(7);
                dt.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    public void searchData4(JTable table, String Search) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps;
        try {
            conn = Connections.connection();
            ps = (PreparedStatement) conn.prepareStatement("SELECT * FROM account WHERE CONCAT (id, email, phone,name, gender)LIKE ?");
            ps.setString(1, "%" + Search + "%");
            rs = ps.executeQuery();

            DefaultTableModel dt = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[6];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);            
                dt.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    public static boolean isStudentExist(String student) {
        boolean exist = false;
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps;
        try {
            conn = Connections.connection();
            ps = (PreparedStatement) conn.prepareStatement("SELECT * FROM student WHERE sname=? ");
            ps.setString(1, student);
            rs = ps.executeQuery();
            if(rs.next()){
                exist = true;
            }
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
        return exist;
    }
    public static boolean isCounselorExist(String counselor) {
        boolean exist = false;
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps;
        try {
            conn = Connections.connection();
            ps = (PreparedStatement) conn.prepareStatement("SELECT * FROM counselor WHERE cname=? ");
            ps.setString(1, counselor);
            rs = ps.executeQuery();
            if(rs.next()){
                exist = true;
            }
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
        return exist;
    }
    public static boolean isUsernameExist(String email) {
        boolean exist = false;
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps;
        try {
            conn = Connections.connection();
            ps = (PreparedStatement) conn.prepareStatement("SELECT * FROM account WHERE email=?");
            ps.setString(1, email);
            rs = ps.executeQuery();
            if(rs.next()){
                exist = true;
            }
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
        return exist;
    }
   
}
