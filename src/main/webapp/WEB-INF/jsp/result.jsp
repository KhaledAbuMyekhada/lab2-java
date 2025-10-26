<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*,java.text.*" %>
<%
    NumberFormat nf = new java.text.DecimalFormat("0.############");
%>
<!DOCTYPE html>
<html lang="en">
<head><meta charset="UTF-8"/><title>Results</title></head>
<body>
<h2>Results</h2>

<% if (request.getAttribute("error") != null) { %>
<p style="color:red; font-weight:bold;">Error: <%= request.getAttribute("error") %></p>
<% } %>

<% if (request.getAttribute("sumN") != null) { %>
<h3>Task 1</h3>
<ul>
    <li>x = <b><%= request.getAttribute("x") %></b></li>
    <li>n = <b><%= request.getAttribute("n") %></b></li>
    <li>sum (n terms): <b><%= nf.format((Double)request.getAttribute("sumN")) %></b></li>
    <li>sum (|aₖ| &gt; e1): <b><%= nf.format((Double)request.getAttribute("sumE1")) %></b>,
        terms = <b><%= request.getAttribute("countE1") %></b></li>
    <li>sum (|aₖ| &gt; e2): <b><%= nf.format((Double)request.getAttribute("sumE2")) %></b>,
        terms = <b><%= request.getAttribute("countE2") %></b></li>
    <li>exact f(x): <b><%= nf.format((Double)request.getAttribute("exact")) %></b></li>
</ul>
<% } %>

<% if (request.getAttribute("table") != null) { %>
<h3>Task 2</h3>
<p>[a,b] = [<%=request.getAttribute("a")%>, <%=request.getAttribute("b")%>] h = <%=request.getAttribute("h")%>, n = <%=request.getAttribute("n")%></p>
<table border="1" cellpadding="6" cellspacing="0">
    <thead><tr><th>x</th><th>approx (n terms)</th><th>exact</th></tr></thead>
    <tbody>
    <%
        List<double[]> rows = (List<double[]>) request.getAttribute("table");
        for (double[] r : rows) {
    %>
    <tr>
        <td><%= nf.format(r[0]) %></td>
        <td><%= Double.isNaN(r[1]) ? "out of (-R,R)" : nf.format(r[1]) %></td>
        <td><%= Double.isNaN(r[2]) ? "-" : nf.format(r[2]) %></td>
    </tr>
    <% } %>
    </tbody>
</table>
<% } %>

<p><a href="<%=request.getContextPath()%>/index.jsp">Back to main page</a></p>
</body>
</html>
