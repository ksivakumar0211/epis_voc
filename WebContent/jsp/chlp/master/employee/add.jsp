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
	<s:form action="CHLPEmployeeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		
		<table>	
		<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Employee Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.employee_name" /> 
					<s:textfield name="bean.employee_name" size="30" maxlength="100"/>
				</td>
			
				<td><g:Fieldlabel text="Roll Number" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.employee_roll" /> 
					<s:textfield name="bean.employee_roll" size="30" maxlength="50"/>
				</td>
			</tr>
		<!-- R1 End -->	
		<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Department" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.department_name" /> 
				<s:textfield name="bean.department_name"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.department_id" />
				<g:Lookup 
						  lookupID="lookup_depart"
				          fieldNames="department_name,department_id"
						  columnNames="Department Name"
					      textFieldNames="bean.department_name,bean.department_id"
					      actionName="CHLPEmployeeAction.action" task="lookupDepartment"
					      lookupTitle="Department"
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
					      actionName="CHLPEmployeeAction.action" task="lookupDesignation"
					      lookupTitle="Designation"
					      height="200"
					      width="200"
					      />
			</td>
				
			</tr>	
			<!-- R2 End -->
		
		   <!-- R3 Start -->	
			<tr>
				<td><g:Fieldlabel text="Present Address" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.present_address1" /> 
					<s:textfield name="bean.present_address1" size="30" maxlength="60" />
				</td>
			
				<td><g:Fieldlabel text="Permanent Address" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.parmanent_address1" /> 
					<s:textfield name="bean.parmanent_address1" size="30" maxlength="60"/> 
				</td>
			</tr>
			<!-- R3 End -->	
			
		   <!-- R4 Start -->	
			<tr>
				<td><g:Fieldlabel text="" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.present_address2" /> 
					<s:textfield name="bean.present_address2" size="20" maxlength="40" />
				</td>
			
				<td><g:Fieldlabel text="" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.parmanent_address2" /> 
					<s:textfield name="bean.parmanent_address2" size="20" maxlength="40"/> 
				</td>
			</tr>
			<!-- R4 End -->

		   <!-- R5 Start -->	
			<tr>
				<td><g:Fieldlabel text="District" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.present_district" /> 
					<s:textfield name="bean.present_district" size="10" maxlength="30" />
				</td>
			
				<td><g:Fieldlabel text="District" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.parmanent_district" /> 
					<s:textfield name="bean.parmanent_district" size="10" maxlength="30"/> 
				</td>
			</tr>
			<!-- R5 End -->

		   <!-- R6 Start -->	
			<tr>
				<td><g:Fieldlabel text="State" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.present_state" />
					<s:textfield name="bean.present_state" size="5" maxlength="3" />
				</td>
			
				<td><g:Fieldlabel text="State" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.parmanent_state" /> 
					<s:textfield name="bean.parmanent_state" size="5" maxlength="3"/> 
				</td>
			</tr>
			<!-- R6 End -->

		   <!-- R7 Start -->	
			<tr>
				<td><g:Fieldlabel text="Country" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.present_country" />
					<s:textfield name="bean.present_country" size="5" maxlength="3" />
				</td>
			
				<td><g:Fieldlabel text="Country" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.parmanent_country" /> 
					<s:textfield name="bean.parmanent_country" size="5" maxlength="3"/> 
				</td>
			</tr>
			<!-- R7 End -->

		   <!-- R8 Start -->	
			<tr>
				<td><g:Fieldlabel text="Postal Code" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.present_postal_code" />
					<s:textfield name="bean.present_postal_code" size="10" maxlength="10" />
				</td>
			
				<td><g:Fieldlabel text="Postal Code" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.parmanent_postal_code" /> 
					<s:textfield name="bean.parmanent_postal_code" size="10" maxlength="10"/>
				</td>
			</tr>
			<!-- R8 End -->

		   <!-- R9 Start -->	
			<tr>
				<td><g:Fieldlabel text="GPF No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.gpf_no" />
					<s:textfield name="bean.gpf_no" size="10" maxlength="10" />
				</td>
			
				<td><g:Fieldlabel text="SB Account No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.sb_account_no" /> 
					<s:textfield name="bean.sb_account_no" size="10" maxlength="10"/>
				</td>
			</tr>
			<!-- R9 End -->

            <!-- R10 Start -->	
			<tr>
				<td><g:Fieldlabel text="Panel Hospital" /></td>
				<td width="350">
					<s:select name="bean.panel_hospital" label="Panel Hospital"
						list="panelHosDesc" listKey="key" listValue="value" headerKey="NA"
					/>
				</td>
				
				<td><g:Fieldlabel text="Blood Group" /></td>
				<td width="350">
					<s:select name="bean.blood_group" label="Blood Group"
						list="bloodGroupDesc" listKey="key" listValue="value" headerKey="NA"
					/>
				</td>				
			</tr>
			<!-- R10 End -->
			
			<!-- R11 Start -->	
			<tr>
				<td><g:Fieldlabel text="Date Of Birth" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.date_of_birth_s" />
					<s:textfield name="bean.date_of_birth_s" readonly="true" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.date_of_birth_s',false,'dd-mm-yyyy')">
				</td>	
				
				<td><g:Fieldlabel text="Date Of Joining" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.date_of_joining_s" />
					<s:textfield name="bean.date_of_joining_s" readonly="true" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.date_of_joining_s',false,'dd-mm-yyyy')">
				</td>									
			 </tr>
			<!-- R11 End --> 
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.emp.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Employee Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Employee added by this user after his/her last login"
	    fieldNames="employee_roll,employee_name,department_name,designation_name,actDeactFlagDesc"
		columnNames="Roll No,Name,Department,Desigantion,Active"
		columnLengths="10,20,20,20,10"
		hyperLinkdField="employee_roll" primaryKeys="employee_roll"
		actionName="CHLPEmployeeAction.action" task="edit" 
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>