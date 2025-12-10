<%-- 
    Document   : userdashboard
    Created on : 18 Apr 2025, 7:18:40 pm
    Author     : ankitporwal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style.css"/>
    </head>
    <%@taglib prefix="stag" uri="/struts-tags" %>
    <body>
        <table width="100%" class="tabtheme">

            <tr>
                <td><stag:a href="loadhomepage.action" style="color:white;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >home</stag:a></td>
                <td><stag:a href="loadviewjobs.action" style="color:white;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >viewJobs</stag:a></td>
                <td><stag:a href="loadpasswordpage.action" style="color:white;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >setting</stag:a></td>
                <td><stag:a href="loadcomplainpage.action" style="color:white;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >complain</stag:a></td>
                <td><stag:a href="loadhomepage.action" style="color:white;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >signout</stag:a></td>
                </tr>
            </table>  

            <div class="divbox">
            <stag:form action="complain.action" method="post">
                <table class="formtheme">
                    <tr>
                        <td><stag:textfield label="Id" name="userid" /></td>
                    </tr>
                    <tr>
                        <td><stag:select list="{'abc','xyz'}" label="Category"  name="category" /></td>
                    </tr>
                     <tr>
                        <td><stag:textfield label="Complain" name="complain" /></td>
                    </tr>
                    <tr>
                        <td><stag:submit value="send" name="signinbutton" /></td>
                    </tr>

                </table>
            </stag:form>    


        </div>     
    </body>
</html>
