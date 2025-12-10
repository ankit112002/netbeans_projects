<%-- 
    Document   : signup
    Created on : 15 Apr 2025, 6:50:21 pm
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
            width: 450px;
            height: 300px;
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
            from{top:0px;left: 0px;}
            to{top: 100px;left: 450px;}
        }
        .text:focus{
            width: 300px;
            background-color: lightblue;
        }
        



    </style>
    <%@taglib prefix="stag" uri="/struts-tags" %>
    <%@taglib prefix="dojotag" uri="/struts-dojo-tags" %>

    <dojotag:head debug="true"/>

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
            <stag:form action="signup.action" method="post" enctype="multipart/form-data">
                <table class="formtheme">
                    <tr>
                        <td><stag:textfield label="Id" name="userid" /></td>
                    </tr>
                    <tr>
                        <td><stag:textfield label="Full Name" name="name" /></td>
                    </tr>
                    <tr>
                        <td><stag:password label="Password" name="password" /></td>
                    </tr>
                    <tr>
                        <td><stag:select list="{'select gender','Male','Female'}" label="Gender" name="gender" /></td>
                    </tr>
                    <tr>
                        <td><dojotag:datetimepicker label="DOB" name="dob" /></td>
                    </tr>
                    <tr>
                        <td><dojotag:datetimepicker label="Time" name="time" /></td>
                    </tr>
                    <tr>
                        <td><dojotag:autocompleter list="{'select country','Pakistan','Sri Lanka','Italy','India','Itarsi'}" label="country" name="country" showDownArrow="false" autoComplete="false"  /></td>
                    </tr>
                    <tr>
                        <td><stag:file label="Upload photo" name="photo" /></td>
                    </tr>
                    <tr>
                        <td><stag:submit value="signup" name="signupbutton" /></td>
                    </tr>
                </table>
            </stag:form>

       
    </body>
</html>
