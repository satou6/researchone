import java.sql.Connection;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import researchone.InformeControlado;


public class Main {
    public static void main(String[] args) {
        try (Connection conn = ConexionBD.obtenerConexion()) {
            ControlDAO dao = new ControlDAO(conn);

            List<InformeControlado> informes = new ArrayList<>();
            informes.add(new InformeControlado(1, Date.valueOf(LocalDate.now()), "Informe Técnico", "Aprobado"));
            informes.add(new InformeControlado(2, Date.valueOf(LocalDate.now()), "Informe Financiero", "Aprobado"));

            dao.insertarControlConInformes(1, Date.valueOf(LocalDate.now()), 1001, informes.size(), "Control inicial", informes);

            System.out.println("Insercion exitosa.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
