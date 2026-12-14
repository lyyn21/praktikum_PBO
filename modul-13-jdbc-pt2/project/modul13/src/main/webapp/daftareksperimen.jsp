<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Daftar Eksperimen</title>
    </head>
    <body>
        <h2>Daftar Eksperimen</h2>
        <%
            JDBC db = new JDBC();
            if (db.isConnected) {
                ResultSet stat = db.getData("select count(*) as total, "
                        + "round(avg(akurasi), 2) as rata, max(akurasi) as tertinggi from eksperimen");
                if (stat.next()) {
                    out.print("Jumlah total eksperimen: " + stat.getInt("total") + "<br />");
                    out.print("Rata-rata akurasi: " + stat.getDouble("rata") + "%<br />");
                    out.print("Akurasi tertinggi: " + stat.getDouble("tertinggi") + "%<br />");
                }
        %>
        <br />
        <a href="tambaheksperimen.jsp">Tambah Eksperimen</a>
        <br /><br />
        <table border="1" cellpadding="6">
            <tr>
                <th>ID</th>
                <th>Nama Model</th>
                <th>Algoritma</th>
                <th>Akurasi (%)</th>
                <th>Status</th>
                <th>Aksi</th>
            </tr>
            <%
                ResultSet rs = db.getData("select * from eksperimen order by id");
                while (rs.next()) {
                    double akurasi = rs.getDouble("akurasi");
                    String status = akurasi >= 80 ? "Baik" : "Perlu Ditingkatkan";
                    out.print("<tr>");
                    out.print("<td>" + rs.getInt("id") + "</td>");
                    out.print("<td>" + rs.getString("nama_model") + "</td>");
                    out.print("<td>" + rs.getString("algoritma") + "</td>");
                    out.print("<td>" + akurasi + "</td>");
                    out.print("<td>" + status + "</td>");
                    out.print("<td><a href='editeksperimen.jsp?id=" + rs.getInt("id") + "'>Update</a></td>");
                    out.print("</tr>");
                }
                db.disconnect();
            %>
        </table>
        <%
            } else {
                out.print(db.message + "<br />");
            }
        %>
    </body>
</html>