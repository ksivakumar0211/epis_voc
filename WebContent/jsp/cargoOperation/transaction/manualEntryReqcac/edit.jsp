<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Manual Entry REQCAC</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	
	<style>
		.acSpanHdr
		{
			border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
		}
		.acSpanDtl
		{
			border:1px solid;display: inline-block;margin-right:2px;
		}
		.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
	</style>

	<s:form action="ManEntryReqcacAction" method="POST"  enctype="multipart/form-data">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		
		<table>
		<s:hidden name="bean.reqcoc_document_number" />
		<s:hidden name="bean.service_category" />
		<s:hidden name="bean.conventional" />
		<s:hidden name="bean.currency_code" />
		<s:hidden name="bean.agency_type_qualifier" />
		<s:hidden name="bean.tds_deducted" />
		<s:hidden name="bean.bill_to_party" />
		<s:hidden name="bean.payment_mode" />
		<s:hidden name="bean.record_type" />
		<s:hidden name="bean.record_number" />
		<s:hidden name="bean.service_type" />
		<s:hidden name="bean.sub_service_type" />
		<s:hidden name="bean.is_charitable" />
		<s:hidden name="bean.destination_nepal_bhutan" />
		<s:hidden name="bean.zone_id" />
		<tr>
			<td width="170"><g:Fieldlabel text="Import/Export" isRequired="true" /></td>
			<td width="300">
			<s:fielderror fieldName="bean.appl_type_flag" /> 
			<s:select name="bean.appl_type_flag" label="Import/Export"
				list="applTypeFlagDesc" listKey="key" listValue="value" headerKey="I" 
				onchange="enableFobCif()"/>
			</td>
			
			<td width="170"><g:Fieldlabel text="Cargo Trade" isRequired="true" /></td>
			<td width="300">
			<s:fielderror fieldName="bean.cargo_trade" /> 
			<s:select name="bean.cargo_trade" label="Cargo Trade"
				list="cargoTradeDesc" listKey="key" listValue="value" headerKey="F" onchange="calRate();"/>
			</td>
			
			<td width="130"><g:Fieldlabel text="Ship&nbsp;Store"/></td>
			<td width="290">
			<s:fielderror fieldName="bean.ship_store_flg" /> 
			<s:select name="bean.ship_store_flg" label="Ship Store"
				list="ship_store_flgDesc" listKey="key" listValue="value" headerKey="N" />
			</td>
		</tr>
		
		
		<tr>
			<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
			<td>
			<s:fielderror fieldName="bean.vcn" /> 
			<s:textfield name="bean.vessel_number" size="15"  readonly="true" cssClass="readOnlyTextBox" 
			onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()"/>
			
			<s:hidden name="bean.vcn" />
			<%-- <s:hidden name="bean.vessel_number" /> --%>
			<g:Lookup 
				lookupID="lookUp_VCN"
				fieldNames="vessel_number,vessel_name,vcn"
				columnNames="Vessel No,Vessel Name"
				textFieldNames="bean.vessel_number,bean.vessel_name,bean.vcn"
				actionName="ManEntryReqcacAction.action" 
				task="lookUpVCN" 
				lookupTitle="Vessel"
				height="350"
				width="470"
			/>
			</td>
			
			<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
			<td>
				<s:textfield name="bean.vessel_name" size="29" maxlength="14" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
			</td>
			
			<%-- <td width="150"><g:Fieldlabel text="Agency" isRequired="true"/></td> --%>
			<td><g:Fieldlabel text="CHA&nbsp;Agent" isRequired="true"/></td>
			<td>
			<s:fielderror fieldName="bean.agency_code" /> 
			<s:textfield name="bean.agentNameDesc" size="20" onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
			<s:hidden name="bean.agency_code" />
			<s:hidden name="bean.pcsAgentName" />
			<g:Lookup 
				lookupID="lookUp_Agency"
				fieldNames="agent_nm,party_cd,pcs_party_cd"
				columnNames="CHA Agent,Agency Code"
				textFieldNames="bean.agentNameDesc,bean.agency_code,bean.pcsAgentName"
				actionName="ManEntryReqcacAction.action" 
				task="lookUpAgency" 
				lookupTitle="CHA Agent"
				height="300"
				width="500"
			/>
			</td>
		</tr>
			
		<tr>
			<%-- <td><g:Fieldlabel text="Consignee/Exporter Name" isRequired="true" /></td> --%>
			<td><g:Fieldlabel text="Consignee" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.consigneeExporterName" />
				<s:textfield name="bean.consigneeExporterName" size="22" 
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
				<s:hidden name="bean.consignee_exporter_code" />
				
				<g:Lookup 
						  lookupID="lookUpConsigneeCode"
				          fieldNames="consign_name,consignee_code"
						  columnNames="Consignee"
					      textFieldNames="bean.consigneeExporterName,bean.consignee_exporter_code"
					      actionName="ManEntryReqcacAction.action" 
					      task="lookUpConsignee" 
						  lookupTitle="Consignee"
					      height="300"
					      width="400"
				/>
			</td>
				
			<%-- <td><g:Fieldlabel text="Port&nbsp;of&nbsp;Origin/Destination" isRequired="false" /></td> --%>
			<td><g:Fieldlabel text="Origin/Destination" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.orgDesPortName" />
				<s:textfield name="bean.orgDesPortName" size="25" 
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
				<s:hidden name="bean.org_des_port" />
				<s:hidden name="bean.org_des_country" />
				<s:hidden name="bean.org_des_country_name" />
				<s:hidden name="manPortCode" />
				
				<%-- <g:Lookup 
				  lookupID="lookUpPort"
		          fieldNames="port_nm,port_cd,country_cd"
				  columnNames="Origin/Destination,prt cd,cntr cd"
			      textFieldNames="bean.orgDesPortName,bean.org_des_port,bean.org_des_country"
			      actionName="ManEntryReqcacAction.action" 
			      task="lookUpPort" 
				  lookupTitle="Origin/Destination"
			      height="200"
			      width="350"
				/> --%>
	<!-- New type Lov has been added on 03.04.2013,as instructed by Suman da. -->			
				<%-- <s:textfield name="bean.org_des_country_name" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> --%>
			<!-- <input type="button" 
	onclick="loadLookup('ManEntryReqcacAction.action?task=lookupPortNm','bean.org_des_port,bean.orgDesPortName,bean.org_des_country')" value="..."> --> 
	
	<input type="button" 
		onclick="loadLookup('ManEntryReqcacAction.action?task=lookupPortNm','bean.orgDesPortName,manPortCode,bean.org_des_country_name,bean.org_des_port,bean.org_des_country')" value="...">
		
		<!-- <input type="button" 
		onclick="loadLookup('WharfageChargesCargoAction.action?task=lookupPortNm','bean.org_des_port_name,manPortCode,bean.org_des_country_name,bean.org_des_port,bean.org_des_country')" value="..."> -->
		
			</td>
			
			
			<%-- <td width="150"><g:Fieldlabel text="Commodity Description" isRequired="true"/></td> --%>
			<td><g:Fieldlabel text="Cargo Name" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.comm_code" /> 
				<s:textfield name="bean.hsCommDesc" size="20" 
												onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
				<s:hidden name="bean.comm_code" />
				<g:Lookup 
					lookupID="lookUp_CommodityCode"
					fieldNames="actual_cargo_desc,uomDesc,cargo_cd,uom_cd"
					columnNames="Cargo Name,UOM for Quantity"
					textFieldNames="bean.hsCommDesc,bean.uom2Desc,bean.comm_code,bean.uom_2"
					actionName="ManEntryReqcacAction.action" 
					task="lookUpCommodityCode" 
					lookupTitle="Cargo Name"
					height="300"
					width="400"
				/>			
			</td>
		</tr>
			
		<tr>
			<td><g:Fieldlabel text="Shut Out" isRequired="false"/></td>
			<td>
			<s:fielderror fieldName="bean.shut_out" /> 
			<s:select name="bean.shut_out" label="Shut Out"
				list="shutOutDesc" listKey="key" listValue="value" headerKey="N" onchange="changeExportNo()"/>
			</td>
			
			<td>
				<div id='magicDiv_exportAppl_div_Y1' style='display:none'>
				<g:Fieldlabel text="Old&nbsp;Export&nbsp;Appl.&nbsp;No." isRequired="true"/>
				</div>
				
				<div id='magicDiv_exportAppl_div_N1' style='display:none'>
				<g:Fieldlabel text="Old&nbsp;Export&nbsp;Appl.&nbsp;No." isRequired="false"/>
				</div>
			</td>
			<td>
				<s:fielderror fieldName="bean.old_ia_ea_no" /> 
				<s:textfield name="bean.old_ia_ea_no" size="25" onMouseover="showTextToolTip(this.value, 150)" onMouseout="hideTextToolTip()" />
				<s:hidden name="bean.old_ia_ea_vessel_name" />
				<s:hidden name="bean.old_ia_ea_cargo_desc" />
				
				<g:Lookup 
					lookupID="lookUp_ExportAppl"
					fieldNames="ia_ea_no,vessel_name,cargo_desc"
					columnNames="Old Export Appl. No.,Vessel Name,Cargo Description"
					textFieldNames="bean.old_ia_ea_no,bean.old_ia_ea_vessel_name,bean.old_ia_ea_cargo_desc"
					actionName="ManEntryReqcacAction.action" 
					task="lookUpExportAppl" 
					lookupTitle="Old Export Appl. No."
					height="400"
					width="700"
				/>
			</td>
		</tr>
		
		<tr>	
			<td><g:Fieldlabel text="IGM No & Date" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.igm_no" /> 
				<s:textfield name="bean.igm_no" tabindex="1" size="8" maxlength="7" cssClass="rightToLeft"/>
				
				<s:textfield name="bean.igm_date_s" size="12" readonly="true" cssClass="readOnlyTextBox"/>  
				<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')" id="igmDt">
			</td>
			
			<td><g:Fieldlabel text="SB/BOE&nbsp;Number" /></td>
			<td>
				<s:fielderror fieldName="bean.sb_number" /> 
				<s:textfield name="bean.sb_number" tabindex="2" size="15" maxlength="10" cssClass="rightToLeft"/>
			</td>
			
			<td><g:Fieldlabel text="SB/BOE&nbsp;Date" /></td>
			<td>
				<s:fielderror fieldName="bean.sb_date_s" /> 
				<s:textfield name="bean.sb_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>  
				<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.sb_date_s',true,'dd-mm-yyyy')" id="SBDt">
			</td>
		</tr>
		
		<tr>
			<td>
				<s:if test='bean == null || bean.appl_type_flag == null || bean.appl_type_flag == "I"'>
				    <g:Fieldlabel text="BL&nbsp;Number" isRequired="true" />			
				</s:if>
				<s:if test='bean.appl_type_flag != "I"'>
				    <g:Fieldlabel text="BL&nbsp;Number" isRequired="false" />			
				</s:if>
			<td>
				<s:fielderror fieldName="bean.bl_no" /> 
				<s:textfield name="bean.bl_no" tabindex="5" size="12"  maxlength="16" cssClass="rightToLeft"/>
			</td>
			<td>
				<s:if test='bean == null || bean.appl_type_flag == null || bean.appl_type_flag == "I"'>
				    <g:Fieldlabel text="BL&nbsp;Date" isRequired="true" />			
				</s:if>
				<s:if test='bean.appl_type_flag != "I"'>
				    <g:Fieldlabel text="BL&nbsp;Date" isRequired="false" />			
				</s:if>
			</td>
			<td>
				<s:fielderror fieldName="bean.bl_date_s" /> 
				<s:textfield name="bean.bl_date_s" size="12" readonly="true" cssClass="readOnlyTextBox"/>  
				<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.bl_date_s',false,'dd-mm-yyyy')" id="blDate">
			</td>
		</tr>
					
		<tr>	
			<td><g:Fieldlabel text="IGM&nbsp;Line&nbsp;No" /></td>
			<td>
				<s:fielderror fieldName="bean.line_no" /> 
				<s:textfield name="bean.line_no" tabindex="3" size="12" maxlength="7" cssClass="rightToLeft"/>
			</td>
		
			<td><g:Fieldlabel text="IGM&nbsp;Sub&nbsp;Line&nbsp;No" /></td>
			<td>
				<s:fielderror fieldName="bean.sub_line_no" /> 
				<s:textfield name="bean.sub_line_no" tabindex="4" size="12" maxlength="7" cssClass="rightToLeft"/>
			</td>
		</tr>
		
		
		<tr>
			<%-- <td width="150"><g:Fieldlabel text="Quantity" /></td> --%>
			<td><g:Fieldlabel text="Quantity&nbsp;(UOM)" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.quantity_2" /> 
				<s:textfield name="bean.quantity_2" tabindex="5" size="12"  maxlength="16" cssClass="rightToLeft" onblur="getQuantityInMetricTon()"/>
				
				<s:textfield name="bean.uom2Desc" size="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
				<s:hidden name="bean.uom_2" />
			</td>
			<!-- Two fields merged on 28.03.2013. -->
		
			<%-- <td width="150"><g:Fieldlabel text="Quantity (In Tonnes)" /></td> --%>
			<td><g:Fieldlabel text="Quantity&nbsp;(MT)" /></td>
			<td>
				<s:fielderror fieldName="bean.quantity_1" /> 
				<s:textfield name="bean.quantity_1" size="20"  maxlength="16" cssClass="rightToLeft"/>
				<%-- <g:Fieldlabel text="in tons" /> --%>
			</td>
			
			<td><g:Fieldlabel text="No&nbsp;of&nbsp;Packages" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.no_of_pkg" />
				<s:textfield name="bean.no_of_pkg" tabindex="6" size="16" maxlength="12" cssClass="rightToLeft" /> 
			</td>
		</tr>
		
		<tr>
			<td>
				<div id='magicDiv_manVehicleType_div_I1' style='display:none'>
				<g:Fieldlabel text="Cargo CIF Value"  isRequired="true" />
				</div>
			
				<div id='magicDiv_manVehicleType_div_E1' style='display:none'>
				<g:Fieldlabel text="Cargo FOB Value" isRequired="true"  />
				</div>
				
				<div id='magicDiv_manVehicleType_div_T1' style='display:none'>
				<g:Fieldlabel text="Cargo FOB Value" isRequired="true"  />
				</div>
			</td>
			
			<td>
				<div id='magicDiv_manVehicleType_div_I2' style='display:none'>
				<s:fielderror fieldName="bean.cargo_value_cif" /> 
				<s:textfield name="bean.cargo_value_cif" tabindex="7" size="20"  maxlength="16" cssClass="rightToLeft"
									onblur="newCalculation()" />
				</div>
			
				<div id='magicDiv_manVehicleType_div_E2' style='display:none'>
				<s:fielderror fieldName="bean.cargo_value_fob" /> 
				<s:textfield name="bean.cargo_value_fob" tabindex="7" size="20"  maxlength="16" cssClass="rightToLeft"
									onblur="newCalculation()" />
				</div>
				
				<div id='magicDiv_manVehicleType_div_T2' style='display:none'>
				<s:fielderror fieldName="bean.transhp_cargo_value_cif" /> 
				<s:textfield name="bean.transhp_cargo_value_cif" tabindex="7" size="20"  maxlength="16" cssClass="rightToLeft"
									onblur="newCalculation()" />
				</div>
			</td>
			
			<td><g:Fieldlabel text="Rate" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.rate" />
				<s:textfield name="bean.rate" size="15" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Hazardous" isRequired="true"/></td>
			<td>
			<s:fielderror fieldName="bean.hazardous_flag" /> 
			<s:select name="bean.hazardous_flag" label="Hazardous"
				list="hazardousFlagDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
		</tr>
		
		
		<tr>
			<td><g:Fieldlabel text="Wharfage&nbsp;Amount" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.assessed_amount" />
				<s:textfield name="bean.assessed_amount" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Service&nbsp;Tax" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.service_tax" />
				<s:textfield name="bean.service_tax" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Total Amount" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.total_amount" />
				<s:textfield name="bean.total_amount" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Consignor" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.consignor" />
				<s:textarea name="bean.consignor" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 100);" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
		
		</tr>
		
		
		</table>
		
		<table>
				<tr>
					<td>
						<g:Fieldlabel text="IGM / Shipping Bill Document" isRequired="false" />
					</td>
					<td>
						<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.igmsbd"/>']])"  >
						 	<s:property value="bean.igmsbd"/>
						</a>
						<s:hidden name="bean.igmsbd"/>
						<s:fielderror fieldName="bean.igmsbdDoc_msg" />
					</td>
					<td>
						<g:Fieldlabel text="Bill Of Entry / LEO Document" isRequired="false" />
					</td>
					<td>
						<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.boeleod"/>']])"  >
						 	<s:property value="bean.boeleod"/>
						</a>
						<s:hidden name="bean.boeleod"/>
						<s:fielderror fieldName="bean.boeleodDoc_msg" />    
					</td>
					<td>
						<g:Fieldlabel text="Invoice Document" isRequired="false" />
					</td>
					<td>
						<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.invod"/>']])"  >
						 	<s:property value="bean.invod"/>
						</a>
						<s:hidden name="bean.invod"/>
						<s:fielderror fieldName="bean.invodDoc_msg" /> 
					</td>
					<td>
						<g:Fieldlabel text="Packing List Document" isRequired="false" />
					</td>
						<td>
						<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.pld"/>']])"  >
						 	<s:property value="bean.pld"/>
						</a>
						<s:hidden name="bean.pld"/>
						<s:fielderror fieldName="bean.pldDoc_msg" />
					</td>
					<td>
						<g:Fieldlabel text="Any Other Document" isRequired="false" />
					</td>
					<td>
						<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.aod"/>']])"  >
						 	<s:property value="bean.aod"/>
						</a>
						<s:hidden name="bean.aod"/>
						<s:fielderror fieldName="bean.aodDoc_msg" />
					</td>
				</tr>
		</table>	
		<!-- Header Ends -->
			
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="cargoOperation.transaction.manualEntryReqcac.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	   
				<a href="javascript:openReport();">IGM/Shipping Bill Report</a>       
				
			</td>
		</tr>
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Request for Wharfage Charge Assessment Show" 
						     linkAccessId="cargoOperation.transaction.manualEntryReqcac.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
	<script type="text/javascript"  language="javascript">
		//magicDiv("bean.appl_type_flag",false,"I","manVehicleType_div"); //Initially the fields won't appear.
		
		enableFobCif();
		function enableFobCif(){
			
			var flag = document.forms[0].elements['bean.appl_type_flag'].value;
			
			if(flag=='E'){
				magicDiv("bean.appl_type_flag",false,"E","manVehicleType_div"); 
			}else if(flag=='I'){
				magicDiv("bean.appl_type_flag",false,"I","manVehicleType_div");
			}else if(flag=='T'){
				magicDiv("bean.appl_type_flag",false,"T","manVehicleType_div");
			}
			
			//document.forms[0].elements['task'].value = 'calculateRate';
	    	//document.forms[0].submit();
		}
		
		function openReport(params,task)
		{ 
			var purpose=document.getElementsByName('bean.appl_type_flag')[0].value;
			
			var igm=document.getElementsByName('bean.igm_no')[0].value;
			var igmDate=document.getElementsByName('bean.igm_date_s')[0].value;
			
			var sb=document.getElementsByName('bean.sb_number')[0].value;
			var sbDate=document.getElementsByName('bean.sb_date_s')[0].value;
			
			var flag=false;
			if(purpose=='I' || purpose=='T')
			{
				if(igm=='')
				{
					alert("IGM No is Required.");
				}
				else if(igmDate=='')
				{
					alert("IGM Date is Required.");
				}
				else
				{
					flag=true;
//					document.forms[0].elements['task'].value='customDocumentReport';
//					document.forms[0].submit();
				}
			}
			if(purpose=='E')
			{
				if(sb=='')
				{
					alert("Shipping Bill No is Required.");
				}
				else if(sbDate=='')
				{
					alert("Shipping Bill Date is Required.");
				}
				else
				{
					flag=true;
//					document.forms[0].elements['task'].value='customDocumentReport';
//					document.forms[0].submit();
				}
			}
			
		    if(flag)
		    {
		    	 var vwid=900;	
		    	 var vhth=500;
		    	
		    	
		    	 var v_width=1000;
		    	 var v_height=1000;
		    	 var v_left=20;
		    	 var v_top=50;
		    	 g_widht=vwid;
		    	 g_height=vhth;
		    	 g_lookupID='popupID';
		    	 popupMessage('popUpDiv_popupID',v_width,v_height,v_left,v_top);
		    	  
		    	 if(document.getElementById('lookupfrm')!=null)
		    	 {
		    	   return;
		    	 }
		    	
		    	var newdiv = document.getElementById('popUpDiv_popupID');
			
			    var ss="";
			
			    ss=ss+"<table>";
			    ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
				ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
				
				ss=ss+"<span align='right'>";
				ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
				ss=ss+"</span>";
				ss=ss+"</div>";// new add
				ss=ss+"</td></tr>";
				ss=ss+"<tr><td>";
			    
			    ss=ss+"<div style='overflow:auto'>";
				ss=ss+"<iframe src=\""+contextPath+"/jsp/portOperation/agent/application/importExportApplication/customDocumentReport.jsp?purpose="+purpose+"&igm="+igm+"&igmDate="+igmDate+"&sb="+sb+"&sbDate="+sbDate+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
				ss=ss+"</div>";
				ss=ss+"</td></tr>";
			    ss=ss+"</table>";
			    
				newdiv.innerHTML = ss;
			    document.body.appendChild(newdiv);
		    }
			
		}
	</script>
	<script>
		magicDiv("bean.shut_out",false,"N","exportAppl_div");		//added on 08.04.2013.
		
		function changeExportNo(){
			
			//var category = document.getElementsByName("bean.category")[0].value;
			magicDiv("bean.shut_out",false,"Y","exportAppl_div");
		}
		load();
		function load(){
			
			var ass_amt = document.getElementsByName("bean.assessed_amount")[0].value;
			var st = document.getElementsByName("bean.service_tax")[0].value;
			var tot_amt =document.getElementsByName("bean.total_amount")[0].value;
			var rate = document.getElementsByName("bean.rate")[0].value;
			//DecimalFormat dcmFormat= new DecimalFormat("#0");	//added on 13.05.2013,by prosenjit.
			document.getElementsByName("bean.assessed_amount")[0].value = parseFloat(ass_amt).toFixed(0);
			document.getElementsByName("bean.service_tax")[0].value = parseFloat(st).toFixed(0);
			document.getElementsByName("bean.total_amount")[0].value = parseFloat(tot_amt).toFixed(0);
			document.getElementsByName("bean.rate")[0].value = parseFloat(rate).toFixed(0);
			
		}
	</script>
