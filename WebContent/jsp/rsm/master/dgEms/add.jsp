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
	
	<s:form action="DGEmsAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.del_flag" value="N" />	

		
		<table>			
			<!-- R1 Start -->
									
			<tr>
				<td><g:Fieldlabel text="EMS No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ems_no" /> 
					<s:textfield name="bean.ems_no" size="10" maxlength="10"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Emergency Responses" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.emergency_responses" /> 
					<s:textarea name="bean.emergency_responses" rows="6" cols="50" onkeypress="return imposeTextAreaMaxLength(event, this, 256);" />
				</td>
			</tr>
			
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.master.ems.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to EMS-Emergency Response Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="EMS-Emergency Response added by this user after his/her last login:"
	    fieldNames="ems_no,emergency_responses"
		columnNames="EMS No,Emergency Responses"
		columnLengths="20,70"
		hyperLinkdField="ems_no" primaryKeys="ems_no"
		actionName="DGEmsAction.action" task="edit" 
		tableHeightInPx="200" 
		/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>