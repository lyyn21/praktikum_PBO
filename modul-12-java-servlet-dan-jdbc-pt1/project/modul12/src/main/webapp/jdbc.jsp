<%-- 
    Document   : jdbc
    Created on : 4 Dec 2026, 22.37.27
    Author     : Aditya
--%>

<%@page import="classes.JDBC"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Test JDBC</title>
    </head>
    <body>
        <%
            JDBC db = new JDBC();
            if (db.isConnected) {
                out.print(db.message + "<br />");
                db.runQuery("insert into barang (nama) values ('PC')");
                out.print(db.message + "<br />");
                db.disconnect();
                out.print(db.message + "<br />");
            } else {
                out.print(db.message + "<br />");
            }
        %>
    </body>
</html>