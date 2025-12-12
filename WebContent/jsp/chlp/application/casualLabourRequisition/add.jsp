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
	<s:form action="CasualLabourRequisitionAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.no_of_gang_demanded" value="1"/>
		<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Stevedore Agent" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.stevedor_agent_name" /> 
						<s:textfield name="bean.stevedor_agent_name" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.stevedor_agent" />
						<g:Lookup 
							  lookupID="lookUpStevadeorAgentHeader"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Agent"
						      textFieldNames="bean.stevedor_agent_name,bean.stevedor_agent"
						      actionName="CasualLabourRequisitionAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Stevedore Agent"
						      height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="vessel_no" />
						<s:hidden name="bean.cargoCd" />
						<s:hidden name="bean.cargoDesc" />
						<s:hidden name="bean.levy_cd" />
						
						<g:Lookup 
							  lookupID="lookUpVcnForIndentHeader"
					          fieldNames="calinv_vcn,vessel_no,vessel_name,shipping_agent_nm,cargo_cd_desc,tran_dt_s,type_of_indent_desc,shipping_agent,cargo_cd,type_of_indent,tran_no,tran_dt_s"
							  columnNames="VCN,Vessel No,Vessel Name,Shipping Agent,Cargo,Transaction Date,Type of Indent"
						      textFieldNames="bean.vcn,vessel_no,bean.vessel_name,bean.sa_agent_name,bean.cargoDesc,bean.expected_date_of_work_s,bean.typeOfIndentDesc,bean.sa_agent,bean.cargoCd,bean.type_of_indent,bean.levy_cd,bean.expected_date_of_work_ss"
						      actionName="CasualLabourRequisitionAction.action" 
						      task="lookUpVCNForIndent" 
							  lookupTitle="VCN"
						      height="200"
						      width="700"
						      paramFieldNames="Stevadore Agent"
						      paramLists="bean.stevedor_agent"
						/>
					</td>
					
					
					
				</tr>
				<!-- 1 -->			
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="16" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					</td>
					
					<td><g:Fieldlabel text="Type of Indent" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.type_of_indent" /> 
						<s:hidden name="bean.type_of_indent" />
						<s:textfield name="bean.typeOfIndentDesc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
						<!--<s:select name="bean.type_of_indent" label="Indent"
							list="typeOfIndentDesc" listKey="key" listValue="value" onchange="disableField();"/>-->
					</td>
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Shipping Agent" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.sa_agent_name" /> 
						<s:textfield name="bean.sa_agent_name" size="30" maxlength="16" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.sa_agent" />
					</td>
					
					<td><g:Fieldlabel text="Expected Date of Work" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.expected_date_of_work_s" /> 
						<s:textfield name="bean.expected_date_of_work_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
						<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.expected_date_of_work_s',false,'dd-mm-yyyy')">
						<s:hidden name="bean.expected_date_of_work_ss" />
					</td>
				</tr>
				<!-- 3 -->
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Type of Cargo" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.manning_scale_id" /> 
						<s:textfield name="bean.cargo_cd_desc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.manning_scale_id" />
						<s:hidden name="bean.cargo_cd" />
						<s:hidden name="operation" />
						<g:Lookup 
							  lookupID="lookUpCargoHeader"
					          fieldNames="cargo_cd_desc,operation_desc,manning_scale_id,cargo_cd"
							  columnNames="Type of Cargo,Operation"
						      textFieldNames="bean.cargo_cd_desc,operation,bean.manning_scale_id,bean.cargo_cd,bean.commodity_name,bean.commodity_id"
						      actionName="CHLPAgentIndentAction.action"
						      paramFieldNames="Cargo"
						      paramLists="bean.cargoCd"						       
						      task="lookUpCargo" 
							  lookupTitle="Type of Cargo"
						      height="200"
						      width="400"
						/>
					</td>
					<td><g:Fieldlabel text="Commodity" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.commodity_name" /> 
						<s:textfield name="bean.commodity_name" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.commodity_id" />
						<g:Lookup 
							  lookupID="lookUpCommodityHeader"
					          fieldNames="name_of_commodity,commodity_id"
							  columnNames="Commodity"
						      textFieldNames="bean.commodity_name,bean.commodity_id"
						      actionName="CHLPAgentIndentAction.action"
						      paramFieldNames="Type of Cargo"
						      paramLists="bean.cargo_cd"
						      task="lookUpCommodity" 
							  lookupTitle="Commodity"
						      height="200"
						      width="400"
						/>
					</td>
					
				</tr>
				<!-- 4 -->
				<!-- 7 -->
				
				<tr>
					<td><g:Fieldlabel text="Shift Asked" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.shift_asked_name" /> 
						<s:textfield name="bean.shift_asked_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.shift_asked" />
						<g:Lookup 
							  lookupID="lookUpShiftAskedHeader"
					          fieldNames="shift_name,shift_id"
							  columnNames="Shift"
						      textFieldNames="bean.shift_asked_name,bean.shift_asked"
						      actionName="CHLPAgentIndentAction.action" 
						      task="lookUpShiftAsked" 
							  lookupTitle="Shift Asked"
						      height="200"
						      width="350"
						/>
					</td>

					<td><g:Fieldlabel text="Position" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.position_name" /> 
						<s:textfield name="bean.position_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.position_cd" />
						<g:Lookup 
							  lookupID="lookUpPositionHeader"
					          fieldNames="position_name,position_cd"
							  columnNames="Position"
						      textFieldNames="bean.position_name,bean.position_cd"
						      actionName="CasualLabourRequisitionAction.action" 
						      task="lookUpBerth" 
							  lookupTitle="Position"
						      height="200"
						      width="350"
						/>
					</td>				
				
					
				</tr>
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Mode of Operation" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.mode_of_operation_name" />
						<s:textfield name="bean.mode_of_operation_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.mode_of_operation_id" />
						
						<g:Lookup 
								  lookupID="lookUpMo"
						          fieldNames="mode_of_operation,mode_of_operation_id"
								  columnNames="Mode of Operation"
							      textFieldNames="bean.mode_of_operation_name,bean.mode_of_operation_id,bean.type_of_operation,bean.no_of_casual_labour"
							      actionName="CasualLabourRequisitionAction.action" 
							      task="lookUpModeOfOperation" 
								  lookupTitle="Mode of Operation"
							      height="200"
						          width="350"
					/> 
					</td>		
					
					<td><g:Fieldlabel text="Type of Operation" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.type_of_operation" />
						<s:textfield name="bean.type_of_operation" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						
						<g:Lookup 
								  lookupID="lookUpTypeOfOp"
						          fieldNames="type"
								  columnNames="Type of Operation"
							      textFieldNames="bean.type_of_operation"
							      actionName="CasualLabourRequisitionAction.action" 
							      task="lookUpTypeOfOperation" 
								  lookupTitle="Type of Operation"
							      height="200"
						          width="350"
						          paramFieldNames="Mode od Operation"
						          paramLists="bean.mode_of_operation_id"
					/> 
					</td>		
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Quantity" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.qty" />
						<s:textfield name="bean.qty" size="10" maxlength="10" cssClass="rightToLefet"/>
						
					<td><g:Fieldlabel text="Working Zone" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.working_zone_name" /> 
						<s:textfield name="bean.working_zone_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.working_zone" />
						
				</tr>
			</table>
			<table width="100%">
				<tr>
					<td width="40%">&nbsp;</td>
					<td align="center">
		 				<g:MultiEntryButton task="processForCasualLabour" 
		 								    buttonId="chlp.application.agentIndent.process" 
		 								    buttonLabel="Process" 
		 								    gridID="INDENT_DETAIL_GRID"/>
					</td>
					<td width="40%">&nbsp;</td>
				</tr>
				<tr>
					<td width="40%">&nbsp;</td>
					<td align="center"><s:fielderror fieldName="bean.no_of_casual_labour" labelposition="right"/></td>
					<td width="40%">&nbsp;</td>
				</tr>
				<tr>
					<td width="40%">&nbsp;</td>
					<td align="center">
						<g:Fieldlabel text="No of Casual Labour" isRequired="true" />
						<s:textfield name="bean.no_of_casual_labour" size="5" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td width="40%">&nbsp;</td>
				</tr>
			</table>
		
		
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="chlp.application.casualLabourRequisition.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>
			
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Casual Labour Requisition Show Page" 
						     linkAccessId="chlp.application.casualLabourRequisition.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</s:form>
</body>
<script type="text/javascript">
// function afterLookup(lookupID)
// {
// 	if(lookupID=="lookUpStevadeorAgentHeader")
// 	{
// 		document.forms[0].elements['task'].value='checkLevy';
// 		document.forms[0].submit();
// 	}
// }
</script>
</html>