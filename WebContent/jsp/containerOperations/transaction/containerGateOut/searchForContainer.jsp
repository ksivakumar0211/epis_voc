<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="ContainerGateOutAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="searchResultForContainer" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.chit_no" />

		<table>
		<tr>
		<td><g:Fieldlabel text="Container No" isRequired="true" />
		</td>
		<td width="350">
		<s:fielderror fieldName="bean.container_no" />
		<s:textfield name="bean.container_no" size="20" maxlength="11" />
		</td>
		</tr>
		</table>
		<table width="100%">
			<tr>
				<td colspan="4" align="right">
				<g:SubmitButton buttonId="containerOperations.transaction.gateOut.search" buttonLabel="Search" /></td>
			</tr>

		</table>
		<br>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>