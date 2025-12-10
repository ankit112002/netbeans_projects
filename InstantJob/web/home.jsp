<%-- 
    Document   : home
    Created on : 13 Apr 2025, 11:48:57 pm
    Author     : ankitporwal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="style.css" rel="stylesheet" />
    </head>
    <%@taglib prefix="stag" uri="/struts-tags" %>
    <body>
        <table width="100%" class="tabtheme">

            <tr>
                <td class="box"><stag:a href="loadhomepage.action">home</stag:a></td>
                <td class="box"><stag:a href="loadaboutpage.action">about</stag:a></td>
                <td class="box"><stag:a href="loadcontactpage.action">contact</stag:a></td>
                <td class="box"><stag:a href="loadloginpage.action">signin</stag:a></td>
                <td class="box"><stag:a href="loadnewuserpage.action">signup</stag:a></td>
            </tr>


        </table>

    </body>
</html>
