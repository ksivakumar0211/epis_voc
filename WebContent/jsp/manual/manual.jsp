<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />
			<iframe style='border-color:white;position:absolute;width:100%;height:83%;' src="<%=request.getContextPath()+request.getParameter("file")%>"></iframe>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>
</html>

