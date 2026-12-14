<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Daftar Barang</title>
    </head>
    <body>
        <a href="tambahbarang.jsp">+ Tambah Barang</a>
        <br /><br />
        <table border="1">
            <tr>
                <td>ID</td>
                <td>Nama</td>
                <td>Aksi</td>
            </tr>
            <%
                JDBC db = new JDBC();
                if (db.isConnected) {
                    ResultSet rs = db.getData("select * from barang");
                    while (rs.next()) {
                        out.print("<tr>");
                        out.print("<td>" + rs.getInt("id_barang") + "</td>");
                        out.print("<td>" + rs.getString("nama") + "</td>");
                        out.print("<td>" +
                            "<a href='BarangServlet?m=del&id=" + rs.getInt("id_barang") + "'>Delete</a>" +
                            " &nbsp; <a href='editbarang.jsp?id=" + rs.getInt("id_barang") + "'>Update</a>" +
                        "</td>");
                        out.print("</tr>");
                    }
                    db.disconnect();
                } else {
                    out.print(db.message + "<br />");
                }
            %>
        </table>
    </body>
</html>