import java.sql.*;

public class SimulacionConcurrente {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/banco2?useSSL=false&serverTimezone=UTC";
        String user = "javauser";
        String password = "12345";

        try {
            // Crear dos conexiones para simular concurrencia
            Connection conn1 = DriverManager.getConnection(url, user, password);
            Connection conn2 = DriverManager.getConnection(url, user, password);

            // Desactivar autocommit
            conn1.setAutoCommit(false);
            conn2.setAutoCommit(false);

            // Configurar aislamiento de transacciones
            conn1.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);
            conn2.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);

            // Transacción 1: descontar 100 de Alice
            Statement stmt1 = conn1.createStatement();
            stmt1.executeUpdate("UPDATE cuentas SET saldo = saldo - 100 WHERE id = 1");
            System.out.println("Transacción 1: Alice paga 100 (pendiente commit)");

            // Transacción 2: leer saldo de Alice mientras Transacción 1 no ha hecho commit
            Statement stmt2 = conn2.createStatement();
            ResultSet rs = stmt2.executeQuery("SELECT saldo FROM cuentas WHERE id = 1");
            if (rs.next()) {
                System.out.println("Transacción 2: saldo de Alice = " + rs.getDouble("saldo"));
            }

            // Commit y rollback
            conn1.commit();  // commit de transacción 1
            conn2.rollback(); // rollback de transacción 2
            System.out.println("Transacción 1 commit realizada, Transacción 2 rollback realizada");

            // Cerrar conexiones
            conn1.close();
            conn2.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
