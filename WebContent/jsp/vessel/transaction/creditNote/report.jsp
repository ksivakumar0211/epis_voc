<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%
String creditNoteNo=(String)request.getSession().getAttribute("_creditNoteNo");
%>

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
  	
  <form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
 	
<!--form target="_blank" action="/birtweb/frameset"  method="GET"-->
		<s:hidden name="__report" value="reports\vessel\VS243_RefundOrderCreditNote\VS243_RefundOrderCreditNote.rptdesign" />
	
		
				
			<table cellpadding="2" cellspacing="2">
				<tr>
	    			<td> <input type="hidden" name="P_CREDIT_NOTE_NO" value="<%=creditNoteNo %>" />	
					</td>
		        </tr>
		    </table>
				
		
  	</form>
  	<jsp:include page="/jsp/common/footer.jsp"  />
	<script type="text/javascript">
	onLoad();
	function onLoad()
	{
		document.forms[0].submit();
	}
	</script>
</body>
</html>
