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
	<s:form action="CHLPShiftAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		
		<table>			

			<tr>
				<td><g:Fieldlabel text="Shift Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.shift_name" /> 
					<s:textfield name="bean.shift_name" size="20" maxlength="50"/> 
				</td>	
			</tr>
			<tr>
				<td><g:Fieldlabel text="Shift Start" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.shift_start_s" />
					<s:textfield name="bean.shift_start_s" readonly="true" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.shift_start_s',true,'dd-mm-yyyy')">
				</td>			
			 </tr>
			 <tr>
				<td><g:Fieldlabel text="Shift End" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.shift_end_s" /> 
					<s:textfield name="bean.shift_end_s" readonly="true" cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.shift_end_s',true,'dd-mm-yyyy')">
				</td>
			 </tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.shift.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Shift Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Shift added by this user after his/her last login"
	    fieldNames="shift_name,showStartTime,showEndTime,actDeactFlagDesc"
		columnNames="Shift Name,Shift Start,Shift End,Active"
		columnLengths="20,20,20,10"
		hyperLinkdField="shift_name" primaryKeys="shift_id"
		actionName="CHLPShiftAction.action" task="edit" alternetText="No Shift Found"
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/> 
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>