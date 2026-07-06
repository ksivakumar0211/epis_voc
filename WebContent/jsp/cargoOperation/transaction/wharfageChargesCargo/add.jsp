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
	
	
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	
	<style>
		.headings {font-family: "Segoe UI Web Semibold","Segoe UI Web Regular","Segoe UI","Segoe UI Symbol","Helvetica Neue",Arial;
	    		font-weight: bold; color: #3E6599; font-size: 12pt}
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

	<s:form action="WharfageChargesCargoAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div class="tabbertab" style="height: 450px; overflow: auto;border-width: 1px; border-style: solid; border-color: #3E6599">
			<table width="100%">
				<tr>
					<td width="250"><g:Fieldlabel text="Cargo/Container" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo_cont_type" /> 
						<s:select name="bean.cargo_cont_type" label="Cargo Type"
							list="cargoContainerTypeList" listKey="key" listValue="value" headerKey="CON" onchange="cargoType();"/>
					</td>
					<td width="250">&nbsp;</td>
					<td width="300">&nbsp;</td>
					
					<td width="250">&nbsp;</td>
					<td width="300">&nbsp;</td>
				</tr>	
			</table>
			
			<div id="conventional" style="overflow: auto;border-width: 1px; border-style: solid; border-color: #33CCFF;">
				<s:hidden name="bean.vcn_conv" />
				<s:hidden name="bean.cargo_category" />
				<table width="100%">
					<tr>
						<td width="250">
							<span class="headings">Cargo:</span>
						</td>
						<td width="300">&nbsp;</td>
						
						<td width="250">&nbsp;</td>
						<td width="300">&nbsp;</td>
						
						<td width="250">&nbsp;</td>
						<td width="300">&nbsp;</td>
					</tr>
					
					<!-- 1 -->
					<tr>
						<td width="250"><g:Fieldlabel text="Request No" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.reqcoc_document_number" />
							<s:textfield name="bean.reqcoc_document_number" size="15" maxlength="10" /> 
							<s:hidden name="bean.common_ref_number" />
							<s:hidden name="bean.request_date_s" />
<%-- 							<g:Lookup  --%>
<!-- 							  lookupID="lookUpREQCACNo" -->
<!-- 					          fieldNames="reqcoc_document_number,vessel_no,vessel_name,request_date_s,common_ref_number,agent_nm,igm_no,igm_date_s,line_no,sub_line_no,sb_number,sb_date_s,cargo_description,cargo_code,agency_code,appl_type_flag,cargo_trade,quantity_weight2,uom2,quantity_weight1,fob_cif_val,vcn,cargo_trade,cargo_type,uom2_desc,no_of_package,rate,org_des_port,org_des_port_desc,org_des_country,org_des_country_desc,consignee_exporter_code,consignee_exporter,shut_out_flg,shut_out_flg,old_ia_ea_no,ship_store,appl_type_flag_desc" -->
<!-- 							  columnNames="Request No,Vessel No,Vessel Name,Request Date,Common Reference No,Cargo Handling Agent" -->
<!-- 						      textFieldNames="bean.reqcoc_document_number,bean.vessel_no_conv,bean.vessel_name_conv,bean.request_date_s,bean.common_ref_number,bean.cha_party_conv_name,bean.igm_no_conv,bean.igm_date_conv_s,bean.line_no_conv,bean.sub_line_no_conv,bean.sb_no_conv,bean.sb_date_conv_s,bean.cargo_description,bean.cargo_code,bean.cha_party_conv_cd,bean.application_type_conv,bean.trade_type_conv_desc,bean.quantity,bean.uom,bean.quantity_in_tons_conv,bean.fob_cif,bean.vcn_conv,bean.trade_type_conv,bean.cargo_category,bean.uom_name,bean.no_of_packages,bean.wharfage_rate,bean.org_des_port,bean.org_des_port_name,bean.org_des_country,bean.org_des_country_name,bean.consignee_exporter_code,bean.consignee_exporter_name,bean.shut_out,bean.shut_out_temp,bean.old_ia_ea_no,bean.ship_store_flg,bean.application_type_desc" -->
<!-- 						      actionName="WharfageChargesCargoAction.action"  -->
<!-- 						      task="lookUpREQCAC"  -->
<!-- 							  lookupTitle="REQCAC" -->
<!-- 						      height="400" -->
<!-- 						      width="900" -->
<!-- 							/> -->
							<input type="button" 
							 onclick="scrollLoadLookup('WharfageChargesCargoAction.action?task=lookUpRequestNo','bean.reqcoc_document_number,bean.vessel_no_conv,bean.vessel_name_conv,bean.request_date_s,bean.bl_no,bean.bl_date_s,bean.common_ref_number,bean.cha_party_conv_name,bean.igm_no_conv,bean.igm_date_conv_s,bean.line_no_conv,bean.sub_line_no_conv,bean.sb_no_conv,bean.sb_date_conv_s,bean.cargo_description,bean.cargo_code,bean.cha_party_conv_cd,bean.application_type_conv,bean.trade_type_conv_desc,bean.quantity,bean.uom,bean.quantity_in_tons_conv,bean.fob_cif,bean.vcn_conv,bean.trade_type_conv,bean.cargo_category,bean.uom_name,bean.no_of_packages,bean.wharfage_rate,bean.org_des_port,bean.org_des_port_name,bean.org_des_country,bean.org_des_country_name,bean.consignee_exporter_code,bean.consignee_exporter_name,bean.shut_out,bean.shut_out_temp,bean.old_ia_ea_no,bean.ship_store_flg,bean.application_type_desc,bean.consignor,bean.hazardous,bean.igmsbd,bean.boeleod,bean.invod,bean.pld,bean.aod',null,this)" value="...">
						</td>
						
						<td width="250"><g:Fieldlabel text="Vessel No." isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.vessel_no_conv" />
							<s:textfield name="bean.vessel_no_conv" size="15" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
							
						</td>
						
						<td width="250"><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.vessel_name_conv" />
							<s:textfield name="bean.vessel_name_conv" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
						</td>
						
					</tr>
					<!-- 1 -->
					<!-- 2 -->
					<tr>
						<td width="250"><g:Fieldlabel text="Application Type" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.application_type_desc" />
							<s:textfield name="bean.application_type_desc" size="15" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:hidden name="bean.application_type_conv" />
						</td>
						
						<td width="250"><g:Fieldlabel text="Foreign/Coastal" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.trade_type_conv" />
							<s:select name="bean.trade_type_conv_desc" label="Trade Type"
								list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F" disabled="true"/>
							<s:hidden name="bean.trade_type_conv" /> 
							
						</td>
						
						<td><g:Fieldlabel text="CHA" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.cha_party_conv_name" />
							<s:textfield name="bean.cha_party_conv_name" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="bean.cha_party_conv_cd" /> 
						</td>
					</tr>
					<!-- 3 -->
					<tr>
						<td width="250"><g:Fieldlabel text="Cargo" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.cargo_description" />
							<s:textfield name="bean.cargo_description" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" 
															onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="bean.cargo_code" /> 
						</td>
					
						<td width="250">
							<g:Fieldlabel text="IGM No & Date" isRequired="false" />
						</td>
						<td width="300" nowrap="nowrap">
							<s:fielderror fieldName="bean.igm_no_conv" />
							<s:textfield name="bean.igm_no_conv" size="13" maxlength="7" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:fielderror fieldName="bean.igm_date_conv_s" />
							<s:textfield name="bean.igm_date_conv_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
							<s:hidden name="bean.line_no_conv" />
							<s:hidden name="bean.sub_line_no_conv" />
							
						</td>
				
						<td width="250"><g:Fieldlabel text="SB/BOE No & Date" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.sb_no_conv" />
							<s:textfield name="bean.sb_no_conv" size="12" maxlength="7" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:fielderror fieldName="bean.sb_date_conv_s" />
							<s:textfield name="bean.sb_date_conv_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" /> 
						</td>
					</tr>
					<!-- 6 -->
					<tr>
						<td>
							<g:Fieldlabel text="BL&nbsp;Number" isRequired="true" />			
						<td>
							<s:fielderror fieldName="bean.bl_no" /> 
							<s:textfield name="bean.bl_no" tabindex="5" size="12"  maxlength="16" cssClass="rightToLeft"/>
						</td>
						<td>
							<g:Fieldlabel text="BL&nbsp;Date" isRequired="true" />			
						</td>
						<td>
							<s:fielderror fieldName="bean.bl_date_s" /> 
							<s:textfield name="bean.bl_date_s" size="12" readonly="true" cssClass="readOnlyTextBox"/>  
							<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.bl_date_s',false,'dd-mm-yyyy')" id="blDate">
						</td>
					</tr>
					<!-- 7 -->
					<tr>
						<td width="250"><g:Fieldlabel text="Quantity (MT)" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.quantity_in_tons_conv" />
							<s:textfield name="bean.quantity_in_tons_conv" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</td>
						
						<td width="250"><g:Fieldlabel text="Quantity (UOM)" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.quantity" />
							<s:textfield name="bean.quantity" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
 							<s:fielderror fieldName="bean.uom_name" /> 
							<s:textfield name="bean.uom_name" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox" 
															onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="bean.uom" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="FOB/CIF" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.fob_cif" />
							<s:textfield name="bean.fob_cif" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</td>
						
					</tr>
					<!-- 7 -->
					
					<!-- 8 -->
					<tr>
						<td width="250"><g:Fieldlabel text="No of Packages" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.no_of_packages" />
							<s:textfield name="bean.no_of_packages" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</td>
						
						<td width="250"><g:Fieldlabel text="Consignee" isRequired="true" /></td>
						<td width="300" nowrap="nowrap">
							<s:fielderror fieldName="bean.consignee_exporter_name" />
							<s:textfield name="bean.consignee_exporter_name" size="26" maxlength="30" 
											readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
							<s:hidden name="bean.consignee_exporter_code" />
							
							<g:Lookup 
									  lookupID="lookUpConsigneeCode"
							          fieldNames="consign_name,consignee_code"
									  columnNames="Consignee"
								      textFieldNames="bean.consignee_exporter_name,bean.consignee_exporter_code"
								      actionName="WharfageChargesCargoAction.action" 
								      task="lookUpConsignee" 
									  lookupTitle="Consignee"
								      height="200"
								      width="350"
							/>
						</td>	
						
						<td width="250"><g:Fieldlabel text="Org/Des Port" isRequired="false" /></td>
						<td width="300" >
							<s:fielderror fieldName="bean.org_des_port_name" />
							<s:textfield name="bean.org_des_port_name" size="30" maxlength="50" 
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
							<s:hidden name="bean.org_des_port" />
							<s:fielderror fieldName="bean.org_des_country_name" />
							<s:textfield name="bean.org_des_country_name" size="24" maxlength="100" readonly="true" cssClass="readOnlyTextBox" 
											onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
							<s:hidden name="bean.org_des_country" />
							<s:hidden name="manPortCode" />
							<%-- <g:Lookup 
							  lookupID="lookUpPort"
					          fieldNames="port_nm,port_cd,country_name,country_cd"
							  columnNames="Port"
						      textFieldNames="bean.org_des_port_name,bean.org_des_port,bean.org_des_country_name,bean.org_des_country"
						      actionName="WharfageChargesCargoAction.action" 
						      task="lookUpPort" 
							  lookupTitle="Port"
						      height="200"
						      width="350"
							/> --%>
		<!-- New type Lov has been added by prosenjit on 03.04.2013,as instructed by Suman da. -->			
							<input type="button" 
							onclick="scrollLoadLookup(
											'WharfageChargesCargoAction.action?task=lookupPortNm',
											'manPortCode,bean.org_des_port_name,bean.org_des_country_name,bean.org_des_port,bean.org_des_country',
											null,
											this)" 
							value="...">
						</td>
					</tr>
					<!-- 8 -->
					<tr>
					<td><g:Fieldlabel text="Consignor" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.consignor" />
						<s:textarea name="bean.consignor" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 100);" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				
					</tr>
				</table>
				<table>
					<tr>
						<td>
							<g:Fieldlabel text="IGM / Shipping Bill Document" isRequired="false" />
						</td>
						<td>
							<a href="#" onclick="downloadIGMSBD()" id="igmsbdLink"></a>
							<s:hidden name="bean.igmsbd"/>
							<s:fielderror fieldName="bean.igmsbdDoc_msg" />
						</td>
						<td>
							<g:Fieldlabel text="Bill Of Entry / LEO Document" isRequired="false" />
						</td>
						<td>
							<a href="#" onclick="downloadBOELEOD()" id="boeleodLink"></a>
							<s:hidden name="bean.boeleod"/>
							<s:fielderror fieldName="bean.boeleodDoc_msg" />
						</td>
						<td>
							<g:Fieldlabel text="Invoice Document" isRequired="false" />
						</td>
						<td>
							<a href="#" onclick="downloadINVOD()" id="invodLink"></a>
							<s:hidden name="bean.invod"/>
							<s:fielderror fieldName="bean.invodDoc_msg" />
						</td>
						<td>
							<g:Fieldlabel text="Packing List Document" isRequired="false" />
						</td>
						<td>
							<a href="#" onclick="downloadPLD()" id="pldLink"></a>
							<s:hidden name="bean.pld"/>
							<s:fielderror fieldName="bean.pldDoc_msg" />
						</td>
						<td>
							<g:Fieldlabel text="Any Other Document" isRequired="false" />
						</td>
						<td>
							<a href="#" onclick="downloadAOD()" id="aodLink"></a>
							<s:hidden name="bean.aod"/>
							<s:fielderror fieldName="bean.aodDoc_msg" />
						</td>
					</tr>
				</table>
				<p align="right"><a href="javascript:openReport();">IGM/Shipping Bill Report</a></p>  
			</div>
			
			<div id="containers" style="overflow: auto;border-width: 1px; border-style: solid; border-color: #33CCFF;">
				<table width="100%">
					<tr>
						<td width="250">
							<span class="headings">Container:</span>
						</td>
						<td width="300">&nbsp;</td>
						
						<td width="250">&nbsp;</td>
						<td width="300">&nbsp;</td>
						
					</tr>	
					
					<!-- 1 -->
					<tr>
						<td width="250"><g:Fieldlabel text="Application Type" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.application_type_cont" />
							<s:select name="bean.application_type_cont" label="Cargo Type"
										list="applicationTypeDesc" listKey="key" listValue="value" headerKey="I" onchange="tradeTypeContainer();changeAppTypeContainer();"/>
						</td>
						
						<td width="250"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.vessel_no_cont" /> 
							<s:textfield name="bean.vessel_no_cont" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox" 
																		onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="bean.vcn_cont" />
							<g:Lookup 
								  lookupID="lookUpVesselNumber"
						          fieldNames="vessel_no,vessel_name,calinv_vcn"
								  columnNames="Vessel Number,Vessel Name"
							      textFieldNames="bean.vessel_no_cont,bean.vessel_name_cont,bean.vcn_cont"
							      actionName="WharfageChargesCargoAction.action" 
							      task="lookUpVesselNumber" 
								  lookupTitle="VesselNumber"
							      height="200"
							      width="350"
							/>
						</td>
					</tr>
					<!-- 1 -->
					
					<!-- 2 -->
					<tr>
						<td width="250"><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.vessel_name_cont" /> 
							<s:textfield name="bean.vessel_name_cont" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" 
												onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						</td>
						
						<td width="250"><g:Fieldlabel text="Trade Type" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.trade_type_cont" />
							<s:select name="bean.trade_type_cont" label="Trade Type"
								list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F" onchange="tradeTypeContainer();"/>
						</td>
					</tr>
					<!-- 2 -->
					
					<!-- 3 -->
					<tr id="contigm">
						<td width="250"><g:Fieldlabel text="IGM No" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.igm_no_cont" />
							<s:textfield name="bean.igm_no_cont" size="10" maxlength="7" cssClass="rightToLeft" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.igm_date_cont_s" />
							<s:textfield name="bean.igm_date_cont_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
							<input type=button class=calB id="igmDateContainer"
								onclick="g_Calendar.show(event,'bean.igm_date_cont_s',false,'dd-mm-yyyy')"> 
						</td>
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr id="contline">
						<td width="250"><g:Fieldlabel text="Line No" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.line_no_cont" />
							<s:textfield name="bean.line_no_cont" size="10" maxlength="7" cssClass="rightToLeft" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="Sub Line No" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.sub_line_no_cont" />
							<s:textfield name="bean.sub_line_no_cont" size="10" maxlength="7" cssClass="rightToLeft" /> 
						</td>
					</tr>
					<!-- 4 -->
					
					<!-- 5 -->
					<tr id="contsb">
						<td width="250"><g:Fieldlabel text="Shipping Bill No" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.sb_no_cont" />
							<s:textfield name="bean.sb_no_cont" size="10" maxlength="7" cssClass="rightToLeft" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="Shipping Bill Date" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.sb_date_cont_s" />
							<s:textfield name="bean.sb_date_cont_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" /> 
							<input type=button class=calB id="sbDateContainer" 
										onclick="g_Calendar.show(event,'bean.sb_date_cont_s',false,'dd-mm-yyyy')"> 
						</td>
					</tr>
					<!-- 5 -->
					
					
					
					<!-- 7 -->
					<tr>
						<td width="250"><g:Fieldlabel text="NO. of 20ft Loaded Containers" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.no_of_l20ft" />
							<s:textfield name="bean.no_of_l20ft" size="10" maxlength="10" cssClass="rightToLeft" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="NO. of 20ft Empty Containers" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.no_of_e20ft" />
							<s:textfield name="bean.no_of_e20ft" size="10" maxlength="10" cssClass="rightToLeft" /> 
						</td>
					</tr>
					<!-- 7 -->
					
					<!-- 8 -->
					<tr>
						<td width="250"><g:Fieldlabel text="NO. of 40ft Loaded Containers" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.no_of_l40ft" />
							<s:textfield name="bean.no_of_l40ft" size="10" maxlength="10" cssClass="rightToLeft" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="NO. of 40ft Empty Containers" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.no_of_e40ft" />
							<s:textfield name="bean.no_of_e40ft" size="10" maxlength="10" cssClass="rightToLeft" /> 
						</td>
					</tr>
					<!-- 8 -->
					
					<!-- 6 -->
					<tr>
						<td width="250"><g:Fieldlabel text="Cargo Handling Agent" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.cha_party_cont_name" />
							<s:textfield name="bean.cha_party_cont_name" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" 
																		onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="bean.cha_party_cont_cd" /> 
							
							<g:Lookup 
									  lookupID="lookUpCargoHandlerHeader"
							          fieldNames="agent_nm,party_cd"
									  columnNames="Custom House Agent"
								      textFieldNames="bean.cha_party_cont_name,bean.cha_party_cont_cd"
								      actionName="WharfageChargesCargoAction.action" 
								      task="lookUpCargoHandlingAgent" 
									  lookupTitle="Custom House Agent"
								      height="200"
								      width="350"
							/>
						</td>
						
						
						
					</tr>
					<!-- 6 -->
				</table>
			</div>
			<br>
			<div id="commonPortion" style="overflow: auto;border-width: 1px; border-style: solid; border-color: #33CCFF;">
				<s:hidden name="bean.vessel_in_distress" value="N"/>
				<s:hidden name="bean.exempted_flag" value="N"/> 
				<table width="100%">
					<tr>
						<td width="250"><g:Fieldlabel text="Rate" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.wharfage_rate" />
							<s:textfield name="bean.wharfage_rate" size="12" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/> 
						</td>
						
						<td width="250"><g:Fieldlabel text="Hazardous" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.hazardous" />
							<s:select name="bean.hazardous" label="Trade Type"
								list="hazardousCargoDesc" listKey="key" listValue="value" headerKey="N" />
						</td>
						
						<td width="250"><g:Fieldlabel text="Ship Stores" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.ship_store_flg" />
							<s:select name="bean.ship_store_flg" label="Trade Type"
								list="shipStoreList" listKey="key" listValue="value" headerKey="N" />
						</td>
					</tr>

					<tr>
						<td width="250"><g:Fieldlabel text="GL Code Type" isRequired="true" /></td>
						<td width="300" nowrap="nowrap">
							<s:fielderror fieldName="bean.berth_location_type_description" />
							<s:textfield name="bean.berth_location_type_description" size="20" maxlength="30" 
											readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
							<s:hidden name="bean.berth_location_type" />
							
							<g:Lookup 
									  lookupID="lookUpLocationTypeHeader"
							          fieldNames="descript,short_name"
									  columnNames="Berth"
								      textFieldNames="bean.berth_location_type_description,bean.berth_location_type"
								      actionName="WharfageChargesCargoAction.action" 
								      task="lookUpLocationType" 
									  lookupTitle="Berth Location"
								      height="200"
								      width="350"
							/>
						</td>
						
						<td width="250"><g:Fieldlabel text="Deposit Account" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.deposit_flag" />
							<s:select name="bean.deposit_flag" label="Deposit"
								list="hazardousCargoDesc" listKey="key" listValue="value" headerKey="N" onchange="depositAccount();"/>
						</td>
						
						<td width="250"><g:Fieldlabel text="Paying Agent" isRequired="false" /></td>
						<td width="300" nowrap="nowrap">
							<s:fielderror fieldName="bean.paying_agent_name" />
							<s:textfield name="bean.paying_agent_name" size="26" maxlength="30" 
											readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
							<s:hidden name="bean.paying_agent" />
							<s:hidden name="bean.deposit_amount" />
							<s:hidden name="bean.expence_amount" />
							<g:Lookup 
									  lookupID="lookUpPayingPartyCargo"
							          fieldNames="agentNm,agent_code,deposit_amount,expence_amount"
									  columnNames="Agent"
								      textFieldNames="bean.paying_agent_name,bean.paying_agent,bean.deposit_amount,bean.expence_amount"
								      actionName="WharfageChargesCargoAction.action" 
								      task="lookUpPayingParty" 
									  lookupTitle="Paying Agent"
								      height="200"
								      width="350"
								      paramFieldNames="Vessel No"
								      paramLists="bean.vessel_no_conv"
							/>
							<br>
							<g:Lookup 
									  lookupID="lookUpPayingPartyContainer"
							          fieldNames="agentNm,agent_code"
									  columnNames="Agent"
								      textFieldNames="bean.paying_agent_name,bean.paying_agent"
								      actionName="WharfageChargesCargoAction.action" 
								      task="lookUpPayingParty" 
									  lookupTitle="Paying Agent"
								      height="200"
								      width="350"
								      paramFieldNames="Vessel No"
								      paramLists="bean.vessel_no_cont"
							/>
						</td>
					</tr>	
					
					<tr id="deli">
						<td width="250"><g:Fieldlabel text="Delivery Order" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.delivery_order" />
							<s:select name="bean.delivery_order" label="Delivery Order"
								list="deliveryOrderList" listKey="key" listValue="value" headerKey="P" />
						</td>
						
						<td width="250"><g:Fieldlabel text="Permission No" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.permission_no" />
							<s:textfield name="bean.permission_no" size="12" maxlength="10" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="Permission Date" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.permission_date_s" />
							<s:textfield name="bean.permission_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" /> 
							<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.permission_date_s',false,'dd-mm-yyyy')">
						</td>
						
					</tr>
					
					<tr>
						<td width="250"><g:Fieldlabel text="Service Date" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.service_date_s" />
							<s:textfield name="bean.service_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
							<input type=button class=calB onclick="g_Calendar.show(event,'bean.service_date_s',false,'dd-mm-yyyy')"> 
						</td>
						
						<td width="250"><g:Fieldlabel text="Shut out / Vessel change" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.shut_out_temp" /> 
							<s:select name="bean.shut_out_temp" label="shutOut"
								list="vesselInDistressList" listKey="key" listValue="value" headerKey="N" />
							<s:hidden name="bean.shut_out" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="IA/EA Number" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.old_ia_ea_no" />
							<s:textfield name="bean.old_ia_ea_no" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox" /> 
						</td>
					</tr>
					<tr>	
						<td width="250"><g:Fieldlabel text="Assessed" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.assessed_amount" />
							<s:textfield name="bean.assessed_amount" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						</td>
						
						<td width="250"><g:Fieldlabel text="GST" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.service_tax" />
							<s:textfield name="bean.service_tax" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						</td>
					
						<td width="250"><g:Fieldlabel text="Penalty" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.penality_amt" />
							<s:textfield name="bean.penality_amt" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						</td>
					</tr>
					
					<tr>	
						<td width="250"><g:Fieldlabel text="Total" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.total_payable_amount" />
							<s:textfield name="bean.total_payable_amount" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						</td>
					</tr>
				</table>
			</div>
		</div>
		<table width="10%" align="center">
			<tr>
				<td align="right"> 
						<g:MultiEntryButton task="calculateAmount" 
		 								    buttonId="cargoOperations.transaction.wharfageCharges.add.calculate" 
		 								    buttonLabel="Calculate" 
		 								    gridID="NA"/>
		 		</td>			
				<td align="left">
						<g:SubmitButton buttonId="cargoOperations.transaction.wharfageCharges.add.save" 
										buttonLabel="Save"/>
				</td>
			</tr>
		</table>	
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Wharfage Charges Show Page" 
							     linkAccessId="cargoOperations.transaction.wharfageCharges.show" 
							     task="show" />	          
				</td>
			</tr>
		</table>
		<%
		String vTask = (String) request.getParameter("task");
		if(vTask.equals("calculateAmount")){
		%>
		<g:PopupMessage height="200" width="50" top="70" left="140"/>
		<%}else{ %> 
		<g:PopupMessage height="120" width="40" top="70" left="140"/>
		<%} %>
		<div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>
		<div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript">

