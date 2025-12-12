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
<s:form action="LogsheetEquipmentUsageAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.log_sheet_no"/>
	<s:hidden name="bean.created_by" />
	<s:hidden name="bean.created_on" />
		
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:130px;overflow:auto">
						<H2>Logsheet</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>
						    <!-- R1 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="VCN" /></td>
								<td>
									<s:fielderror fieldName="bean.vcn" /> 
									<s:textfield name="bean.vcn" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Log Sheet Date" /></td>
								<td>
									<s:fielderror fieldName="bean.logsheet_date_s" /> 
									<s:textfield name="bean.logsheet_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>	
							</tr>
							<!-- R1 End -->		
							<!-- R2 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Location" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.location" />
									<s:textfield name="bean.location" size="25" readonly="true" cssClass="readOnlyTextBox" />	
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Shift" /></td>
								<td>
									<s:fielderror fieldName="bean.shift" /> 
									<s:textfield name="bean.shift" size="5" maxlength="5" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>	
							</tr>
							<!-- R2 End -->	
							<!-- R3 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Work Commence Time" /></td>
								<td>
									<s:fielderror fieldName="bean.work_commence_time_s" /> 
									<s:textfield name="bean.work_commence_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Work Finish Time" /></td>
								<td>
									<s:fielderror fieldName="bean.work_finish_time_s" /> 
									<s:textfield name="bean.work_finish_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>	
							</tr>
							<!-- R3 End -->								
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
	
				<!-- ***  Equipment Usage Tab Starts Here *** -->
				<div class="tabbertab" style="height:350px;overflow: auto;" >
				<H2>Equipment Usage</H2>
				<table>
				<!-- R1 Start -->
				<!-- Hidden Field (Composite PK):: log_sheet_no, equip_log_srlno -->
					<s:hidden name="logsheetEquipmentDetailEBean.log_sheet_no"/>	        
					<s:hidden name="logsheetEquipmentDetailEBean.equip_log_srlno"/>
					
					<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
					<s:hidden name="logsheetEquipmentDetailEBean.created_by" />
					<s:hidden name="logsheetEquipmentDetailEBean.created_on" />
					<s:hidden name="logsheetEquipmentDetailEBean.zone_id" />
					<s:hidden name="logsheetEquipmentDetailEBean.port_pvt_flag" value="P"/>
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.equipTypeDesc" />
						<s:textfield name="logsheetEquipmentDetailEBean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
						<s:hidden name="logsheetEquipmentDetailEBean.equip_type_cd"/>	
						<g:Lookup 
								  lookupID="lookup_allocatedEquipment"
						          fieldNames="equipTypeDesc,equip_no,resource_indent_id,equip_srl_no,specific_equip_srl_no,equip_type_cd"
								  columnNames="Equipment Type,Equipment No.,Resource Indent Id,Equipment Srl No,Specific equipment Srl No"
							      textFieldNames="logsheetEquipmentDetailEBean.equipTypeDesc,logsheetEquipmentDetailEBean.equip_no,logsheetEquipmentDetailEBean.resource_indent_id,logsheetEquipmentDetailEBean.equip_srl_no,logsheetEquipmentDetailEBean.specific_equip_srl_no,logsheetEquipmentDetailEBean.equip_type_cd"
							      actionName="LogsheetEquipmentUsageAction.action" task="lookupAllocatedEquipment" 
								  lookupTitle="Equipment Type"
							      height="200"
							      width="500"
						/>
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment No" /></td>
					<td>
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.equip_no" /> 
						<s:textfield name="logsheetEquipmentDetailEBean.equip_no" maxlength="30" size="30" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>	
				</tr>	
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Resource Indent Id" /></td>
					<td width="300">
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.resource_indent_id" />
						<s:textfield name="logsheetEquipmentDetailEBean.resource_indent_id" size="20" readonly="true" cssClass="readOnlyTextBox" />	
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Srl No" /></td>
					<td>
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.equip_srl_no" /> 
						<s:textfield name="logsheetEquipmentDetailEBean.equip_srl_no" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>	
				</tr>
				<!-- R2 End -->
				<!-- R3 Start -->
				<tr>					
					<td nowrap="nowrap" ><g:Fieldlabel text="Specific Equipment Srl No" /></td>
					<td>
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.specific_equip_srl_no" /> 
						<s:textfield name="logsheetEquipmentDetailEBean.specific_equip_srl_no" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>	
				</tr>
				<!-- R3 End -->
				<!-- R4 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Idle Flag" isRequired="true" /></td>
					<td>						
						<s:select name="logsheetEquipmentDetailEBean.idle_flag" label="Idle Flag Desc" 
						list="idleFlagDesc" listKey="key" listValue="value" headerKey="I" />				
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Reason" /></td>
					<td>
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.reasonDesc" /> 
						<s:textfield name="logsheetEquipmentDetailEBean.reasonDesc"  size="10" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="logsheetEquipmentDetailEBean.reason_cd"/>	
						<g:Lookup 
								  lookupID="lookup_ReasonDesc"
						          fieldNames="reason_desc,reason_cd"
								  columnNames="Reason"
							      textFieldNames="logsheetEquipmentDetailEBean.reasonDesc,logsheetEquipmentDetailEBean.reason_cd"
							      actionName="LogsheetEquipmentUsageAction.action" task="lookupReason" 
								  lookupTitle="Reason"
							      height="200"
							      width="230"
						/> 											
					</td>	
				</tr>
				<!-- R4 End -->	
				<!-- R5 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Quantity" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.qty" /> 
						<s:textfield name="logsheetEquipmentDetailEBean.qty" size="14" maxlength="14" /> 												
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Uom" isRequired="true" /></td>
					<td width="350">
					<s:fielderror fieldName="logsheetEquipmentDetailEBean.uomDesc" /> 
					<s:textfield name="logsheetEquipmentDetailEBean.uomDesc"  size="10" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="logsheetEquipmentDetailEBean.uom" />
					<g:Lookup 
							  lookupID="lookup_Unit_uom"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="logsheetEquipmentDetailEBean.uomDesc,logsheetEquipmentDetailEBean.uom"
						      actionName="LogsheetEquipmentUsageAction.action" task="lookupUOM" 
							  lookupTitle="Uom"
						      height="200"
						      width="230"
					     />
				</td>		
				</tr>
				<!-- R5 End -->	
								
				<!-- R6 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="From Time" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.from_time_s" /> 
						<s:textfield name="logsheetEquipmentDetailEBean.from_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'logsheetEquipmentDetailEBean.from_time_s',true,'dd-mm-yyyy')">						
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="To Time" /></td>
					<td>
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.to_time_s" /> 
						<s:textfield name="logsheetEquipmentDetailEBean.to_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'logsheetEquipmentDetailEBean.to_time_s',true,'dd-mm-yyyy')">						
					</td>	
				</tr>
				<!-- R6 End -->	
				<!-- R7 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Remarks" /></td>
					<td width="300">
						<s:fielderror fieldName="logsheetEquipmentDetailEBean.remarks" />
						<s:textarea name="logsheetEquipmentDetailEBean.remarks" rows="4" cols="25" onkeypress="return imposeTextAreaMaxLength(event, this, 100);"/>
					</td>
				</tr>
				<!-- R7 End -->									
			</table>
			
			<table width="100%">
				<tr>
				 	<td align="right">	 		
						<g:MultiEntryButton task="onOkClickForEquipmentUsageOnEditPage" buttonId="equipment.transaction.logsheetEquipmentUsage.detailtab.ok" buttonLabel="OK" gridID="equipmentUsage_grid_id" />
				
					</td>
			 	</tr>	 
		   </table>	
		
		<g:Grid tableLabel="Equipment Usage List"
	    fieldNames="resource_indent_id,equipTypeDesc,qty,uomDesc,equip_no,from_time_s,to_time_s"
		columnNames="Resource Indent Id,Equipment Type,Equipment No,Quantity,Uom,From Time,To Time"
		columnLengths="10,20,15,10,10,15,15,5"
		hyperLinkdField="equipTypeDesc" primaryKeys="log_sheet_no,equip_log_srlno"
		actionName="LogsheetEquipmentUsageAction.action" task="onGridClickForEquipmentUsageOnEditPage" 
		gridID="equipmentUsage_grid_id"
        tableHeightInPx="160" 
        
        deleteLink="LogsheetEquipmentUsageAction.action"
		deleteLinkTask="onGridDeleteClickForEquipmentUsage"
		deleteLinkToolTip="Click to Delete this Equipment Usage"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/>	
	
		</div>
		<!-- ***  Equipment usage Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.transaction.logsheetEquipmentUsage.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Equipment Usage Show Page" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>