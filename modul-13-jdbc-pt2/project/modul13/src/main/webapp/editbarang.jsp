<%-- 
    Document   : editbarang
    Created on : 8 Dec 2026, 13.27.36
    Author     : Aditya
--%>

<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Barang</title>
    </head>
    <body>
        <%
            String id = "";
            String nama = "";
            JDBC db = new JDBC();
            if (db.isConnected) {
                id = request.getParameter("id");
                ResultSet rs = db.getData("select * from barang where id_barang = '" + id + "'");
                if (rs != null && rs.next()) {
                    nama = rs.getString("nama");
                }
                db.disconnect();
            } else {
                out.print(db.message + "<br />");
            }
        %>
        <form method="post" action="BarangServlet?m=upd&id=<%=id%>">
            Nama Barang: <input type="text" name="nama" value="<%=nama%>" /> <br />
            <input type="submit" value="Edit" />
        </form>
    </body>
</html>
