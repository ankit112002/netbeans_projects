<%-- 
    Document   : authpassword
    Created on : 3 May 2025, 6:32:19 pm
    Author     : ankitporwal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <%@taglib prefix="stag" uri="/struts-tags" %>
    <body>
        <table width="100%" class="tabtheme">

            <tr>
                <td class="box1"><stag:a href="loadhomepage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">home</stag:a></td>
                <td class="box1"><stag:a href="loadjobpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">addjobs</stag:a></td>
                <td class="box1"><stag:a href="loadauthsettingpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">setting</stag:a></td>
                <td class="box1"><stag:a href="loadcomplainpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">viewcomplain</stag:a></td>
                <td class="box1"><stag:a href="loadaccountpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">Account</stag:a></td>
                <td class="box1"><stag:a href="loadhomepage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">signout</stag:a></td>
                </tr>


            </table> 
        <stag:form action="authpassword.action" method="post">
            <table class="formtheme">
                <tr>
                    <td><stag:textfield label="RegNo" name="regNo" /></td>
                </tr>
                <tr>
                    <td><stag:password label="old Password" name="password" /></td>
                </tr>
                <tr>
                    <td><stag:password label="New Password" name="npassword" /></td>
                </tr>
                <tr>
                    <td><stag:submit value="change" name="signinbutton" /></td>
                </tr>

            </table>
        </stag:form>        ̰
    </body>
</html>
