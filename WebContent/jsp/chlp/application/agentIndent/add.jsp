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
	<s:form action="CHLPAgentIndentAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.levy_code" />
		
		<div align="center" >
		<div align="left" style="width:99%;overflow: auto;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
			<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Stevedore Agent" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.stevedor_agent_name" /> 
						<s:textfield name="bean.stevedor_agent_name" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.stevedor_agent" />
						<g:Lookup 
							  lookupID="lookUpStevadeorAgentHeader"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Agent"
						      textFieldNames="bean.stevedor_agent_name,bean.stevedor_agent"
						      actionName="CHLPAgentIndentAction.action" 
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
						<s:hidden name="bean.hook" />
						<g:Lookup 
							  lookupID="lookUpVcnForIndentHeader"
					          fieldNames="calinv_vcn,vessel_no,vessel_name,shipping_agent_nm,cargo_cd_desc,tran_dt_s,type_of_indent_desc,hook_point,shipping_agent,cargo_cd,type_of_indent,tran_no,tran_dt_s,hook_point"
							  columnNames="VCN,Vessel No,Vessel Name,Shipping Agent,Cargo,Transaction Date,Type of Indent"
						      textFieldNames="bean.vcn,vessel_no,bean.vessel_name,bean.sa_agent_name,bean.cargoDesc,bean.expected_date_of_work_s,bean.typeOfIndentDesc,bean.hook_point,bean.sa_agent,bean.cargoCd,bean.type_of_indent,bean.levy_cd,bean.expected_date_of_work_ss,bean.hook"
						      actionName="CHLPAgentIndentAction.action" 
						      task="lookUpVCNForIndent" 
							  lookupTitle="VCN"
						      height="200"
						      width="700"
						      paramFieldNames="Stevadore Agent"
						      paramLists="bean.stevedor_agent"
						/>
					</td>
				</tr>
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
						<s:textfield name="bean.typeOfIndentDesc" size="10"  readonly="true" cssClass="readOnlyTextBox"/>
						<!--<s:select name="bean.type_of_indent" label="Indent"
							list="typeOfIndentDesc" listKey="key" listValue="value" onchange="disableField();"/>-->
					</td>
				</tr>
				<!-- 1 -->			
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
				<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Type of Shore Operation" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.hook_point" /> 
						<s:select name="bean.hook_point" label="Reliver"
							list="hookPointDesc" listKey="key" listValue="value" headerKey="H" />
					</td>
					<td><g:Fieldlabel text="Working Zone" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.working_zone_name" /> 
						<s:textfield name="bean.working_zone_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.working_zone" />
					
				</tr>
				<!-- 7 -->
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

				<!-- 5 -->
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
					<td><g:Fieldlabel text="Number&nbsp;of&nbsp;Gang&nbsp;Demanded" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.no_of_gang_demanded" /> 
						<s:textfield name="bean.no_of_gang_demanded" size="3" maxlength="3" cssClass="rightToLeft"/>
					</td>
					
				</tr>
				<!-- 6 -->
				
				
				
				<!-- 8 -->
				<tr>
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
						      actionName="CHLPAgentIndentAction.action" 
						      task="lookUpBerth" 
							  lookupTitle="Position"
						      height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="Is Reliver" isRequired="false" /></td>
					<td >
						<s:fielderror fieldName="bean.is_reliever" /> 
						<s:select name="bean.is_reliever" label="Reliver"
							list="isReliverDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
				</tr>
				<!-- 9 -->
				<tr>
					<td><g:Fieldlabel text="Barge Operation" isRequired="false" /></td>
					<td >
						<s:fielderror fieldName="bean.barge_vessel_flg" /> 
						<s:checkbox name="bean.barge_vessel_flg" />
					</td>
				</tr>
				<!-- 9 -->
			
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="processForIndentDetail" 
		 								    buttonId="chlp.application.agentIndent.process" 
		 								    buttonLabel="Process" 
		 								    gridID="INDENT_DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			</div>
			<div class="tabbertab" id="containerTab" style="height:360px;overflow: auto;"  >
				<H2>Indent Detail</H2>
				
				<s:hidden name="detailBean.mai" />
				<s:hidden name="detailBean.maiMin" />
				<s:hidden name="detailBean.maiMax" />
				<s:hidden name="detailBean.maiDisplay" />
				<table>
					
					
					<!-- 2 -->
					<tr>
						<td><g:Fieldlabel text="Gang Number" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.gang_number" /> 
							<s:textfield name="detailBean.gang_number" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Tally Clerk" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.tc" /> 
							<s:textfield name="detailBean.tc" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="detailBean.tcMin" />
							<s:hidden name="detailBean.tcMax" />
							<s:hidden name="detailBean.tcDisplay" />
						</td>
					</tr>
					<!-- 2 -->
					
					<!-- 3 -->
					<tr>
