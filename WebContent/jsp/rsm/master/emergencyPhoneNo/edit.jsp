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
	
	<s:form action="EmergencyPhoneNoAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
						
			<tr>
				<td><g:Fieldlabel text="Phone No" isRequired="true"  /></td>
				<td width="350">
					<s:fielderror fieldName="bean.phone_no" /> 
					<s:textfield name="bean.phone_no" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox" /> 
			
				<td><g:Fieldlabel text="Person Name" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.person_name" /> 
					<s:textfield name="bean.person_name" size="20" maxlength="20"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Designation" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.designation" /> 
					<s:textfield name="bean.designation" size="20" maxlength="20"/> 
				</td>
			
				<td><g:Fieldlabel text="Name of Dept." isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.dept_name" /> 
					<s:textfield name="bean.dept_name" size="20" maxlength="20"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Address" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.address" /> 
					<s:textfield name="bean.address" size="20" maxlength="20"/> 
				</td>
				
				<td><g:Fieldlabel text="Email Id" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.email_id" /> 
					<s:textfield name="bean.email_id" size="20" maxlength="50"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			
			<!-- R1 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.master.emergencyPhoneNo.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Emergency Phone No(s) Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>