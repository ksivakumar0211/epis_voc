<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html;  charset=UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="ReasonMasterAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.reason_cd" />
		<table>
			<!-- R1 Start -->
			<tr>
				<td width="150" height="50"><g:Fieldlabel text="Reason Code" isRequired="true" /></td>
				<td width="350" height="50">
					<s:fielderror fieldName="bean.reason_no" /> 
					<s:textfield name="bean.reason_no" size="35" maxlength="50"/> 
				</td>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>	
				<td width="150" height="50"><g:Fieldlabel text="Description" isRequired="true" /></td>
				<td width="350" height="50">
					<s:fielderror fieldName="bean.reason_desc" /> 
					<s:textfield name="bean.reason_desc" size="35" maxlength="50"/> 
				</td>
			</tr>
			<!-- R2 End -->
				
			<!-- R3 Start -->
					
				<tr>	
					<td width="150"><g:Fieldlabel text="Authorised By" isRequired="false" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.authorised_by" /> 
					    <s:textfield name="bean.authorised_by" size="30" maxlength="50" />
					</td>
				</tr>
				
			<!-- R3 End -->
			</table>
			
			<table width="90%">
			<tr>
				<td colspan="4" align="center">
					<g:SubmitButton buttonId="portOperation.master.reasonMaster.edit.save" buttonLabel="Save" classStyle = "button_example"/>
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Reason Master Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>