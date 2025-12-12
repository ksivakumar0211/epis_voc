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
	<s:form action="BowTypeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Bow Type" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.bow_type_desc" /> 
					<s:textfield name="bean.bow_type_desc" size="30" maxlength="30"/> 
				</td>
			</tr>
			<!-- R1 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.bowType.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Bow Type Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Bow Type added by this user after his/her last login"
	    fieldNames="bow_type_desc,delFlagDesc"
		columnNames="Bow Type,Active"
		columnLengths="30,10"
		hyperLinkdField="bow_type_desc" primaryKeys="bow_type_cd"
		actionName="BowTypeAction.action" task="edit"
		tableHeightInPx="300"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>