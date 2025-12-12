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
<s:form action="EquipmentAllocationAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
		
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:150px;overflow:auto">
						<H2>Header</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>
						    <!-- R1 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Resource Indent Id" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.resource_indent_id" /> 
									<s:textfield name="bean.resource_indent_id" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Srl. No." isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.equip_srl_no" /> 
									<s:textfield name="bean.equip_srl_no" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>	
							</tr>
							<!-- R1 End -->		
							<!-- R2 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.equipTypeDesc" />
									<s:textfield name="bean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
									<s:hidden name="bean.equip_type_cd"/>	
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Sub Type" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.sub_type_desc" /> 
									<s:textfield name="bean.sub_type_desc" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" /> 
									<s:hidden name="bean.sub_type_cd"/>
								</td>	
							</tr>
							<!-- R2 End -->	
							<!-- R3 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Start Time" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.start_time_s" /> 
									<s:textfield name="bean.start_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="End Time" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.end_time_s" /> 
									<s:textfield name="bean.end_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>	
							</tr>
							<!-- R3 End -->	
							<!-- R4 Start -->	
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="VCN" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.vcn" />
									<s:textfield name="bean.vcn" size="25" readonly="true"  cssClass="readOnlyTextBox" />	
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.vesselName" /> 
									<s:textfield name="bean.vesselName" size="25" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
							</tr>
							<!-- R4 End -->
							<!-- R5 Start -->	
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.vesselNo" /> 
									<s:textfield name="bean.vesselNo" size="25" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>	
								<td nowrap="nowrap" ><g:Fieldlabel text="No of Shift" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.no_of_equip_req" /> 
									<s:textfield name="bean.no_of_equip_req" size="5" maxlength="5" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>								
							</tr>
							<!-- R5 End -->						
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
	
				<!-- ***  Equipment Tab Starts Here *** -->
				<div class="tabbertab" style="height:300px;overflow: auto;" >
				<H2>Allocation</H2>
				<table>
				<!-- R1 Start -->
				<!-- Hidden Field (Composite PK):: agdord_document_number, equip_srl_no & specific_equip_srl_no -->
					<s:hidden name="resourceEquipmentAllocationDOFDEBean.resource_indent_id"/>	        
					<s:hidden name="resourceEquipmentAllocationDOFDEBean.equip_srl_no"/>
					<s:hidden name="resourceEquipmentAllocationDOFDEBean.specific_equip_srl_no"/>
					
					
					<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
					<s:hidden name="resourceEquipmentAllocationDOFDEBean.created_by" />
					<s:hidden name="resourceEquipmentAllocationDOFDEBean.created_on" />
					<s:hidden name="resourceEquipmentAllocationDOFDEBean.zone_id" />
					<s:hidden name="allocEqEditflag"/>
				<%--
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="resourceEquipmentAllocationDOFDEBean.equipTypeDesc" />
						<s:textfield name="resourceEquipmentAllocationDOFDEBean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
						<s:hidden name="resourceEquipmentAllocationDOFDEBean.equip_type_cd"/>	
						<g:Lookup 
								  lookupID="lookup_EqDesc"
						          fieldNames="eqTypeDesc,equip_no,equip_type_cd"
								  columnNames="Equipment Type,Equipment No."
							      textFieldNames="resourceEquipmentAllocationDOFDEBean.equipTypeDesc,resourceEquipmentAllocationDOFDEBean.equip_no,resourceEquipmentAllocationDOFDEBean.equip_type_cd"
							      actionName="EquipmentAllocationAction.action" task="lookupEquipmentDesc" 
								  lookupTitle="Equipment Type"
							      height="200"
							      width="230"
						/>
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resourceEquipmentAllocationDOFDEBean.equip_no" /> 
						<s:textfield name="resourceEquipmentAllocationDOFDEBean.equip_no" size="5" maxlength="5" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>	
				</tr>
				 --%>
				<!-- R1 End -->	
				<!-- R2 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Start Time" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="resourceEquipmentAllocationDOFDEBean.start_time_s" /> 
						<s:textfield name="resourceEquipmentAllocationDOFDEBean.start_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" value="%{bean.start_time_s}" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'resourceEquipmentAllocationDOFDEBean.start_time_s',true,'dd-mm-yyyy')">						
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="End Time" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resourceEquipmentAllocationDOFDEBean.end_time_s" /> 
						<s:textfield name="resourceEquipmentAllocationDOFDEBean.end_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" value="%{bean.end_time_s}" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'resourceEquipmentAllocationDOFDEBean.end_time_s',true,'dd-mm-yyyy')">						
					</td>	
				</tr>
				<!-- R2 End -->	
				<!-- R3 Start -->
				<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Location" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="resourceEquipmentAllocationDOFDEBean.location_cd" />
						<s:textfield name="resourceEquipmentAllocationDOFDEBean.location_cd_desc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
						<s:hidden name="resourceEquipmentAllocationDOFDEBean.location_cd"/>	
						<g:Lookup 
								  lookupID="lookup_Location"
						          fieldNames="location_name,location_cd"
								  columnNames="Location"
							      textFieldNames="resourceEquipmentAllocationDOFDEBean.location_cd_desc,resourceEquipmentAllocationDOFDEBean.location_cd"
							      actionName="EquipmentAllocationAction.action" task="lookupLocationDesc" 
								  lookupTitle="Location"
							      height="200"
							      width="230"
						/>
					</td>
					<%-- 
					<td nowrap="nowrap" ><g:Fieldlabel text="Remarks" /></td>
					<td width="300">
						<s:fielderror fieldName="resourceEquipmentAllocationDOFDEBean.remarks" />
						<s:textarea name="resourceEquipmentAllocationDOFDEBean.remarks" rows="2" cols="50" onkeypress="return imposeTextAreaMaxLength(event, this, 100);"/>
					</td>
					--%>
				</tr>
				<!-- R3 End -->									
			</table>
			
			<table width="100%">
				<tr>
				 	<td align="right">	 		
						
						<g:MultiLookup
							lookupID="lookup_equipmentType"
						    fieldNames="equi_type_desc,equipment_no,equipment_type,startTime_s,endTime_s,locationdesc,locationCd"
							columnNames="Equipment Type,Equipment No"
							actionName="EquipmentAllocationAction.action" task="multiLookupEquipmentType" 
							lookupTitle="Equipment"
							height="200"
							width="850"
							buttonLabel="Check Equipment Availability"
							primaryKeys="equipment_type"
							
							paramFieldNames="Equipment Type,Start Time,End Time,Location,Location,Sub Type"
							paramLists="bean.equip_type_cd,resourceEquipmentAllocationDOFDEBean.start_time_s,resourceEquipmentAllocationDOFDEBean.end_time_s,resourceEquipmentAllocationDOFDEBean.location_cd,resourceEquipmentAllocationDOFDEBean.location_cd_desc,bean.sub_type_cd"							
						/>
					</td>
			 	</tr>	 
		   </table>	
		
		<g:Grid tableLabel="Equipment Allocation List"
		    fieldNames="equipTypeDesc,equip_no,start_time_s,end_time_s,location_cd_desc"
			columnNames="Equipment Type,Equipment No,Start Time,End Time,Location"
			columnLengths="15,20,20,20,20"
			hyperLinkdField="equipTypeDesc" primaryKeys="resource_indent_id,equip_srl_no,specific_equip_srl_no"
			actionName="EquipmentAllocationAction.action" task="onGridClickForEquipmentAllocationOnEditPage" 
			gridID="equipmentAllocation_grid_id"
	        tableHeightInPx="160" 
	        
	        deleteLink="EquipmentAllocationAction.action"
			deleteLinkTask="onGridDeleteClickForEquipmentAllocation"
			deleteLinkToolTip="Click to Delete this Equipment Allocation"
			deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/>	
	
		</div>
		<!-- ***  Equipment Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.application.equipmentAllocation.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Equipment Allocation show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>