<%-- 
    Document   : signin
    Created on : 15 Apr 2025, 6:36:27 pm
    Author     : ankitporwal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link rel="stylesheet" href="style.css"/>
    </head>
    <style>
        body{
            backdrop-filter:blur(4px);
        }
        .formtheme{
            width: 400px;
            height: 100px;
            margin-top: 10px;
            position: relative;
            animation: myloginanim 1s;
            animation-fill-mode: forwards;
            background-color: rgba(255,255,255,0.6);
            padding: 10px;
            border: outset;
            transition: width 2s,height 2s,transform 2s;
        }
        .formtheme:hover{
            width: 350px;
            height: 150px;
            transform: rotate3d(360deg);
            border-radius: 20px;
            transition: width 2s,height 2s,transform 2s;
            margin-top: 10px;
            position: relative;
            animation: myloginanim 1s;
            animation-fill-mode: forwards;
            background-color: rgba(134,200,240,0.6);
            padding: 10px;
            border: inset;

        }
        @keyframes myloginanim
        {
            from{
                top:0px;
                left: 0px;
            }
            to{
                top: 100px;
                left: 450px;
            }
        }
        .text:focus{
            width: 300px;
            background-color: lightblue;
        }




    </style>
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
            <stag:form action="deleteaccount.action" method="post">
                <table class="formtheme">
                    <tr>
                        <td><stag:textfield label="Id" name="userid" /></td>
                    </tr>
                    <tr>
                        <td><stag:textfield label="Password" name="password" /></td>
                    </tr>
                    <tr>
                        <td><stag:submit value="delete" name="signinbutton" /></td>
                    </tr>

                </table>
            </stag:form>

        </table>

    </body>
</html>
