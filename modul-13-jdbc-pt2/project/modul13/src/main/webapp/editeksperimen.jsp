<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Ubah Eksperimen</title>
    </head>
    <body>
        <h2>Ubah Eksperimen</h2>
        <%
            if (request.getParameter("error") != null) {
                out.print("<p style='color:red'>Akurasi harus angka 0 sampai 100.</p>");
            }

            int id = Integer.parseInt(request.getParameter("id"));
            JDBC db = new JDBC();
            if (db.isConnected) {
                ResultSet rs = db.getData("select * from eksperimen where id=" + id);
                if (rs.next()) {
        %>
        <form action="EksperimenServlet?m=upd&id=<%= id %>" method="post">
            Nama Model: <input type="text" name="nama_model" maxlength="50"
                               value="<%= rs.getString("nama_model").replace("\"", "&quot;") %>" required><br /><br />
            Algoritma: <input type="text" name="algoritma" maxlength="30"
                              value="<%= rs.getString("algoritma").replace("\"", "&quot;") %>" required><br /><br />
            Akurasi (%): <input type="number" name="akurasi" min="0" max="100" step="any"
                                value="<%= rs.getDouble("akurasi") %>" required><br /><br />
            <input type="submit" value="Simpan">
            <a href="daftareksperimen.jsp">Batal</a>
        </form>
        <%
                } else {
                    out.print("Data tidak ditemukan.");
                }
                db.disconnect();
            } else {
                out.print(db.message + "<br />");
            }
        %>
    </body>
</html>