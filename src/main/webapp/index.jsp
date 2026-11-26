<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    if (session.getAttribute("usuario") != null) {
        response.sendRedirect(request.getContextPath() + "/menu.jsp");
    } else {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
%>