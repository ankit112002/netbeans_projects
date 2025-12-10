<%-- 
    Document   : viewjobs
    Created on : 9 May 2025, 4:16:06 pm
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
                <td class="box1"><stag:a href="loadhomepage.action" style="color:black;text-transform:uppercase;text-decoration:none;font-family:Leelawadee">home</stag:a></td>
                <td class="box1"><stag:a href="loadviewjobs.action" style="color:black;text-transform:uppercase;text-decoration:none;font-family:Leelawadee">viewjobs</stag:a></td>
                <td class="box1"><stag:a href="loadsettingpage.action" style="color:black;text-transform:uppercase;text-decoration:none;font-family:Leelawadee">setting</stag:a></td>
                <td class="box1"><stag:a href="loadcomplainpage.action" style="color:black;text-transform:uppercase;text-decoration:none;font-family:Leelawadee">complain</stag:a></td>
                <td class="box1"><stag:a href="loadaccountpage.action" style="color:black;text-transform:uppercase;text-decoration:none;font-family:Leelawadee">Account</stag:a></td>
                <td class="box1"><stag:a href="loadhomepage.action" style="color:black;text-transform:uppercase;text-decoration:none;font-family:Leelawadee">signout</stag:a></td>
                </tr>
            </table>   
        <%@page import="java.util.List,org.hibernate.Criteria" %>
        <%@page import="org.hibernate.Query,org.hibernate.SessionFactory" %>
        <%@page import="org.hibernate.Session,org.hibernate.Transaction" %>
        <%@page import="hib.beans.JobDetails"%>
        <%@page import="org.hibernate.cfg.Configuration"%>

        <%
            SessionFactory sf = new Configuration().configure().buildSessionFactory();
            Session session1 = sf.openSession();
            Transaction tx = session1.beginTransaction();
            Criteria crit = session1.createCriteria(JobDetails.class);
            List<JobDetails> data = crit.list();


        %>
        <table width="90%" style="" align="center">
            <tr align="center" bgcolor="white">
                <td>Reg</td>
                <td>cmName</td>   
                <td>jobtype</td>   
                <td>address</td>   
                <td>salary</td>   
                <td>duration</td>   
                <td>contact</td>   

            </tr>
            <% 
            for(JobDetails data1:data)
            {
            %>
            <tr align="center" style="color: white">
                <td><%=data1.getReg()%></td>
                <td><%=data1.getCmName()%></td>
                <td><%=data1.getJobtype()%></td>
                <td><%=data1.getAddress()%></td>
                <td><%=data1.getSalary()%></td>
                <td><%=data1.getDuration()%></td>
                <td><%=data1.getContact()%></td>
 </tr>
            <% }%>
        </table>
    </body>
</html>
