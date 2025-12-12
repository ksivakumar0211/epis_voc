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
	<s:form action="CHLPNextDayPriorityAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		
		<table>	
		<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
				<td width="300">
				<s:fielderror fieldName="bean.shiftName" /> 
				<s:textfield name="bean.shiftName"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.shiftId" />
				<g:Lookup 
						  lookupID="lookup_shift"
				          fieldNames="shift_name,shift_id"
						  columnNames="Shift Name"
					      textFieldNames="bean.shiftName,bean.shiftId"
					      actionName="CHLPNextDayPriorityAction.action" task="lookupShift"
					      lookupTitle="Shift"
					      height="200"
					      width="200"
			    /> 
			</td>
					
				<td><g:Fieldlabel text="Department" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="departmentName" /> 
				<s:textfield name="departmentName"  readonly="true" cssClass="readOnlyTextBox" size="50" />
				<s:hidden name="departmentId" />
				<!-- 
				<g:Lookup 
						  lookupID="lookup_depart"
				          fieldNames="department_name,department_id"
						  columnNames="Department Name"
					      textFieldNames="bean.departmentName,bean.departmentId"
					      actionName="CHLPNextDayPriorityAction.action" task="lookupDepartment"
					      lookupTitle="Department"
					      height="200"
					      width="200"
					      />
			 -->
			</td>
				
			</tr>	
			<!-- R1 End -->
		
		   <!-- R2 Start -->	
			<tr>
					<td><g:Fieldlabel text="Priority Generation Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.priorityGenDate_s" /> 
						<s:textfield name="bean.priorityGenDate_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
 						<input type=button class=calB  
								onclick="g_Calendar.show(event,'bean.priorityGenDate_s',false,'dd-mm-yyyy')"> 
					</td>
			</tr>
			<tr>
				<td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>		     				
					<g:SubmitButton buttonId="chlp.transaction.nextdaypriority.add.process" buttonLabel="Process" />
				</td>
			</tr>
			
			<!-- R2 End -->	
			</table>	
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Next Day Priority Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>