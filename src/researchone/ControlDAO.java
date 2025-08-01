import com.microsoft.sqlserver.jdbc.SQLServerDataTable;
import java.sql.*;
import java.util.List;
import researchone.InformeControlado;


public class ControlDAO {
    private Connection conn;

    public ControlDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertarControlConInformes(int numeroControl, Date fechaControl, int codigoProyecto,
                                          int cantidadInformes, String observacionesControl, List<InformeControlado> informes) throws SQLException {

        String sql = "{call spInsertarControlYInformes(?, ?, ?, ?, ?, ?)}";

        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, numeroControl);
            cstmt.setDate(2, fechaControl);
            cstmt.setInt(3, codigoProyecto);
            cstmt.setInt(4, cantidadInformes);
            cstmt.setString(5, observacionesControl);

            SQLServerDataTable table = new SQLServerDataTable();
            table.addColumnMetadata("NumeroInforme", java.sql.Types.INTEGER);
            table.addColumnMetadata("Fecha", java.sql.Types.DATE);
            table.addColumnMetadata("Observaciones", java.sql.Types.NVARCHAR);
            table.addColumnMetadata("Estado", java.sql.Types.NVARCHAR);

            for (InformeControlado inf : informes) {
                table.addRow(inf.getNumeroInforme(), inf.getFecha(), inf.getObservaciones(), inf.getEstado());
            }

            cstmt.setObject(6, table);

            cstmt.execute();
        }
    }
}
