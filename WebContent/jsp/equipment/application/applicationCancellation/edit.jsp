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
<s:form action="ApplicationCancellationAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.resource_indent_id" />
	<s:hidden name="bean.resource_indent_date" />
	<s:hidden name="bean.zone_id" />
	<s:hidden name="bean.approved_reject_by" />
	<s:hidden name="bean.approved_reject_on" />
	<s:hidden name="bean.rejection_reason" />
	<s:hidden name="bean.calinv_amendment_number"/>	
	<s:hidden name="bean.basis_of_reqrm"/>
		
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:250px;overflow:auto">
						<H2>Header</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>		
							<!-- R1 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="VCN" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.vcn" />
									<s:textfield name="bean.vcn" size="25" readonly="true"  cssClass="readOnlyTextBox" />	
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.vessel_name" /> 
									<s:textfield name="bean.vessel_name" size="25" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
							</tr>
							<!-- R1 End -->	
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.vessel_no" /> 
									<s:textfield name="bean.vessel_no" size="25" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Agent Category" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.agentCategoryDesc" /> 
									<s:textfield name="bean.agentCategoryDesc" size="25" readonly="true"  cssClass="readOnlyTextBox"/> 
									<s:hidden name="bean.agent_category"/>
								</td>
							</tr>
							
							<!-- R2 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Applying Agent" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.stevedor_agent_name" />
									<s:textfield name="bean.stevedor_agent_name" size="25" readonly="true"  cssClass="readOnlyTextBox" />
									<s:hidden name="bean.stevedor_agent"/>
									<s:hidden name="bean.sa_agent"/>
									<s:hidden name="bean.sa_agent_name"/>
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Import or Export" isRequired="true" /></td>
								<td>
								  <s:textfield name="bean.importExportDesc" size="25" readonly="true"  cssClass="readOnlyTextBox" />	
								  <s:hidden name="bean.imp_exp_flag"/>								
								</td>
							</tr>
							<!-- R2 End -->	
							<!-- R3 Start -->
							<tr>
							    <td nowrap="nowrap" ><g:Fieldlabel text="Basis of Requirement" isRequired="true" /></td>
								<td>
								   <s:fielderror fieldName="bean.basisOfReqrmDesc" />
								   <s:textfield name="bean.basisOfReqrmDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Cancellation Date" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.cancel_date_by_agent_s" />
									<s:textfield name="bean.cancel_date_by_agent_s" size="25" readonly="true"  cssClass="readOnlyTextBox" value="%{sysDate}" />
								</td>								
							</tr>
							<!-- R3 End -->	
							<!-- R4 Start -->
							<tr>
							    <td nowrap="nowrap"><g:Fieldlabel text="Status" isRequired="true" /></td>
								<td>								  	
								  <s:select label="Status" list="cancellationFlag" listKey="key" listValue="value" headerKey="T" disabled="true" />
								  <s:hidden name="bean.status" value="T" />								
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Cancel Reason" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.cancel_reason" />
									<s:textarea name="bean.cancel_reason" rows="4" cols="50" onkeypress="return imposeTextAreaMaxLength(event, this, 200);"/>
								</td>
							</tr>
							<!-- R4 End -->	
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
	
				<!-- ***  Equipment Tab Starts Here *** -->
				<div class="tabbertab" style="height:320px;overflow: auto;" >
				<H2>Equipment</H2>
				<table>
				<!-- R1 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="resIndEquipDetailEBean.equipTypeDesc" />
						<s:textfield name="resIndEquipDetailEBean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
						<s:hidden name="resIndEquipDetailEBean.equip_type_cd"/>	
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Sub Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resIndEquipDetailEBean.sub_type_desc" /> 
						<s:textfield name="resIndEquipDetailEBean.sub_type_desc" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" /> 
						<s:hidden name="resIndEquipDetailEBean.sub_type_cd"/>
					</td>	
				</tr>
				<!-- R1 End -->	
				<!-- R1 Start -->
				<tr>					
					<td nowrap="nowrap" ><g:Fieldlabel text="No of Shift" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resIndEquipDetailEBean.no_of_equip_req" /> 
						<s:hidden name="resIndEquipDetailEBean.start_time_s" />
					    <s:hidden name="resIndEquipDetailEBean.end_time_s" />
						<s:textfield name="resIndEquipDetailEBean.no_of_equip_req" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>	
				</tr>
				<!-- R1 End -->	
				<!-- R2 Start -->
				<!-- tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Start Time" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resIndEquipDetailEBean.start_time_s" /> 
						<s:textfield name="resIndEquipDetailEBean.start_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="End Time" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="resIndEquipDetailEBean.end_time_s" /> 
						<s:textfield name="resIndEquipDetailEBean.end_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
					</td>	
				</tr  -->
				<!-- R2 End -->										
			</table>	
		
		<g:Grid tableLabel="Equipment Application List"
	    fieldNames="equipTypeDesc,sub_type_desc,no_of_equip_req"
		columnNames="Equipment Type,Equipment Sub Type,No of Shift"
		columnLengths="40,40,20"
		hyperLinkdField="equipTypeDesc" primaryKeys="resource_indent_id,equip_srl_no,status"
		actionName="ApplicationCancellationAction.action" task="onGridClickForApplicationCancellationOnEditPage" 
		gridID="equipmentCancellation_grid_id"
        tableHeightInPx="160" 
		/>	
	
		</div>
		<!-- ***  Equipment Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.application.applicationCancellation.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Application Cancellation show page" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>