<script>
	/* onLoadImpExpFlag();
	function onLoadImpExpFlag(){
		var exImFlg = document.forms[0].elements['bean.appl_type_flag'].value;
		if(exImFlg == 'I'){
			document.forms[0].elements['bean.igm_no'].readOnly = false;
			document.forms[0].elements['bean.igm_no'].className = 'rightToLeft';
			
			var elem = document.getElementById("igmDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['bean.line_no'].readOnly = false;
			document.forms[0].elements['bean.line_no'].className = 'rightToLeft';
			
			document.forms[0].elements['bean.sub_line_no'].readOnly = false;
			document.forms[0].elements['bean.sub_line_no'].className = 'rightToLeft';
			
			document.forms[0].elements['detailBean.cargo_value_cif'].readOnly = false;
			document.forms[0].elements['detailBean.cargo_value_cif'].className = 'rightToLeft';
			
			document.forms[0].elements['bean.sb_number'].readOnly = true;
			document.forms[0].elements['bean.sb_number'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.sb_number'].value = '';
			
			var elem = document.getElementById("SBDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.sb_date_s'].value = '';
			
			document.forms[0].elements['bean.rotation_number'].readOnly = true;
			document.forms[0].elements['bean.rotation_number'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.rotation_number'].value = '';
			
			var elem = document.getElementById("rotationDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.rotation_date_s'].value = '';
			
			document.forms[0].elements['detailBean.cargo_value_fob'].readOnly = true;
			document.forms[0].elements['detailBean.cargo_value_fob'].className = 'readOnlyTextBox';
			document.forms[0].elements['detailBean.cargo_value_fob'].value = '';
		}else if(exImFlg == 'E'){
			document.forms[0].elements['bean.igm_no'].readOnly = true;
			document.forms[0].elements['bean.igm_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.igm_no'].value = '';
			
			var elem = document.getElementById("igmDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.igm_date_s'].value = '';
			
			document.forms[0].elements['bean.line_no'].readOnly = true;
			document.forms[0].elements['bean.line_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.line_no'].value = '';
			
			document.forms[0].elements['bean.sub_line_no'].readOnly = true;
			document.forms[0].elements['bean.sub_line_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.sub_line_no'].value = '';
			
			document.forms[0].elements['detailBean.cargo_value_cif'].readOnly = true;
			document.forms[0].elements['detailBean.cargo_value_cif'].className = 'readOnlyTextBox';
			document.forms[0].elements['detailBean.cargo_value_cif'].value = '';
			
			document.forms[0].elements['bean.sb_number'].readOnly = false;
			document.forms[0].elements['bean.sb_number'].className = 'rightToLeft';
			
			var elem = document.getElementById("rotationDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['bean.rotation_number'].readOnly = false;
			document.forms[0].elements['bean.rotation_number'].className = 'rightToLeft';
			
			var elem = document.getElementById("SBDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['detailBean.cargo_value_fob'].readOnly = false;
			document.forms[0].elements['detailBean.cargo_value_fob'].className = 'rightToLeft';
		}
	}
	function ImExFlagChanged(){
		var exImFlg = document.forms[0].elements['bean.appl_type_flag'].value;
		if(exImFlg == 'I'){
			document.forms[0].elements['bean.igm_no'].readOnly = false;
			document.forms[0].elements['bean.igm_no'].className = 'rightToLeft';
			
			var elem = document.getElementById("igmDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['bean.line_no'].readOnly = false;
			document.forms[0].elements['bean.line_no'].className = 'rightToLeft';
			
			document.forms[0].elements['bean.sub_line_no'].readOnly = false;
			document.forms[0].elements['bean.sub_line_no'].className = 'rightToLeft';
			
			document.forms[0].elements['detailBean.cargo_value_cif'].readOnly = false;
			document.forms[0].elements['detailBean.cargo_value_cif'].className = 'rightToLeft';
			
			document.forms[0].elements['bean.sb_number'].readOnly = true;
			document.forms[0].elements['bean.sb_number'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.sb_number'].value = '';
			
			var elem = document.getElementById("SBDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.sb_date_s'].value = '';
			
			document.forms[0].elements['bean.rotation_number'].readOnly = true;
			document.forms[0].elements['bean.rotation_number'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.rotation_number'].value = '';
			
			var elem = document.getElementById("rotationDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.rotation_date_s'].value = '';
			
			document.forms[0].elements['detailBean.cargo_value_fob'].readOnly = true;
			document.forms[0].elements['detailBean.cargo_value_fob'].className = 'readOnlyTextBox';
			document.forms[0].elements['detailBean.cargo_value_fob'].value = '';
		}else{
			document.forms[0].elements['bean.igm_no'].readOnly = true;
			document.forms[0].elements['bean.igm_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.igm_no'].value = '';
			
			var elem = document.getElementById("igmDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.igm_date_s'].value = '';
			
			document.forms[0].elements['bean.line_no'].readOnly = true;
			document.forms[0].elements['bean.line_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.line_no'].value = '';
			
			document.forms[0].elements['bean.sub_line_no'].readOnly = true;
			document.forms[0].elements['bean.sub_line_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.sub_line_no'].value = '';
			
			document.forms[0].elements['detailBean.cargo_value_cif'].readOnly = true;
			document.forms[0].elements['detailBean.cargo_value_cif'].className = 'readOnlyTextBox';
			document.forms[0].elements['detailBean.cargo_value_cif'].value = '';
			
			document.forms[0].elements['bean.sb_number'].readOnly = false;
			document.forms[0].elements['bean.sb_number'].className = 'rightToLeft';
			
			var elem = document.getElementById("rotationDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['bean.rotation_number'].readOnly = false;
			document.forms[0].elements['bean.rotation_number'].className = 'rightToLeft';
			
			var elem = document.getElementById("SBDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['detailBean.cargo_value_fob'].readOnly = false;
			document.forms[0].elements['detailBean.cargo_value_fob'].className = 'rightToLeft';
		}
		
	} */
	$(document).ready(function(){

		setAutoComplete('ManEntryReqcacAction.action','lookUpAutoAgency','bean.agentNameDesc,bean.agency_code,bean.pcsAgentName',1, 'CHA Agent,200,Agency Code,100', null);
		setAutoComplete('ManEntryReqcacAction.action','lookUpAutoConsignee','bean.consigneeExporterName,bean.consignee_exporter_code',1, 'Consignee,300', null);
		setAutoComplete('ManEntryReqcacAction.action','lookupAutoPortNm','bean.orgDesPortName,manPortCode,bean.org_des_country_name,bean.org_des_port,bean.org_des_country',1, 'Port Name,200,Port Code,100,Country,200', null);
		setAutoComplete('ManEntryReqcacAction.action','lookUpAutoCommodityCode','bean.hsCommDesc,bean.uom2Desc,bean.comm_code,bean.uom_2',1, 'Cargo Name,200,UOM,100', null);
		setAutoComplete('ManEntryReqcacAction.action','lookUpAutoExportAppl','bean.old_ia_ea_no,bean.old_ia_ea_vessel_name,bean.old_ia_ea_cargo_desc',1, 'Old Export Appl. No.,150,Vessel Name,200,Cargo Description,200', null);
	});
</script>
</html>