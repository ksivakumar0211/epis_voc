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
<s:form action="EquipmentRequisitionAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />	
	<s:hidden name="bean.zone_id" />	
		
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						<H2>Header</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>		
							<!-- R1 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Application Id" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.resource_indent_id" /> 
									<s:textfield name="bean.resource_indent_id" size="25" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Application Date" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.resource_indent_date_s" /> 
									<s:textfield name="bean.resource_indent_date_s" size="20" readonly="true"  cssClass="readOnlyTextBox"/>																	
								</td>
							</tr>
							<tr>
							    <td nowrap="nowrap"><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>								
								<td width="300">
									<s:fielderror fieldName="bean.vessel_no" /> 
									<s:textfield name="bean.vessel_no" size="25" readonly="true"  cssClass="readOnlyTextBox"/>
									<s:hidden name="bean.vcn"/>
									<s:hidden name="bean.calinv_amendment_number"/>												         
									<g:Lookup 
											  lookupID="lookup_vcn"
									          fieldNames="vessel_no,vessel_name,agent_nm,calinv_amendment_number,party_cd,calinv_vcn"
											  columnNames="Vessel Number,Vessel Name,Shipping Agent"
										      textFieldNames="bean.vessel_no,bean.vessel_name,bean.sa_agent_name,bean.calinv_amendment_number,bean.sa_agent,bean.vcn"
										      actionName="EquipmentRequisitionAction.action" task="lookupVCN" 
											  lookupTitle="VCN"
										      height="200"
										      width="700"
									/>
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.vessel_name" /> 
									<s:textfield name="bean.vessel_name" size="25" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
							</tr>
							<tr>
							    <td nowrap="nowrap"><g:Fieldlabel text="Agent Category" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.agentCategoryDesc" />
									<s:textfield name="bean.agentCategoryDesc" size="25" readonly="true"  cssClass="readOnlyTextBox" />
									<s:hidden name="bean.agent_category"/>									
									<g:Lookup 
											  lookupID="lookup_agent_category"
									          fieldNames="agent_category_desc,agent_category"
											  columnNames="Agent Category"
										      textFieldNames="bean.agentCategoryDesc,bean.agent_category"
										      actionName="EquipmentRequisitionAction.action" task="lookupAgentCategory" 
											  lookupTitle="Agent Category"
										      height="200"
										      width="250"
									/>
								</td>	
								<td nowrap="nowrap"><g:Fieldlabel text="Applying Agent" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.stevedor_agent_name" />
									<s:textfield name="bean.stevedor_agent_name" size="25" readonly="true"  cssClass="readOnlyTextBox" />
									<s:hidden name="bean.stevedor_agent"/>
									<s:hidden name="bean.sa_agent"/>
									<s:hidden name="bean.sa_agent_name"/>
									<g:Lookup 
											  lookupID="lookup_agent"
									          fieldNames="agent_nm,party_cd"
											  columnNames="Agent"
										      textFieldNames="bean.stevedor_agent_name,bean.stevedor_agent"
										      paramFieldNames="Agent Category"
						                      paramLists="bean.agent_category"
										      actionName="EquipmentRequisitionAction.action" task="lookupAgentDetail" 
											  lookupTitle="Appling Agent"
										      height="200"
										      width="500"
									/>
								</td>
								
							</tr>
							<!-- R1 End -->							
							
						
					<!-- *** Header Tab Ends Here *** -->
	
				<!-- ***  Equipment Tab Starts Here *** -->
				
				<s:hidden name="resIndEquipDetailEBean.resource_indent_id" />
				<s:hidden name="resIndEquipDetailEBean.equip_srl_no" />
				<s:hidden name="resIndEquipDetailEBean.created_on" />
				<s:hidden name="resIndEquipDetailEBean.created_by" />
				
				<!-- R1 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="resIndEquipDetailEBean.equipTypeDesc" />
						<s:textfield name="resIndEquipDetailEBean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
						<s:hidden name="resIndEquipDetailEBean.equip_type_cd"/>									
							         
						<g:Lookup 
								  lookupID="lookup_EqType"
						          fieldNames="equip_type_desc,equip_type_cd"
								  columnNames="Equipment Type"
							      textFieldNames="resIndEquipDetailEBean.equipTypeDesc,resIndEquipDetailEBean.equip_type_cd"
							      actionName="EquipmentRequisitionAction.action" task="lookupEquipmentType" 
								  lookupTitle="Equipment Type"
							      height="200"
							      width="230"
						/>
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Sub Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resIndEquipDetailEBean.sub_type_desc" /> 
						<s:textfield name="resIndEquipDetailEBean.sub_type_desc" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="resIndEquipDetailEBean.sub_type_cd"/> 
						<g:Lookup 
								  lookupID="lookup_EqSubType"
						          fieldNames="sub_type_cd"
								  columnNames="Equipment Sub Type"
							      textFieldNames="resIndEquipDetailEBean.sub_type_cd"
							      actionName="EquipmentRequisitionAction.action" task="lookupEquipmentSubType" 
							      paramLists="resIndEquipDetailEBean.equip_type_cd" 
					              paramFieldNames="Equipment Type"
								  lookupTitle="Equipment Sub Type"
							      height="200"
							      width="230"
						/>
					</td>	
				</tr>
				<!-- R1 End -->	
				
				<!-- R1 Start -->
				<tr>					
					<td nowrap="nowrap" ><g:Fieldlabel text="No of Shift/Hours/No.of Hoist" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resIndEquipDetailEBean.no_of_equip_req" /> 
						<s:textfield name="resIndEquipDetailEBean.no_of_equip_req" size="5" maxlength="5"/> 
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Basis of Requirement" isRequired="true" /></td>
					<td>
					   <s:hidden name="resIndEquipDetailEBean.start_time_s" />
					   <s:hidden name="resIndEquipDetailEBean.end_time_s" />
						<s:select name="bean.basis_of_reqrm" label="BasisOfRquirMent"
							list="basisOfRequmDescFlag" listKey="key" listValue="value" headerKey="S"
						/>
					</td>	
				</tr>
				<!-- R1 End -->	
				<!-- R2 Start -->
				<!-- tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Start Time" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resIndEquipDetailEBean.start_time_s" /> 
						<s:textfield name="resIndEquipDetailEBean.start_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'resIndEquipDetailEBean.start_time_s',true,'dd-mm-yyyy')">
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="End Time" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resIndEquipDetailEBean.end_time_s" /> 
						<s:textfield name="resIndEquipDetailEBean.end_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'resIndEquipDetailEBean.end_time_s',true,'dd-mm-yyyy')">
					</td>	
				</tr -->
				<!-- R2 End -->		
				<!-- R3 Start -->
							<tr>								
								<td nowrap="nowrap"><g:Fieldlabel text="Status" isRequired="true" /></td>
								<td>
									<s:select name="bean.status" label="Status"
										list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
									/>
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Import or Export" isRequired="true" /></td>
								<td>
									<s:select name="bean.imp_exp_flag" label="ImportExport"
										list="importExportFlag" listKey="key" listValue="value" headerKey="I"
									/>
								</td>
							</tr>
							<!-- R3 End -->									
			</table>
	
		</div>
		<!-- ***  Equipment Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.application.equipmentRequisition.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Equipment Requisition Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>