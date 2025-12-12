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
	<s:form action="BerthWiseGangAllotmentAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="bean.berth_gang_allot_id" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber">
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
			<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Indent" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.indent_code" /> 
						<s:textfield name="bean.indent_code" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Type of Indent" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.type_of_indent" /> 
						<s:textfield name="bean.type_of_indent" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 1 -->	
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Mode of Operation" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.mode_of_operation" /> 
						<s:textfield name="bean.mode_of_operation_name" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.mode_of_operation" />
					</td>
					
					<td><g:Fieldlabel text="Berth" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.berth_code" /> 
						<s:textfield name="bean.berth_name" size="25" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.berth_code" />
					</td>
				</tr>
				<!-- 2 -->	
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Date of Allotment" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.date_of_allotment_s" /> 
						<s:textfield name="bean.date_of_allotment_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Shift" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.shift_id" /> 
						<s:textfield name="bean.shift_name" size="25" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.shift_id" />
					</td>
				</tr>
				<!-- 3 -->	
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Gang Number" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.gang_number" /> 
						<s:textfield name="bean.gang_number" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="25" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 4 -->	
				<!-- 4.5 -->
				<tr>
					<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					
				</tr>
				
				<!-- 4.5 -->
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Is Dust Allow" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.is_dust_allow" /> 
						<s:select name="bean.is_dust_allow" label="Dust"
							list="dustAllowDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
					
					<td><g:Fieldlabel text="Is Crane Allow" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.is_crane_allow" /> 
						<s:select name="bean.is_crane_allow" label="Crane"
							list="craneAllowDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
				</tr>
				<!-- 5 -->
			</table>
			</div>
			<div class="tabbertab" id="gangTab" style="height:360px;overflow: auto;"  >
				<s:hidden name="gangBean.work_level" /> 
				<H2>Gang Allotment</H2>
				<s:hidden name="gangBean.berth_gang_allot_id" />
				<table>
					<!-- 1 -->
					<tr>
						<td><g:Fieldlabel text="Employee Roll" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="gangBean.employee_roll" /> 
							<s:textfield name="gangBean.employee_roll" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
							<g:Lookup 
							  lookupID="lookUpEmployeeRollGang"
					          fieldNames="employee_roll,roll_no,employee_name,designation_name,designation_id"
							  columnNames="Employee No,Roll,Name,Designation"
						      textFieldNames="gangBean.employee_roll,gangBean.roll_no,gangBean.employee_name,gangBean.desig_id_actual_name,gangBean.desig_id_actual"
						      actionName="BerthWiseGangAllotmentAction.action" 
						      task="lookUpEmployeeRollActualDesignation" 
							  lookupTitle="Employee"
						      height="300"
						      width="750"
						/>
						</td>
						
						<td><g:Fieldlabel text="Actual Designation" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="gangBean.desig_id_actual_name" /> 
							<s:textfield name="gangBean.desig_id_actual_name" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="gangBean.desig_id_actual" />
							<!-- 
							<g:Lookup 
							  lookupID="lookUpActualDesignationGang"
					          fieldNames="designation_name,designation_id"
							  columnNames="Designation"
						      textFieldNames="gangBean.desig_id_actual_name,gangBean.desig_id_actual"
						      actionName="BerthWiseGangAllotmentAction.action" 
						      task="lookUpDesignation" 
							  lookupTitle="Designation"
						      height="200"
						      width="350"
						/>
						-->
						</td>
					</tr>
					 <!-- 1 -->
					 
					 <!-- 2 -->
					<tr>
						<td><g:Fieldlabel text="Designation in Operation" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.desig_id_in_operation_name" /> 
							<s:textfield name="gangBean.desig_id_in_operation_name" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="gangBean.desig_id_in_operation" />
							
							<g:Lookup 
							  lookupID="lookUpOperationDesignationGang"
					          fieldNames="designation_name,designation_id"
							  columnNames="Designation"
						      textFieldNames="gangBean.desig_id_in_operation_name,gangBean.desig_id_in_operation"
						      actionName="BerthWiseGangAllotmentAction.action" 
						      task="lookUpDesignation" 
							  lookupTitle="Designation"
						      height="200"
						      width="350"
						/>
						</td>
						<!-- 
						<td><g:Fieldlabel text="Is Reliver" isRequired="false" /></td>
						<td >
							<s:fielderror fieldName="gangBean.is_reliever" /> 
							<s:select name="gangBean.is_reliever" label="Reliver"
								list="isReliverDesc" listKey="key" listValue="value" headerKey="Y" />
						</td>
						 -->
						 <s:hidden name="gangBean.is_reliever" />
						 <s:hidden name="gangBean.employee_name" />
						 <s:hidden name="gangBean.roll_no" />
						 
						<td><g:Fieldlabel text="Active" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.act_deact_flag" /> 
							<s:select name="gangBean.act_deact_flag" label="Dust"
								list="activeFlagDesc" listKey="key" listValue="value" headerKey="Y" />
						</td>
					</tr>
					<!-- 2 -->
					<!-- 3 -->
					<tr>
						
					</tr>
					 <!-- 3 -->
				</table>
				<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="okClickEditGangAllotment" 
		 								    buttonId="chlp.transaction.berthWiseGangAllotment.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="GANG_ALLOTMENT_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Gang Allotment:"
					fieldNames="employee_roll,roll_no,employee_name,desig_id_actual_name,desig_id_in_operation_name,is_reliever_desc"
					columnNames="Employee No,Roll No,Employee Name,Actual Designation,Designation in Operation,Reliver"
					columnLengths="20,20,20,20,10,10"
					hyperLinkdField="employee_roll" 
					primaryKeys="berth_gang_allot_id,employee_roll"
					actionName="BerthWiseGangAllotmentAction.action" 
					task="onGridClickGangAllotment" 
					tableHeightInPx="270"
					gridID="GANG_ALLOTMENT_GRID"
					
        			deleteLinkAccessID="chlp.transaction.berthWiseGangAllotment.tab1.delete"
					deleteLink="BerthWiseGangAllotmentAction.action"
					deleteLinkTask="onGridDeleteGangAllotment"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>

		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="chlp.transaction.berthWiseGangAllotment.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Berth Wise Gang Allotment Show Page" 
						     linkAccessId="chlp.transaction.berthWiseGangAllotment.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</s:form>
</body>

<script type="text/javascript" >
enableDisableEmployeeRollLov();
function enableDisableEmployeeRollLov()
{
	var lpkValue = document.forms[0].elements['_SYS_MULTI_ENTRY_HIDDEN_GANG_ALLOTMENT_GRID'].value;
	
	if(lpkValue=='null')
		{
			var employeeLookup=document.getElementById("b_lookUpEmployeeRollGang");
			employeeLookup.style.display="inline-block";
		}
	else{
			var employeeLookup=document.getElementById("b_lookUpEmployeeRollGang");
			employeeLookup.style.display='none'; 
		}
}
</script>
</html>