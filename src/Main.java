import javax.sql.DataSource;
import java.sql.*;

public class Main {


    public static void main(String[] args) {
        DataSource dataSource = DataSourceUtil.createDataSource();
        System.out.println("Start");

        try(Connection conn = dataSource.getConnection();
            Statement stmt = conn.createStatement();
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Drzava WHERE IDDrzava = ?");
            CallableStatement cs = conn.prepareCall("{CALL DohvatiDrzavu(?.?)}")){

            int rowsAffected = 0;
            System.out.println("Baza OK");

            try (ResultSet rs = stmt.executeQuery("SELECT * FROM Drzava")) {
                while (rs.next()) {
                    System.out.println(rs.getString("Naziv"));
                }
            }

            rowsAffected = stmt.executeUpdate("UPDATE Drzava SET Naziv = 'Croatia' WHERE IDDrzava = 1");
            System.out.printf("Ažurirano %s redaka!\n", rowsAffected);

            pstmt.setInt(1, 1);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getString("Naziv"));
                }
            }

            cs.setInt(1, 1);
            cs.registerOutParameter(2, Types.NVARCHAR);
            cs.execute();

            System.out.println("Ispis Callable Stetmenta:");
            System.out.println(cs.getString(2));


        } catch(SQLException e){
            System.err.println("Baza Error!");
            e.printStackTrace();
        }

    }
}