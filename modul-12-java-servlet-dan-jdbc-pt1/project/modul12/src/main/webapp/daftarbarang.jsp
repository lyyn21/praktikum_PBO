<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Daftar Barang</title>
    </head>
    <body>
        <table border="1">
            <tr>
                <td>ID</td>
                <td>Nama</td>
            </tr>
            <%
                JDBC db = new JDBC();
                if (db.isConnected) {
                    ResultSet rs = db.getData("select * from barang");
                    while (rs.next()) {
                        out.print("<tr>");
                        out.print("<td>" + rs.getInt("id_barang") + "</td>");
                        out.print("<td>" + rs.getString("nama") + "</td>");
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