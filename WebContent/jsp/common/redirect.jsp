<%
System.out.println("DofD Return URL:"+request.getParameter("URL"));
System.out.println("DofD Return TASK:"+request.getParameter("task"));
response.sendRedirect(request.getContextPath()+"/"+request.getParameter("URL")+"?task="+request.getParameter("task"));
%>