<%-- 						<td><g:Fieldlabel text="Maistry" isRequired="false" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="detailBean.mai" />  --%>
<%-- 							<s:hidden name="detailBean.mai" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 							<s:hidden name="detailBean.maiMin" /> --%>
<%-- 							<s:hidden name="detailBean.maiMax" /> --%>
<%-- 							<s:hidden name="detailBean.maiDisplay" /> --%>
<!-- 						</td> -->
						
						<td><g:Fieldlabel text="Winch Man" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.wm" /> 
							<s:textfield name="detailBean.wm" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="detailBean.wmMin" />
							<s:hidden name="detailBean.wmMax" />
							<s:hidden name="detailBean.wmDisplay" />
						</td>
						
						<td><g:Fieldlabel text="Signal Man" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.sm" /> 
							<s:textfield name="detailBean.sm" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="detailBean.smMin" />
							<s:hidden name="detailBean.smMax" />
							<s:hidden name="detailBean.smDisplay" />
						</td>
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Mazdoor" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.maz" /> 
							<s:textfield name="detailBean.maz" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="detailBean.mazMin" />
							<s:hidden name="detailBean.mazMax" />
							<s:hidden name="detailBean.mazDisplay" />
						</td>
						
						
					</tr>
					<!-- 4 -->
					<!-- 4.5 -->
					<tr>
						<td><g:Fieldlabel text="Mode of Operation" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.mode_of_operation_name" />
							<s:textfield name="detailBean.mode_of_operation_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="detailBean.mode_of_operation_id" />
							
							<g:Lookup 
									  lookupID="lookUpMo"
							          fieldNames="mode_of_operation,mode_of_operation_id"
									  columnNames="Mode of Operation"
								      textFieldNames="detailBean.mode_of_operation_name,detailBean.mode_of_operation_id"
								      actionName="CHLPAgentIndentAction.action" 
								      task="lookUpModeOfOperation" 
									  lookupTitle="Mode of Operation"
								      height="200"
							          width="350"
						/> 
						</td>			
					
						<td><g:Fieldlabel text="Special Operation" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="detailBean.spec_op_name" />
							<s:textfield name="detailBean.spec_op_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="detailBean.spec_op_id" />
							
							<g:Lookup 
									  lookupID="lookUpSp"
							          fieldNames="special_op_desc,special_op_id"
									  columnNames="Special Operation"
								      textFieldNames="detailBean.spec_op_name,detailBean.spec_op_id"
								      actionName="CHLPAgentIndentAction.action" 
								      task="lookUpSpecialOperation" 
									  lookupTitle="Special Operation"
								      height="200"
							      	  width="350"
						/> 
						</td>		
						
							
					</tr>
					<!-- 4.5 -->
					<!-- 5 -->
					<s:hidden name="detailBean.is_dust_allow" value="N"/>
					<s:hidden name="detailBean.is_crane_allow" value="N"/>
<!-- 					<tr> -->
<%-- 						<td><g:Fieldlabel text="Is Dust Allow" isRequired="false" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="detailBean.is_dust_allow" />  --%>
<%-- 							<s:select name="detailBean.is_dust_allow" label="dustAllow" --%>
<!-- 								list="dustAllowDesc" listKey="key" listValue="value" headerKey="N" /> -->
<!-- 						</td>	 -->
					
