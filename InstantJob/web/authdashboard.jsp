\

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
        body{
            background-image: url("images/job.jpg");
            background-repeat: no-repeat;
            background-size: 100%;
        }
        .box1{
            font-size: 20px;
           
        }
    </style>
    <%@taglib prefix="stag" uri="/struts-tags" %>
    <body>
        <table width="100%" class="tabtheme">

            <tr>
                <td class="box1"><stag:a href="loadhomepage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">home</stag:a></td>
                <td class="box1"><stag:a href="loadjobpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">addjobs</stag:a></td>
                <td class="box1"><stag:a href="loadauthsettingpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">setting</stag:a></td>
                <td class="box1"><stag:a href="loadcomplainpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">viewcomplain</stag:a></td>
                <td class="box1"><stag:a href="loadauthaccountpage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">Account</stag:a></td>
                <td class="box1"><stag:a href="loadhomepage.action" style="color:black;text-tranform:uppercase;text-decoration:none;font-family:Leelawadee">signout</stag:a></td>
            </tr>


        </table>  
    </body>
</html>
