package servlets;

import classes.JDBC;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EksperimenServlet", urlPatterns = {"/EksperimenServlet"})
public class EksperimenServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        boolean ubah = "upd".equals(request.getParameter("m"));
        int id = 0;
        String nama = request.getParameter("nama_model");
        String algoritma = request.getParameter("algoritma");
        double akurasi;

        try {
            if (ubah) {
                id = Integer.parseInt(request.getParameter("id"));
            }
            akurasi = Double.parseDouble(request.getParameter("akurasi"));
        } catch (Exception e) {
            akurasi = -1; // dianggap tidak valid
        }

        // Validasi: akurasi harus 0 sampai 100
        if (!(akurasi >= 0 && akurasi <= 100)) {
            response.sendRedirect(ubah
                    ? "editeksperimen.jsp?id=" + id + "&error=1"
                    : "tambaheksperimen.jsp?error=1");
            return;
        }

        JDBC db = new JDBC();
        if (!db.isConnected) {
            throw new ServletException(db.message);
        }
        if (ubah) {
            db.runQuery("update eksperimen set nama_model='" + aman(nama)
                    + "', algoritma='" + aman(algoritma)
                    + "', akurasi=" + akurasi + " where id=" + id);
        } else {
            db.runQuery("insert into eksperimen (nama_model, algoritma, akurasi) values ('"
                    + aman(nama) + "', '" + aman(algoritma) + "', " + akurasi + ")");
        }
        db.disconnect();
        response.sendRedirect("daftareksperimen.jsp");
    }

    // Agar tanda petik pada input tidak merusak query
    private String aman(String teks) {
        return teks.replace("\\", "\\\\").replace("'", "''");
    }
}