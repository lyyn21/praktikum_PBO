<%-- 
    Document   : index
    Created on : 1 Dec 2026, 14.02.21
    Author     : Aditya
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Form Input Mahasiswa</title>
    </head>

    <body>
        <h2>Form Data Mahasiswa</h2>

        <form action="PrakServlet" method="POST">
            NIM: <input type="text" name="nim" required />
            <br /><br />

            Nama: <input type="text" name="nama" required />
            <br /><br />

            <input type="submit" value="Kirim" />
        </form>

        <hr />

        <%
            Object nim = request.getAttribute("nim");
            Object nama = request.getAttribute("nama");

            if (nim != null && nama != null) {
                out.print("<p>" + nim + "</p>");
                out.print("<p>" + nama + "</p>");
            }
        %>
    </body>
</html>

