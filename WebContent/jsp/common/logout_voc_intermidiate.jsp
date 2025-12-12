<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title></title>
</head>
<body>
<%
String epis_voc_url=
	controller.util.ClientProperties.getProperty(controller.util.ClientProperties.PROJ_CLIENT_EPIS_VOC_URL);
out.print("<script>var js_epis_voc_url = '"+ epis_voc_url +"/jsp/common/logout_voc.jsp'</script>");

%>

Logging Out....
</body>
<SCRIPT type="text/javascript">
	//parent.window.location=js_epis_voc_url;
	<%="parent.window.location='"+request.getContextPath()+"/jsp/common/logout_voc.jsp';"%>
</SCRIPT>
</html>