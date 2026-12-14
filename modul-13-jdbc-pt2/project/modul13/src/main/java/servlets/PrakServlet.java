
package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PrakServlet", urlPatterns = {"/PrakServlet"})
public class PrakServlet extends HttpServlet {

    // Memproses request GET dan POST
    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Menentukan tipe konten respons berupa HTML dengan encoding UTF-8
        response.setContentType("text/html;charset=UTF-8");

        // Mengambil data dari input form berdasarkan atribut name
        String nim = request.getParameter("nim");
        String nama = request.getParameter("nama");

        // Memformat teks sebelum dikirim ke halaman JSP
        nim = "NIM Anda adalah: " + nim;
        nama = "Nama Anda adalah: " + nama;

        // Menyimpan data ke dalam request attribute
        request.setAttribute("nim", nim);
        request.setAttribute("nama", nama);

        // Meneruskan request ke halaman index.jsp
        request.getRequestDispatcher("index.jsp")
                .forward(request, response);
    }

    // Menangani HTTP GET
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    // Menangani HTTP POST
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    // Mengembalikan deskripsi Servlet
    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
