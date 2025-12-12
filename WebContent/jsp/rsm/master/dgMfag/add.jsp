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
	
	<s:form action="DGMfagAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />	
		<s:hidden name="bean.del_flag" value="N" />	
		
		<table>			
			<!-- R1 Start -->
									
			<tr>
				<td><g:Fieldlabel text="MFAG Table No Id" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.mfag_table_no_id" /> 
					<s:textfield name="bean.mfag_table_no_id" size="20" maxlength="8"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Medical Responses" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.medical_responses" /> 
					<s:textarea name="bean.medical_responses" rows="6" cols="50" onkeypress="return imposeTextAreaMaxLength(event, this, 256);" />
				</td>
			</tr>
			
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.master.mfag.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to MFAG-Medical Response Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="MFAG-Medical Response added by this user after his/her last login:"
	    fieldNames="mfag_table_no_id,medical_responses"
		columnNames="MFAG Table No Id,Medical Responses"
		columnLengths="20,70"
		hyperLinkdField="mfag_table_no_id" primaryKeys="mfag_table_no_id"
		actionName="DGMfagAction.action" task="edit" 
		tableHeightInPx="200" 
		/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>