cargoType();
function cargoType()
{
	var cargoType = document.getElementsByName('bean.cargo_cont_type')[0].value;
	

	if(cargoType=='CON')
	{
		document.getElementById("conventional").style.display='block';
		document.getElementById("containers").style.display='none';
		
		//document.getElementById("conventional").removeAttribute("style");
		
//		document.getElementById("b_lookUpPayingPartyCargo").style.display='inline-block';
//		document.getElementById("b_lookUpPayingPartyContainer").style.display='none';
		
		//afterLookup("lookUpREQCACNo");
		var tradeType=document.getElementsByName('bean.trade_type_conv')[0].value;
		
		if(tradeType=="F")
		{
			document.getElementById("deli").style.display='none';
			document.getElementsByName('bean.permission_no')[0].value='';
			document.getElementsByName('bean.permission_date_s')[0].value='';
			
		}
		else
		{
			document.getElementById("deli").removeAttribute("style");
		}
	}

	if(cargoType=='CNT')
	{
		document.getElementById("containers").style.display='block';
		document.getElementById("conventional").style.display='none';
		
//		document.getElementById("container").removeAttribute("style");
//		document.getElementById("b_lookUpPayingPartyContainer").style.display='inline-block';
//		document.getElementById("b_lookUpPayingPartyCargo").style.display='none';

		tradeTypeContainer();
	}
	
	depositAccount();
}
function downloadIGMSBD() {
    let file = document.getElementById('WharfageChargesCargoAction_bean_igmsbd').value;
    let cleanDoc = document.getElementById('WharfageChargesCargoAction_bean_reqcoc_document_number').value.replace(/\//g, "");
	
    let url = '/epis_voc/jsp/common/download.jsp';
    let downloadParam = cleanDoc + '$' + file;
    postForm(url, [['downloadFileId', downloadParam]]);
}

function downloadBOELEOD() {
    let file = document.getElementById('WharfageChargesCargoAction_bean_boeleod').value;
    let cleanDoc = document.getElementById('WharfageChargesCargoAction_bean_reqcoc_document_number').value.replace(/\//g, "");
	
    let url = '/epis_voc/jsp/common/download.jsp';
    let downloadParam = cleanDoc + '$' + file;
    postForm(url, [['downloadFileId', downloadParam]]);
}

function downloadINVOD() {
    let file = document.getElementById('WharfageChargesCargoAction_bean_invod').value;
    let cleanDoc = document.getElementById('WharfageChargesCargoAction_bean_reqcoc_document_number').value.replace(/\//g, "");
	
    let url = '/epis_voc/jsp/common/download.jsp';
    let downloadParam = cleanDoc + '$' + file;
    postForm(url, [['downloadFileId', downloadParam]]);
}

function downloadPLD() {
    let file = document.getElementById('WharfageChargesCargoAction_bean_pld').value;
    let cleanDoc = document.getElementById('WharfageChargesCargoAction_bean_reqcoc_document_number').value.replace(/\//g, "");
	
    let url = '/epis_voc/jsp/common/download.jsp';
    let downloadParam = cleanDoc + '$' + file;
    postForm(url, [['downloadFileId', downloadParam]]);
}

function downloadAOD() {
    let file = document.getElementById('WharfageChargesCargoAction_bean_aod').value;
    let cleanDoc = document.getElementById('WharfageChargesCargoAction_bean_reqcoc_document_number').value.replace(/\//g, "");
	
    let url = '/epis_voc/jsp/common/download.jsp';
    let downloadParam = cleanDoc + '$' + file;
    postForm(url, [['downloadFileId', downloadParam]]);
}

function openReport(params,task){ 
	var purpose=document.getElementsByName('bean.application_type_conv')[0].value;
	
	var igm=document.getElementsByName('bean.igm_no_conv')[0].value;
	var igmDate=document.getElementsByName('bean.igm_date_conv_s')[0].value;
	
	var sb=document.getElementsByName('bean.sb_no_conv')[0].value;
	var sbDate=document.getElementsByName('bean.sb_date_conv_s')[0].value;
	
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
//			document.forms[0].elements['task'].value='customDocumentReport';
//			document.forms[0].submit();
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
//			document.forms[0].elements['task'].value='customDocumentReport';
//			document.forms[0].submit();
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




function tradeTypeContainer()
{
	var tradeType=document.getElementsByName('bean.trade_type_cont')[0].value;
	
	if(tradeType=="F")
	{
		document.getElementById("deli").style.display='none';
	//	document.getElementById("per").style.display='none';
	//	document.getElementById("deliLabel").style.display='none';
		
		document.getElementsByName('bean.permission_no')[0].value='';
		document.getElementsByName('bean.permission_date_s')[0].value='';
		
	}
	if(tradeType=="C")
	{
		document.getElementById("deli").removeAttribute("style");
	//	document.getElementById("per").removeAttribute("style");
	//	document.getElementById("deliLabel").removeAttribute("style");
	}
	
	
}


changeAppTypeContainer();
function changeAppTypeContainer()
{
	var appType=document.getElementsByName('bean.application_type_cont')[0].value;
	
	if(appType=="I")
	{
		document.getElementById("contsb").style.display='none';
		document.getElementById("contigm").removeAttribute("style");
		document.getElementById("contline").removeAttribute("style");
		
		document.getElementsByName('bean.sb_no_cont')[0].value='';
		document.getElementsByName('bean.sb_date_cont_s')[0].value='';
		
	}
	if(appType=="E" || appType=="T")
	{
		document.getElementById("contigm").style.display='none';
		document.getElementById("contline").style.display='none';
		document.getElementById("contsb").removeAttribute("style");
		
		
		document.getElementsByName('bean.igm_no_cont')[0].value='';
		document.getElementsByName('bean.igm_date_cont_s')[0].value='';
		document.getElementsByName('bean.line_no_cont')[0].value='';
		document.getElementsByName('bean.sub_line_no_cont')[0].value='';
	}
}


function afterLookup(lookupID)
{
	if(lookupID=="lookUpREQCACNo" || lookupID=="lookUpRequestNo_bean.reqcoc_document_number" || lookupID=="lookup_bean.reqcoc_document_number")
	{
		var tradeType=document.getElementsByName('bean.trade_type_conv')[0].value;
		
		if(tradeType=="F")
		{
			document.getElementById("deli").style.display='none';
		//	document.getElementById("per").style.display='none';
		//	document.getElementById("deliLabel").style.display='none';
			
			document.getElementsByName('bean.permission_no')[0].value='';
			document.getElementsByName('bean.permission_date_s')[0].value='';
			
		}
		else
		{
			document.getElementById("deli").removeAttribute("style");
		//	document.getElementById("per").removeAttribute("style");
		//	document.getElementById("deliLabel").removeAttribute("style");
		}
// 		document.forms[0].elements['task'].value='getConvertedQuantity';
// 		document.forms[0].submit();
		var file = document.getElementById('WharfageChargesCargoAction_bean_igmsbd').value;
		document.getElementById("igmsbdLink").textContent = file ? file : "";
		
		var file = document.getElementById('WharfageChargesCargoAction_bean_boeleod').value;
		document.getElementById("boeleodLink").textContent = file ? file : "";
		
		var file = document.getElementById('WharfageChargesCargoAction_bean_invod').value;
		document.getElementById("invodLink").textContent = file ? file : "";
		
		var file = document.getElementById('WharfageChargesCargoAction_bean_pld').value;
		document.getElementById("pldLink").textContent = file ? file : "";
		
		var file = document.getElementById('WharfageChargesCargoAction_bean_aod').value;
		document.getElementById("aodLink").textContent = file ? file : "";
		
		getBerthData();
	}
}

function getBerthData()
{
//	document.forms[0].elements['task'].value='getConvertedQuantity';
//	document.forms[0].submit();
	
	var cargoCode = document.getElementsByName('bean.cargo_code')[0].value;
//	alert(cargoCode);
	
	var paramNames = ["cargoCode"];	  
	var paramValues = [cargoCode];	  
	var returnMethodName="ajaxCallReturn";
	
	commonAjaxCall("WharfageChargesCargoAction.action","getSpecificBerth",paramNames,paramValues,returnMethodName);
}

function ajaxCallReturn(data)
{
	var values=data.split("|||");
	document.getElementsByName('bean.berth_location_type')[0].value=values[0];
	document.getElementsByName('bean.berth_location_type_description')[0].value=values[1];
}

depositAccount();
function depositAccount()
{
	var depositFlag=document.getElementsByName('bean.deposit_flag')[0].value;
	var cargoType = document.getElementsByName('bean.cargo_cont_type')[0].value;
	if(depositFlag=='N')
	{
		document.getElementById("b_lookUpPayingPartyCargo").style.display='none';
		document.getElementById("b_lookUpPayingPartyContainer").style.display='none';
		document.getElementsByName('bean.paying_agent_name')[0].value='';
		document.getElementsByName('bean.deposit_amount')[0].value='';
		document.getElementsByName('bean.expence_amount')[0].value='';
	}
	else
	{
		if(cargoType=='CON')
		{
			document.getElementById("b_lookUpPayingPartyCargo").removeAttribute("style");
			document.getElementById("b_lookUpPayingPartyContainer").style.display='none';
		}
		else
		{
			document.getElementById("b_lookUpPayingPartyContainer").removeAttribute("style");
			document.getElementById("b_lookUpPayingPartyCargo").style.display='none';
		}
		
	}
}

// FOR AUTO COMPLETE LOV:START 

$(document).ready(function(){

	setAutoComplete('WharfageChargesCargoAction.action','lookupAutoFromPort','bean.org_des_port_name,bean.org_des_country_name,bean.org_des_port,bean.org_des_country',1, 'Port Name,200,Country Name,200', null);
	setAutoComplete('WharfageChargesCargoAction.action','lookupAutoREQCAC','bean.reqcoc_document_number,bean.vessel_no_conv,bean.vessel_name_conv,bean.request_date_s,bean.bl_no,bean.bl_date_s,bean.common_ref_number,bean.cha_party_conv_name,bean.igm_no_conv,bean.igm_date_conv_s,bean.line_no_conv,bean.sub_line_no_conv,bean.sb_no_conv,bean.sb_date_conv_s,bean.cargo_description,bean.cargo_code,bean.cha_party_conv_cd,bean.application_type_conv,bean.trade_type_conv_desc,bean.quantity,bean.uom,bean.quantity_in_tons_conv,bean.fob_cif,bean.vcn_conv,bean.trade_type_conv,bean.cargo_category,bean.uom_name,bean.no_of_packages,bean.wharfage_rate,bean.org_des_port,bean.org_des_port_name,bean.org_des_country,bean.org_des_country_name,bean.consignee_exporter_code,bean.consignee_exporter_name,bean.shut_out,bean.shut_out_temp,bean.old_ia_ea_no,bean.ship_store_flg,bean.application_type_desc,bean.consignor,bean.hazardous,bean.igmsbd,bean.boeleod,bean.invod,bean.pld,bean.aod',1, 'Request No,100,Vessel No,100,Vessel Name,200,Request Date,100,Common Reference No,100,Cargo Handling Agent,200', null);
	var file = document.getElementById('WharfageChargesCargoAction_bean_igmsbd').value;
	document.getElementById("igmsbdLink").textContent = file ? file : "";
	
	var file = document.getElementById('WharfageChargesCargoAction_bean_boeleod').value;
	document.getElementById("boeleodLink").textContent = file ? file : "";
	
	var file = document.getElementById('WharfageChargesCargoAction_bean_invod').value;
	document.getElementById("invodLink").textContent = file ? file : "";
	
	var file = document.getElementById('WharfageChargesCargoAction_bean_pld').value;
	document.getElementById("pldLink").textContent = file ? file : "";
	
	var file = document.getElementById('WharfageChargesCargoAction_bean_aod').value;
	document.getElementById("aodLink").textContent = file ? file : "";
});

// FOR AUTO COMPLETE LOV:END



// exemptedReason();
// function exemptedReason()
// {
// 	var exemptedValue=document.getElementsByName('bean.exempted_flag')[0].value;
//	alert(exemptedValue);
	
// 	if(exemptedValue=='N')
// 	{
// 		var exembutton=document.getElementById("b_lookUpExemptionHeader");
// 		exembutton.style.display='none';
// 		document.getElementsByName('bean.exem_reason_name')[0].value="";
// 		document.getElementsByName('bean.exem_reason_cd')[0].value="";
// 	}
// 	if(exemptedValue=='Y')
// 	{
// 		var exembutton=document.getElementById("b_lookUpExemptionHeader");
// 		exembutton.style.display="inline-block";
// 	}
// }
</script>
</html>