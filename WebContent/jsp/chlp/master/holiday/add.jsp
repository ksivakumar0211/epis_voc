<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>

		<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CHLPHolidayAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Holiday Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.holiday_name" /> 
					<s:textfield name="bean.holiday_name" size="30" maxlength="50"/>
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Holiday Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.holiday_date_s" /> 
					<s:textfield name="bean.holiday_date_s" readonly="true" cssClass="readOnlyTextBox"/>		
				 	<input type=button class=calB 
				 	onclick="g_Calendar.show(event,'bean.holiday_date_s',false,'dd-mm-yyyy')">							
				</td>
				<td><g:Fieldlabel text="Holiday Type" isRequired="false" /></td>
				<td>
					 <s:select name="bean.holiday_type" label="Holiday Type"
						list="holidayTypeDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			 </tr>
			 
			<!-- R1 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.holiday.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Holiday Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Holiday added by this user after his/her last login"
	    fieldNames="holiday_name,holiday_date_s,holidayTypeDesc,actDeactFlagDesc"
		columnNames="Holiday Name,Holiday Date,Holiday Type,Active"
		columnLengths="20,20,10,10"
		hyperLinkdField="holiday_name" primaryKeys="holiday_id"
		actionName="CHLPHolidayAction.action" task="edit" alternetText="No Holiday Found"
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/> 
		
	<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>