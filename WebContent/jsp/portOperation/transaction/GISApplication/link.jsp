<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	
  	<form target="GISApp" action="http://10.1.11.186/esailtraffic/"  method="POST">
 	
  	</form>
  	<iframe name="GISApp" frameborder="1" scrolling = "auto"  style='height:450px;width:100%;' ></iframe>
  <!--Subhajit basak Added:starts  --> 
  	<script>
	
	load();
	
	function load()
	{
		document.forms[0].submit();
	}
	</script>
	
	 <!--Subhajit Basak Added:ends  --> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