<%-- 						<td><g:Fieldlabel text="Is Crane Allow" isRequired="false" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="detailBean.is_crane_allow" />  --%>
<%-- 							<s:select name="detailBean.is_crane_allow" label="dustAllow" --%>
<!-- 								list="craneAllowDesc" listKey="key" listValue="value" headerKey="N" /> -->
<!-- 						</td> -->
<!-- 					</tr> -->
					<!-- 5 -->
				</table>
				   <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
					<table width="100%">
				     <tr>
					   <td align="left" style='color: #C85A17; font-family: sans-serif;font-size: 10px;'>
						N.B :  1)  ONE ON BOARD SUPERVISOR (OBS) PER VESSEL ONLY 
						       <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						       2)   ONE MAISTRY (MAI) PER VESSEL ONLY (Except CJ2)
						       <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						       3)   ONE RELIEVER PER VESSEL ONLY (FOR STEVEDORE INDENT ONLY)
					   </td>
					 </tr>  
					</table>
				   </div>
				<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickAddDetail" 
		 								    buttonId="chlp.application.agentIndent.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="INDENT_DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Indent Detail"
					fieldNames="gang_number,tcDisplay,wmDisplay,smDisplay,mazDisplay"
					columnNames="Gang Number,Tally Clerk,Winch Man,Signal Man,Mazdoor"
					columnLengths="10,10,10,10,10,10,10"
					hyperLinkdField="gang_number" 
					primaryKeys="indent_code"
					actionName="CHLPAgentIndentAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="270"
					gridID="INDENT_DETAIL_GRID"
			/>
			</div>
			
			<!-- 
					deleteLinkAccessID="portOperation.application.importExportApplication.tab2.grid.delete"
					deleteLink="CHLPAgentIndentAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			 -->
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="chlp.application.agentIndent.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Indent Application Show Page" 
						     linkAccessId="chlp.application.agentIndent.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</s:form>
</body>
<script type="text/javascript">
disableField();
function disableField()
{
	var indentType=document.getElementsByName('bean.type_of_indent')[0].value;
	document.getElementById('CHLPAgentIndentAction_bean_is_reliever').disabled=true;
//	document.getElementById('CHLPAgentIndentAction_bean_type_of_indent').disabled=true;
	if(indentType=='S')
	{
		//document.getElementById('CHLPAgentIndentAction_bean_is_reliever').disabled=true;
		document.getElementsByName('bean.is_reliever')[0].value = 'N';
		document.getElementById('CHLPAgentIndentAction_bean_hook_point').disabled=false;
		document.getElementById('CHLPAgentIndentAction_detailBean_wm').disabled=true;
		document.getElementById('CHLPAgentIndentAction_detailBean_sm').disabled=true;
		//document.getElementsByName('bean.hook_point')[0].value = 'H';
		
	}
	else
	{
		//document.getElementById('CHLPAgentIndentAction_bean_is_reliever').disabled=false;
		document.getElementsByName('bean.is_reliever')[0].value = 'Y';	
		document.getElementById('CHLPAgentIndentAction_bean_hook_point').disabled=true;
		document.getElementById('CHLPAgentIndentAction_bean_is_reliever').disabled=true;
		document.getElementById('CHLPAgentIndentAction_detailBean_wm').disabled=false;
		document.getElementById('CHLPAgentIndentAction_detailBean_sm').disabled=false;	
		document.getElementsByName('bean.hook_point')[0].value = '';
	}
}
afterLookup("lookUpVcnForIndentHeader");
afterLookup("lookUpPositionHeader");
function afterLookup(lookupID)
{
	var shoreOperation=document.getElementsByName('bean.type_of_indent')[0].value;
	if(lookupID=="lookUpVcnForIndentHeader")
	{		
		if(shoreOperation=='S')
		{
			var hook=document.getElementById('CHLPAgentIndentAction_bean_hook').value;
			document.getElementsByName('bean.is_reliever')[0].value = 'N';
			
			if(hook==''){
				document.getElementById('CHLPAgentIndentAction_bean_hook_point').disabled=false;
			}else{
				document.getElementById('CHLPAgentIndentAction_bean_hook_point').disabled=true;
				document.getElementById('CHLPAgentIndentAction_bean_hook_point').value=hook;
			}
			
		}
		else 
		{
			document.getElementsByName('bean.is_reliever')[0].value = 'Y';
			document.getElementById('CHLPAgentIndentAction_bean_hook_point').disabled=true;
			
		}	
	}
	if(lookupID=="lookUpPositionHeader")
	{
		var posName=document.getElementsByName('bean.position_name')[0].value;
		if(shoreOperation=='N')
		{
			if(posName=='CJ2'){
			document.getElementsByName('bean.is_reliever')[0].value = 'N';	
			}else {
			document.getElementsByName('bean.is_reliever')[0].value = 'Y';
			}	
		}
	}
}
</script>
</html>