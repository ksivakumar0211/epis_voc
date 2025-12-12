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
	<s:form action="CHLPYearlyShiftRosterAction" method="POST">
	
		<s:hidden name="task" value="addSave" />	
		
		<table>	
		<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Current Year" isRequired="false" /></td>
				<td>
				<s:fielderror fieldName="currentYear" /> 
				<s:textfield name="currentYear"  readonly="true" cssClass="readOnlyTextBox" />
			    </td>
			</tr>	
	   <!-- R1 End -->
								
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.transaction.yearlyroster.add.process" buttonLabel="Process" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
		
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>