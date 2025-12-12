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
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		<table>	
		    <!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="bean.holiday_id" />
		    <!-- PK Filed (Hidden) - End -->
				
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Holiday Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.holiday_name" /> 
					<s:textfield name="bean.holiday_name" size="30" maxlength="50"/>
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Holiday Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.holiday_date_s" /> 
					<s:textfield name="bean.holiday_date_s" readonly="true" cssClass="readOnlyTextBox"/>		
				 	<input type=button class=calB 
				 	onclick="g_Calendar.show(event,'bean.holiday_date_s',false,'dd-mm-yyyy')">							
				</td>
				<td><g:Fieldlabel text="Holiday Type" isRequired="false" /></td>
				<td width="350">
					 <s:select name="bean.holiday_type" label="Holiday Type"
						list="holidayTypeDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			 </tr>			 
			<!-- R2 End -->

            <!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.act_deact_flag" label="Active"
						list="actDeactFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R3 Start -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.holiday.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Holiday Show Page" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
			
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>