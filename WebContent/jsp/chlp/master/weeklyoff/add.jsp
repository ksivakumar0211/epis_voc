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
	<s:form action="CHLPWeeklyOffAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		
		<table>	
		<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Roll Number" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.employee_roll" /> 
				<s:textfield name="bean.employee_roll"  readonly="true" cssClass="readOnlyTextBox" />
				<g:Lookup 
						  lookupID="lookup_empNumber"
				          fieldNames="employee_roll"
						  columnNames="Roll Number"
					      textFieldNames="bean.employee_roll"
					      actionName="CHLPWeeklyOffAction.action" task="lookupEmployeeNumber"
					      lookupTitle="Roll Number"
					      height="200"
					      width="200"
					      />
			</td>
					
				<td><g:Fieldlabel text="Designation" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.designation_name" /> 
				<s:textfield name="bean.designation_name"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.designation_id" />
				<g:Lookup 
						  lookupID="lookup_desig"
				          fieldNames="designation_name,designation_id"
						  columnNames="Designation Name"
					      textFieldNames="bean.designation_name,bean.designation_id"
					      actionName="CHLPWeeklyOffAction.action" task="lookupDesignation"
					      lookupTitle="Designation"
					      height="200"
					      width="200"
					      />
			</td>
				
			</tr>	
			<!-- R1 End -->
		
            <!-- R10 Start -->	
			<tr>
				<td><g:Fieldlabel text="Day Of The Week" /></td>
				<td width="350">
					<s:select name="bean.day_of_the_week" label="Day Of The Week"
						list="dayOfTheWeekDesc" listKey="key" listValue="value" headerKey="SUNDAY"
					/>
				</td>			
			</tr>
			<!-- R10 End -->
						
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.wkoff.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Weekly Off Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Weekly Off added by this user after his/her last login"
	    fieldNames="employee_roll,designation_name,day_of_the_week,actDeactFlagDesc"
		columnNames="Roll No,Desigantion,Day Of The Week,Active"
		columnLengths="10,20,20,20,10"
		hyperLinkdField="" primaryKeys="employee_roll"
		actionName="CHLPWeeklyOffAction.action" task="edit" 
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>