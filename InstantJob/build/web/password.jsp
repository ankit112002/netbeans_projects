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
    <style>
        .divbox{
            
            width: 300px;
            height: 200px;
        }
        
        
    </style>
    <%@taglib prefix="stag" uri="/struts-tags" %>
    <body>
        <table width="100%" class="tabtheme">

            <tr>
                <td><stag:a href="loadhomepage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >home</stag:a></td>
                <td><stag:a href="loadviewjobs.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >viewJobs</stag:a></td>
                <td><stag:a href="loadpasswordpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >setting</stag:a></td>
                <td><stag:a href="loadcomplainpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >complain</stag:a></td>
                <td><stag:a href="loadhomepage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee" >signout</stag:a></td>
            </tr>
        </table>  
            
            <div class="divbox">
             <stag:form action="password.action" method="post">
                <table class="formtheme">
                    <tr>
                        <td><stag:textfield label="Id" name="userid" /></td>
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
            </stag:form>    
                
                
            </div>     
    </body>
</html>
