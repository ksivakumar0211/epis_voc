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
	<s:form action="DemandNoteGenarationAction" method="POST">
	
		<s:hidden name="task" value="batchSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		
		<table>		
			<!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Generation Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="generation_date_s" /> 
					<s:textfield name="generation_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'generation_date_s',false,'dd-mm-yyyy')">
				</td>				
			</tr>
			<!-- R1 End -->
			<tr>
				<td>&nbsp;</td>
			</tr>
			<tr>
				<td>&nbsp;</td>
			</tr>							
			<tr>
				<td colspan="4" align="center">
					<g:SubmitButton buttonId="equipment.transaction.demandNoteGenaration.batch.generate" buttonLabel="Generate" />				
					<g:SubmitButton buttonId="equipment.transaction.demandNoteGenaration.batch.report" buttonLabel="Show Report" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">  
			</td>
		</tr>
	</table>	
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>