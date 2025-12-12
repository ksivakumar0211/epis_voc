<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Mode Of Operation</title>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CHLPModeOfOperationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>			
			<s:hidden name="bean.mode_of_operation_id"></s:hidden>
			<tr>
				<td><g:Fieldlabel text="Mode Of Operation" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.mode_of_operation" /> 
					<s:textfield name="bean.mode_of_operation" size="50" maxlength="50"/> 
				</td>	
				
				
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.act_deact_flag" label="Active"
						list="actDeactFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			
			</tr>
 		    <tr >
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
				<td >
					<g:SubmitButton buttonId="chlp.master.mdop.edit.save" buttonLabel="Save" />
				</td>
			</tr>			
		
		</table>
		
	
	<table width="100%">
	
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Mode Of Operation Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>