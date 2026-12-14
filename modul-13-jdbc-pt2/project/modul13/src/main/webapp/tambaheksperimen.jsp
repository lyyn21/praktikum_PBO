<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Tambah Eksperimen</title>
    </head>
    <body>
        <h2>Tambah Eksperimen</h2>
        <%
            if (request.getParameter("error") != null) {
                out.print("<p style='color:red'>Akurasi harus angka 0 sampai 100.</p>");
            }
        %>
        <form action="EksperimenServlet" method="post">
            Nama Model: <input type="text" name="nama_model" maxlength="50" required><br /><br />
            Algoritma: <input type="text" name="algoritma" maxlength="30" required><br /><br />
            Akurasi (%): <input type="number" name="akurasi" min="0" max="100" step="any" required><br /><br />
            <input type="submit" value="Simpan">
            <a href="daftareksperimen.jsp">Batal</a>
        </form>
    </body>
</html>
