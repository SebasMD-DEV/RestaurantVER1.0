package reportes;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

import java.sql.Connection;
import java.sql.DriverManager;

public class GenerarFactura {

    public static void main(String[] args) {

        try {
            // 1) Conexión SQLite
            String url = "jdbc:sqlite:C:/Users/bre/3D Objects/gestion.db";
            Connection con = DriverManager.getConnection(url);

            // 2) Ruta del .jasper (NO .jrxml)
            String jasper = "src/reportes/factura.jasper";

            // 3) Llenar reporte (SIN parámetros)
            JasperPrint jp = JasperFillManager.fillReport(
                    jasper,
                    null,
                    con
            );

            // 4) Mostrar factura
            JasperViewer.viewReport(jp, false);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
