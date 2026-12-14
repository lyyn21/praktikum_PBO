<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Tambah Barang</title>
    </head>
    <body>
        <form method="post" action="BarangServlet">
            Nama Barang: <input type="text" name="nama" /> <br /><br />
            <input type="submit" value="Simpan" />
            &nbsp;
            <a href="daftarbarang.jsp">Kembali ke Tabel</a>
        </form>
    </body>
</html>