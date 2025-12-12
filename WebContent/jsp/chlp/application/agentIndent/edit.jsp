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
	
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />

		<s:hidden name="task" value="editSave" />
		<s:hidden name="bean.indent_code" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber">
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
<!-- 						<input type=button class=calB  -->
<!-- 								onclick="g_Calendar.show(event,'bean.expected_date_of_work_s',true,'dd-mm-yyyy')"> -->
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
						      paramFieldNames="VCN,Cargo"
						      paramLists="bean.vcn,bean.cargoCd"						       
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
						<s:textfield name="bean.shift_asked_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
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
						<s:textfield name="bean.position_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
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
					<td><g:Fieldlabel text="Barge or Vessel Operation" isRequired="false" /></td>
					<td >
						<s:fielderror fieldName="bean.barge_vessel_flg" /> 
						<s:checkbox name="bean.barge_vessel_flg" disabled="true"/>
					</td>
				</tr>
				<!-- 9 -->
				
				
			
			</table>
			
			</div>
			<div class="tabbertab" id="containerTab" style="height:360px;overflow: auto;"  >
				
				<H2>Indent Detail</H2>
				<table>
					
					<!-- 1 -->
					<tr>
						<td><g:Fieldlabel text="Gang Number" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.gang_number" /> 
							<s:textfield name="detailBean.gang_number" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						<td><g:Fieldlabel text="Tally Clerk" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.tc" /> 
							<s:textfield name="detailBean.tc" size="10" maxlength="10" />
							
						</td>
					</tr>
					<!-- 1 -->
					
					<!-- 3 -->
					<tr>
						<!--  td><g:Fieldlabel text="Maistry" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.mai" /> 
							<s:textfield name="detailBean.mai" size="10" maxlength="10" />
							
						</td>-->
						
						<td><g:Fieldlabel text="Winch Man" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.wm" /> 
							<s:textfield name="detailBean.wm" size="10" maxlength="10" />
							
						</td>
						
						<td><g:Fieldlabel text="Signal Man" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.sm" /> 
							<s:textfield name="detailBean.sm" size="10" maxlength="10" />
							
						</td>
						
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr>
						
						<td><g:Fieldlabel text="Mazdoor" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.maz" /> 
							<s:textfield name="detailBean.maz" size="10" maxlength="10" />
							
						</td>
						
						
					</tr>
					<!-- 4 -->
					<!-- 4.5 -->
					<tr>
						<td><g:Fieldlabel text="Mode of Operation" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.mode_of_operation_name" />
							<s:textfield name="detailBean.mode_of_operation_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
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
							<s:textfield name="detailBean.spec_op_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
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
<!-- 						</td>		 -->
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
						       2)   ONE MAISTRY (MAI) PER VESSEL ONLY
						       <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						       3)   ONE RELIEVER PER VESSEL ONLY (FOR STEVEDORE INDENT ONLY)
					   </td>
					 </tr>  
					</table>
				   </div>
				<table width="100%">
				<tr>
					<td align="right">
		 				<!-- 
		 				<g:MultiEntryButton task="okClickEditDetail" 
		 								    buttonId="portOperation.application.importExportApplication.tab2.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="INDENT_DETAIL_GRID"/>
		 								    
		 			 	-->
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Indent Detail"
					fieldNames="gang_number,tc,wm,sm,maz"
					columnNames="Gang Number,Tally Clerk,Winch Man,Signal Man,Mazdoor"
					columnLengths="10,10,10,10,10,10,10"
					hyperLinkdField="gang_number" 
					primaryKeys="indent_code,gang_number"
					actionName="CHLPAgentIndentAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="270"
					gridID="INDENT_DETAIL_GRID"
						
			/>
			</div>
		</div>
		</div>
		<!-- 
		deleteLinkAccessID="portOperation.application.importExportApplication.tab2.grid.delete"
					deleteLink="CHLPAgentIndentAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
		 -->
		<!-- 
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.application.importExportApplication.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>
		 -->	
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
<%
Object viewMode = request.getAttribute("_PAGE_VIEW_MODE_ENABLED");
%>
<% if(viewMode != null && ((String)viewMode).equals("true")){ %>
buttonDisable();
<%} %>
function buttonDisable() 
{
	var els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='button')
	    {
	    	els[i].disabled=true;
	    	els[i].style.display='none';
	    }
	}
}
</script>
</html>