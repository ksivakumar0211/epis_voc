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
<s:form action="PvtEquipUsageDetailsAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.zone_id" />
	<s:hidden name="bean.license_id" />
	<s:hidden name="bean.ref_doc_no" />
	<s:hidden name="bean.ref_doc_date" />
	<s:hidden name="bean.period" />
	<s:hidden name="bean.inside_flag" />
	<s:hidden name="bean.location_cd" />
	<s:hidden name="bean.equip_vehicle_flag" />
	<s:hidden name="bean.remarks" />
	<s:hidden name="bean.modified_by" />
	<s:hidden name="bean.modified_on" />
		
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:130px;overflow:auto">
						<H2>In Out</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>
						    <!-- R1 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Equipment In/Out Id" /></td>
								<td width="350">									
									<s:textfield name="bean.priv_equip_in_out_id"  readonly="true" cssClass="readOnlyTextBox" />	
								</td>	
								<td nowrap="nowrap"><g:Fieldlabel text="Agent" /></td>
								<td width="350">									
									<s:textfield name="bean.agentName"  size="30" readonly="true" cssClass="readOnlyTextBox" />
									<s:hidden name="bean.agent_cd" />					
								</td>				
							</tr>
							<!-- R1 End -->		
							<!-- R2 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" /></td>
								<td width="300">									
									<s:textfield name="bean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />	
									<s:hidden name="bean.equip_type_cd" />
								</td>
							<td nowrap="nowrap"><g:Fieldlabel text="Equipment No." /></td>
								<td>									
									<s:textfield name="bean.equip_id_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>				
							</tr>
							<!-- R2 End -->	
							<!-- R3 Start -->
							<tr>				
								<td nowrap="nowrap" ><g:Fieldlabel text="In Date" /></td>
								 <td>								
								    <s:textfield name="bean.in_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" />
								</td>	
								<td nowrap="nowrap" ><g:Fieldlabel text="Out Date" /></td>
								 <td>									
								    <s:textfield name="bean.out_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" />
								</td>	
							</tr>
							<!-- R3 End -->								
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
	
				<!-- ***  Equipment Tab Starts Here *** -->
				<div class="tabbertab" style="height:300px;overflow: auto;" >
				<H2>Usage</H2>
				<table>
				<!-- R1 Start -->
				<!-- Hidden Field (Composite PK):: priv_equip_in_out_id & usage_srl_no -->
					<s:hidden name="equipmentInOutActivityEBean.priv_equip_in_out_id"/>	        
					<s:hidden name="equipmentInOutActivityEBean.usage_srl_no"/>					
					
					<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
					<s:hidden name="equipmentInOutActivityEBean.created_by" />
					<s:hidden name="equipmentInOutActivityEBean.created_on" />
					<s:hidden name="equipmentInOutActivityEBean.zone_id" />
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Location" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentInOutActivityEBean.locationName" />
						<s:textfield name="equipmentInOutActivityEBean.locationName" size="25" readonly="true" cssClass="readOnlyTextBox" />									
						<s:hidden name="equipmentInOutActivityEBean.location_cd"/>	
						<g:Lookup 
						  lookupID="location"
				          fieldNames="location_name,location_cd"
						  columnNames="Location"
					      textFieldNames="equipmentInOutActivityEBean.locationName,equipmentInOutActivityEBean.location_cd"
					      actionName="PvtEquipUsageDetailsAction.action" task="lookupLocation" 
						  lookupTitle="Location"
					      height="200"
					      width="230"
					     />
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Working Flag" /></td>
					<td>
						<s:fielderror fieldName="equipmentInOutActivityEBean.working_flag" />
						<s:select name="equipmentInOutActivityEBean.working_flag" label="WorkingFlagDesc"
							list="workingFlagDesc" listKey="key" listValue="value" headerKey="Y" readonly="true" cssClass="readOnlyTextBox" 
						/>
					</td>					
				  </tr>
				<!-- R1 End -->	
				<!-- R2 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="equipmentInOutActivityEBean.from_date_s" /> 
						<s:textfield name="equipmentInOutActivityEBean.from_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'equipmentInOutActivityEBean.from_date_s',true,'dd-mm-yyyy')">						
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="equipmentInOutActivityEBean.to_date_s" /> 
						<s:textfield name="equipmentInOutActivityEBean.to_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'equipmentInOutActivityEBean.to_date_s',true,'dd-mm-yyyy')">						
					</td>	
				</tr>
				<!-- R2 End -->													
			</table>
			
			<table width="100%">
				<tr>
				 	<td align="right">	 		
						<g:MultiEntryButton task="onOkClickForPvtEquipUsageOnEditPage" buttonId="equipment.transaction.pvtEquipUsageDetails.detailtab.ok" buttonLabel="OK" gridID="pvtEquipUsage_grid_id" />
				
					</td>
			 	</tr>	 
		   </table>	
		
		<g:Grid tableLabel="Pvt Equip Usage Details List"
	    fieldNames="locationName,workingFlagDesc,from_date_s,to_date_s"
		columnNames="Location,Working Condition,From Date,To Date"
		columnLengths="15,20,20,20,20,5"
		hyperLinkdField="locationName" primaryKeys="priv_equip_in_out_id,usage_srl_no"
		actionName="PvtEquipUsageDetailsAction.action" task="onGridClickForPvtEquipUsageOnEditPage" 
		gridID="pvtEquipUsage_grid_id"
        tableHeightInPx="160" 
        
        deleteLink="PvtEquipUsageDetailsAction.action"
		deleteLinkTask="onGridDeleteClickForPvtEquipUsage"
		deleteLinkToolTip="Click to Delete this Pvt Equip Usage Details"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/>	
	
		</div>
		<!-- ***  Equipment Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.transaction.pvtEquipUsageDetails.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Pvt Equip Usage Details" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>