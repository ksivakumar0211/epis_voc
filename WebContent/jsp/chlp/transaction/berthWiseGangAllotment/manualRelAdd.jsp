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
		<s:hidden name="task" value="manualRelAddSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<table>
		<!-- 1 -->
		<tr>
			<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="gangBean.vcn" /> 
				<s:textfield name="gangBean.vcn" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name="gangBean.berth_gang_allot_id" />
				<g:Lookup 
					  lookupID="lookUpVcnForRel"
			          fieldNames="vcn,berth_gang_allot_id"
					  columnNames="VCN"
				      textFieldNames="gangBean.vcn,gangBean.berth_gang_allot_id"
				      actionName="BerthWiseGangAllotmentAction.action" 
				      task="lookUpVcnForReliver" 
					  lookupTitle="VCN"
				      height="200"
				      width="350"
				/>
			</td>
			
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
				  lookupTitle="Employee Roll"
			      height="200"
			      width="750"
			/>
			</td>
		</tr>
		<!-- 1 -->
		<!-- 2 -->
		<tr>
			<td><g:Fieldlabel text="Actual Designation" isRequired="true" /></td>
			<td width="300">
				<s:textfield name="gangBean.desig_id_actual_name" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name="gangBean.desig_id_actual" />
			</td>
			
			<td><g:Fieldlabel text="Designation in Operation" isRequired="true" /></td>
			<td>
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
		</tr>
		<!-- 2 -->
		</table>
		<table width="100%">
		<s:hidden name="desg_name" />
		<s:hidden name="gangBean.employee_name" />
		<s:hidden name="gangBean.roll_no" />		
		<tr>
			<td align="right">
			<!-- 
				<g:Lookup 
					  lookupID="lookUpVcnForRelView"
			          fieldNames="designation_name"
					  columnNames="Designation"
				      textFieldNames="desg_name"
				      actionName="BerthWiseGangAllotmentAction.action" 
				      task="lookUpVcnForReliverSt" 
					  lookupTitle="Required Designation"
					  paramLists="gangBean.vcn"
					  paramFieldNames="VCN"
				      height="200"
				      width="350"
				/>
			 -->
			 <div class=blanket id="blanket_lookUpVcnForRelView"  style="display:none;overflow:none"></div><div class=popUpDiv id="popUpDiv_lookUpVcnForRelView" style="display:none;overflow:none"> </div><input type="button" id="b_lookUpVcnForRelView" name="b_lookUpVcnForRelView" value="Required Reviver Designation"  onclick="showLookup('Designation','designation_name','desg_name','BerthWiseGangAllotmentAction.action','lookUpVcnForReliverSt','gangBean.vcn','VCN','Required Designation','350','200','lookUpVcnForRelView','default','','');" />
			</td>
		</tr>
		<tr>
			<td align="right">
 				<g:MultiEntryButton task="okClickAddReliverAllotment" 
 								    buttonId="chlp.transaction.manualReliverAdd.tab1.ok" 
 								    buttonLabel="OK" 
 								    gridID="REL_ALLOTMENT_GRID"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Reliver Allotment:"
			fieldNames="employee_roll,roll_no,employee_name,desig_id_actual_name,desig_id_in_operation_name"
			columnNames="Employee Roll,Roll No,Employee Name,Actual Designation,Designation in Operation"
			columnLengths="20,20,20,20,10,10"
			hyperLinkdField="employee_roll" 
			primaryKeys="berth_gang_allot_id,employee_roll"
			actionName="BerthWiseGangAllotmentAction.action" 
			task="onGridClickReliverAllotment" 
			tableHeightInPx="270"
			gridID="REL_ALLOTMENT_GRID"
			
      		deleteLinkAccessID="chlp.transaction.berthWiseGangAllotment.tab1.delete"
			deleteLink="BerthWiseGangAllotmentAction.action"
			deleteLinkTask="onGridDeleteReliverAllotment"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
	
	
	<table width="100%">
	<tr>			
		<td align="right">
				<g:SubmitButton buttonId="chlp.transaction.manualReliverAdd.add.save" 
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
	</s:form>	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>