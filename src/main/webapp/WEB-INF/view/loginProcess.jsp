
<%
    String username = request.getParameter("username");
    String password = request.getParameter("password");

    // Simple hardcoded check (for demo only, not secure!)
    if("admin".equals(username) && "1234".equals(password)){
        session.setAttribute("user", username);
%>
        <h2>Welcome, <%= username %>!</h2>
        <a href="welcome">Go to Welcome Page</a>
<%
    } else {
%>
        <h2 style="color:red;">Invalid username or password!</h2>
        <a href="login">Try Again</a>
<%
    }
%>
