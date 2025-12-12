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
	<s:form action="ImportExportApplicationAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="bean.ia_ea_no" />
		<s:hidden name="bean.ia_ea_amend_srl_no" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" onclick="fn()">
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
				<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.vcn" />
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpVesselNumber" -->
<!-- 					          fieldNames="calinv_vcn,vessel_no" -->
<!-- 							  columnNames="VCN,VesselNumber" -->
<!-- 						      textFieldNames="bean.vcn,bean.vessel_no" -->
<!-- 						      actionName="ImportExportApplicationAction.action"  -->
<!-- 						      task="lookUpVesselNumber"  -->
<!-- 							  lookupTitle="VesselNumber" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="16" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" 
									readonly="true" cssClass="readOnlyTextBox" />
					</td>
					
					
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Application Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.purpose" /> 
						<s:select name="bean.purpose" label="Application Type"
							list="applicationTypeDesc" listKey="key" listValue="value" headerKey="I" disabled="true"/>
						<s:hidden name="bean.purpose" />	
					</td>
					
					<td><g:Fieldlabel text="Application Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.application_date_s" /> 
						<s:textfield name="bean.application_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
						<!-- 
						<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.application_date_s',true,'dd-mm-yyyy')">
						 -->
					</td>
					
					
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<!-- 
				<tr>
					<td><g:Fieldlabel text="IGM/Shipping Bill No" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.igm_sb_no" /> 
						<s:textfield name="bean.igm_sb_no" size="7" maxlength="7"/> 
					</td>
					<td><g:Fieldlabel text="IGM/Shipping Bill Date" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.igm_sb_date_s" /> 
						<s:textfield name="bean.igm_sb_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
						<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.igm_sb_date_s',true,'dd-mm-yyyy')">
					</td>
				</tr>
				-->
				<!-- 3 -->
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Cargo Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.manifest_cargo_type" /> 
						<s:select name="bean.manifest_cargo_type" label="Cargo Type"
							list="manifestCargoTypeDesc" listKey="key" listValue="value" headerKey="COV" disabled="true"/>
						
						<s:hidden name="bean.manifest_cargo_type" />	
					</td>
					
					<td><g:Fieldlabel text="Exempted" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.exempted" /> 
						<s:select name="bean.exempted" label="Exempted"
							list="exemptedDesc" listKey="key" listValue="value" headerKey="Y" onchange="exemptedReason();"/>
					</td>
				</tr>
				<!-- 4 -->
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Exempted Reason" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.exem_reason_name" /> 
						<s:textfield name="bean.exem_reason_name" size="25" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="bean.exem_reason_cd" /> 
						<g:Lookup 
							  lookupID="lookUpExemptionHeader"
					          fieldNames="exemp_desc,exemption_code"
							  columnNames="Exemption Reason"
						      textFieldNames="bean.exem_reason_name,bean.exem_reason_cd"
						      actionName="ImportExportApplicationAction.action" 
						      task="lookUpExemption" 
							  lookupTitle="Exemption Reason"
						      height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="Consignee&nbsp;/&nbsp;Exporter&nbsp;Name" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.party_name" /> 
						<s:textfield name="bean.party_name" size="30" maxlength="50" 
						readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.consignee" /> 
						
						<g:Lookup 
							  lookupID="lookUpPartyHeader"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Consignee/Shipper,A"
						      textFieldNames="bean.party_name,bean.consignee"
						      actionName="ImportExportApplicationAction.action" 
						      task="lookUpParty" 
							  lookupTitle="Consignee/Shipper"
						      height="200"
						      width="500"
						/>
					</td>
				</tr>
				<!-- 5 -->
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Ship Store" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.ship_store_flag" /> 
						<s:select name="bean.ship_store_flag" label="Status Flag"
							list="shipStoreList" listKey="key" listValue="value" headerKey="N" />
					</td>
					
					<td><g:Fieldlabel text="Custom House Agent" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo_handling_agent_name" /> 
						<s:textfield name="bean.cargo_handling_agent_name" size="30" maxlength="50" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"
						readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.party_cd" /> 
						
						<g:Lookup 
							  lookupID="lookUpCargoHandlerHeader"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Custom House Agent"
						      textFieldNames="bean.cargo_handling_agent_name,bean.party_cd"
						      actionName="ImportExportApplicationAction.action" 
						      task="lookUpCargoHandlingAgent" 
							  lookupTitle="Custom House Agent"
						      height="200"
						      width="350"
						/>
					</td>
					
				</tr>
				<!-- 6 -->
				<!-- 7 -->
				<tr>
		        	<td><g:Fieldlabel text="Vessel in Distress" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_in_distress" /> 
						<s:select name="bean.vessel_in_distress" label="Distress"
							list="exemptedDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
		        	
		        	
		        	<td><g:Fieldlabel text="Status" isRequired="false" /></td>
					<td>
					
						<s:fielderror fieldName="bean.status_flag" /> 
						<s:select name="bean.status_flag" label="Status Flag"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" />
					</td>
		        </tr>
		        <tr>	
		        	<td>
			            <div id='status_A' style='display:none'>
			            	<g:Fieldlabel text="Remarks/Rejection Reason" isRequired="false" />
			            </div>
			        </td>
		            <td width="300" colspan="2">
		            <div id='status_R' style='display:none'>
		            	<s:fielderror fieldName="bean.approved_reject_remarks" /> 
		           		<s:textarea name="bean.approved_reject_remarks" cols="30" rows="3" /> 
		           	</div>
		            </td>
		        </tr>
				<!-- 7 -->
			</table>
		</div>
		<div class="tabbertab" id="conventionalTab" style="height:360px;overflow: auto;"  >
			<H2>Conventional Cargo Details</H2>
			<s:hidden name="convBean.ia_ea_no" />
			<s:hidden name="convBean.ia_ea_amend_srl_no" />
			<s:hidden name="convBean.item_no" />
			<table>
			<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="convBean.cargo_name" /> 
						<s:textfield name="convBean.cargo_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="convBean.cargo_cd" />
						<g:Lookup 
							  lookupID="lookUpCargoConv"
					          fieldNames="actual_cargo_desc,cargo_cd,uomDesc,uom_cd"
							  columnNames="Cargo"
						      textFieldNames="convBean.cargo_name,convBean.cargo_cd,convBean.quantity_uom_name,convBean.quantity_uom"
						      actionName="ImportExportApplicationAction.action" 
						      task="lookUpCargo" 
							  lookupTitle="Cargo"
						      height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="Cargo Category" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="convBean.cargo_category" /> 
						<s:select name="convBean.cargo_category" label="tradeType"
							list="cargoCategoryDesc" listKey="key" listValue="value" headerKey="D" onchange="cargoCatagory();"/>
					</td>
				</tr>
			<!-- 1 -->
			<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Hazardous" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="convBean.hazardious_cargo" /> 
						<s:select name="convBean.hazardious_cargo" label="Hazardous"
							list="hazardousCargoDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
					<td><g:Fieldlabel text="Trade Type" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="convBean.trade_type" /> 
						<s:select name="convBean.trade_type" label="tradeType"
							list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F" onchange="tradeTypeConvantional();"/>
					</td>
				</tr>
			<!-- 2 -->
			<!-- 4.5 -->
			<tr id="convigm">
				<td><g:Fieldlabel text="IGM No" isRequired="false" /></td>
				<td  width="300">
					<s:fielderror fieldName="convBean.igm_no" /> 
					<s:textfield name="convBean.igm_no" size="20" maxlength="7" cssClass="rightToLeft" /> 
				</td>
				
				<td><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="convBean.igm_date_s" /> 
					<s:textfield name="convBean.igm_date_s" size="14" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
					<input type=button class=calB id="igmDateConventional"
							onclick="g_Calendar.show(event,'convBean.igm_date_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- 4.5 -->
			<!-- 3 -->
			<tr id="convline">
				<td><g:Fieldlabel text="Line No" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="convBean.line_no" /> 
					<s:textfield name="convBean.line_no" size="5" maxlength="3" cssClass="rightToLeft" />
				</td>
				<td><g:Fieldlabel text="Sub Line No" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="convBean.sub_line_no" /> 
					<s:textfield name="convBean.sub_line_no" size="5" maxlength="3" cssClass="rightToLeft" />
				</td>
			</tr>
			<!-- 3 -->
			
			<!-- 4.6 -->
			<tr id="convsb">
				<td><g:Fieldlabel text="Shipping Bill No" isRequired="false" /></td>
				<td  width="300">
					<s:fielderror fieldName="convBean.sb_no" /> 
					<s:textfield name="convBean.sb_no" size="20" maxlength="7" cssClass="rightToLeft" /> 
				</td>
				
				<td><g:Fieldlabel text="Shipping Bill Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="convBean.sb_date_s" /> 
					<s:textfield name="convBean.sb_date_s" size="14" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
					<input type=button class=calB id="sbDateConventional"
							onclick="g_Calendar.show(event,'convBean.sb_date_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- 4.6 -->
			<!-- 5.5 -->
			<tr id="convcustom">
				<td><g:Fieldlabel text="Custom Declearation Document Id" isRequired="true" /></td>
				<td  width="300">
					<s:fielderror fieldName="convBean.cus_dec_id" /> 
					<s:textfield name="convBean.cus_dec_id" size="20" maxlength="20" /> 
				</td>
				
				<td><g:Fieldlabel text="Custom Declearation Document Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="convBean.cus_dec_doc_dt_s" /> 
					<s:textfield name="convBean.cus_dec_doc_dt_s" size="14" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
					<input type=button class=calB id="customDateConventional"
							onclick="g_Calendar.show(event,'convBean.cus_dec_doc_dt_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- 5.5 -->
			<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Consignee&nbsp;name" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="convBean.consignee_name" /> 
						<s:textfield name="convBean.consignee_name" size="30" maxlength="256" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
					</td>
					<td><g:Fieldlabel text="Consignor name" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="convBean.consignor_name" /> 
						<s:textfield name="convBean.consignor_name" size="30" maxlength="256" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
					</td>
				</tr>
			<!-- 4 -->
			<!-- 5 -->
				<tr id="package">
					<td><g:Fieldlabel text="No of Packages" isRequired="false" /></td>
					<td  width="300">
						<s:fielderror fieldName="convBean.no_of_packages" /> 
						<s:textfield name="convBean.no_of_packages" size="14" maxlength="13" cssClass="rightToLeft" /> 
					</td>
					
					<td><g:Fieldlabel text="Package Name" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="convBean.package_name" />
						<s:textfield name="convBean.package_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="convBean.package_cd" />
						<g:Lookup 
						  lookupID="lookUpPackageConv"
				          fieldNames="package_type_desc,package_type_code"
						  columnNames="Package Name"
					      textFieldNames="convBean.package_name,convBean.package_cd"
					      actionName="ImportExportApplicationAction.action" 
					      task="lookUpPackage" 
						  lookupTitle="Package"
					      height="200"
					      width="350"
						/>
					</td>
				</tr>
			<!-- 5 -->
			
			<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Quantity" isRequired="false" /></td>
					<td  width="300">
						<s:fielderror fieldName="convBean.quantity_weight" /> 
						<s:textfield name="convBean.quantity_weight" size="14" maxlength="13" cssClass="rightToLeft" /> 
					</td>
					
					<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="convBean.quantity_uom_name" />
						<s:textfield name="convBean.quantity_uom_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="convBean.quantity_uom" />
						
<%-- 						<g:Lookup  --%>
<!-- 						  lookupID="lookUpUOMConventional" -->
<!-- 				          fieldNames="uom_desc,uom_cd" -->
<!-- 						  columnNames="UOM,PCS Code" -->
<!-- 					      textFieldNames="convBean.quantity_uom_name,convBean.quantity_uom" -->
<!-- 					      actionName="ImportExportApplicationAction.action"  -->
<!-- 					      task="lookUpUom"  -->
<!-- 						  lookupTitle="Unit of Measurement" -->
<!-- 					      height="200" -->
<!-- 					      width="350" -->
<!-- 						/> -->
					</td>
				</tr>
			<!-- 6 -->
			<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="Quantity (In Tons)" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="convBean.qty_tons" /> 
						<s:textfield name="convBean.qty_tons" size="15" maxlength="15" cssClass="rightToLeft"/> 
					</td>
					
					<td><g:Fieldlabel text="FOB/CIF Value" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="convBean.fob_cif" /> 
						<s:textfield name="convBean.fob_cif" size="16" maxlength="13" cssClass="rightToLeft"/> 
					</td>
				</tr>
			<!-- 8 -->	
			<!-- 10 -->
			<tr>
				<td><g:Fieldlabel text="Country&nbsp;of&nbsp;Origin/Destination" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="convBean.org_des_country_name" />
					<s:textfield name="convBean.org_des_country_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
					<s:hidden name="convBean.org_des_country" />
					
					<g:Lookup 
					  lookupID="lookUpCountryConventional"
			          fieldNames="country_name,country_cd"
					  columnNames="Country"
				      textFieldNames="convBean.org_des_country_name,convBean.org_des_country"
				      actionName="ImportExportApplicationAction.action" 
				      task="lookUpCountry" 
					  lookupTitle="Country"
				      height="200"
				      width="350"
					/>
				</td>
				
				<td><g:Fieldlabel text="Port&nbsp;of&nbsp;Origin/Destination" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="convBean.org_des_port_name" />
					<s:textfield name="convBean.org_des_port_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
					<s:hidden name="convBean.org_des_port" />
					
					<g:Lookup 
					  lookupID="lookUpPortConventional"
			          fieldNames="port_nm,port_cd"
					  columnNames="Port"
				      textFieldNames="convBean.org_des_port_name,convBean.org_des_port"
				      actionName="ImportExportApplicationAction.action" 
				      task="lookUpPort" 
					  lookupTitle="Port"
				      height="200"
				      width="350"
					/>
				</td>
			</tr>
			<!-- 10 -->
			<!-- 11 -->
			<tr>
				<td><g:Fieldlabel text="Net Quantity (In Tons)" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="convBean.net_qty_ton" /> 
					<s:textfield name="convBean.net_qty_ton" size="15" maxlength="13" cssClass="rightToLeft"/> 
				</td>
			</tr>
			<!-- 11 -->
			</table>
			<table width="100%">
				<tr>
					<td align="right">
 					<a href="javascript:openReport();">IGM/Shipping Bill Report</a>
					</td>
				</tr>
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="okClickEditConventional" 
		 								    buttonId="portOperation.application.importExportApplication.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="CONVENTIONAL_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Conventional Cargo:"
					fieldNames="cargo_name,cargo_category_desc,hazardious_cargo_desc,trade_type_desc,consignee_name,consignor_name"
					columnNames="Cargo,Cargo Category,Hazardous,Trade type,Consignee,Consignor"
					columnLengths="20,10,10,10,20,20"
					hyperLinkdField="cargo_name" 
					primaryKeys="ia_ea_no,ia_ea_amend_srl_no,item_no"
					actionName="ImportExportApplicationAction.action" 
					task="onGridClickConventional" 
					tableHeightInPx="270"
					gridID="CONVENTIONAL_GRID"
					
        			deleteLinkAccessID="portOperation.application.importExportApplication.tab1.grid.delete"
					deleteLink="ImportExportApplicationAction.action"
					deleteLinkTask="onGridDeleteConventional"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			
		</div>
		<div class="tabbertab" id="containerTab" style="height:360px;overflow: auto;"  >
			<H2>Container Cargo Details</H2>
			<s:hidden name="contBean.ia_ea_no" />
			<s:hidden name="contBean.ia_ea_amend_srl_no" />
			<s:hidden name="contBean.container_srl_no" />
			<table>
				<!-- 1 -->
				<tr>
<%-- 					<td><g:Fieldlabel text="Container&nbsp;Number" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="contBean.container_no" />  --%>
<%-- 						<s:textfield name="contBean.container_no" size="20" maxlength="11"/>  --%>
<!-- 					</td> -->
					
					<td><g:Fieldlabel text="Container Length" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="contBean.cnt_len" /> 
						<!-- s:textfield name="contBean.cnt_len" size="3" maxlength="2" cssClass="rightToLeft" /> -->
						<s:select name="contBean.cnt_len" label="contLength"
								list="containerLengthList" listKey="key" listValue="value" headerKey="20" />
					</td>
					
					<td><g:Fieldlabel text="Number of Containers" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="contBean.qty_tons" /> 
						<s:textfield name="contBean.qty_tons" size="15" maxlength="15" cssClass="rightToLeft"/> 
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
<!-- 				<tr>	 -->
<%-- 					<td><g:Fieldlabel text="Container Code" isRequired="false" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="contBean.container_iso_name" />  --%>
<%-- 						<s:textfield name="contBean.container_iso_name" size="30" maxlength="200" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> --%>
<%-- 						<s:hidden name="contBean.ctr_iso_cd"/> --%>
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpContainerISOCodeContainer" -->
<!-- 					          fieldNames="ctr_desc,ctr_iso_cd,ctr_size" -->
<!-- 							  columnNames="Container Load" -->
<!-- 						      textFieldNames="contBean.container_iso_name,contBean.ctr_iso_cd,contBean.cnt_len" -->
<!-- 						      actionName="ImportExportApplicationAction.action"  -->
<!-- 						      task="lookUpContainerISOCode"  -->
<!-- 							  lookupTitle="Container Code" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="Container&nbsp;Category" isRequired="false" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:select name="contBean.container_category" label="Category" --%>
<!-- 							list="containerCatagoryDesc" listKey="key" listValue="value" headerKey="OWC" /> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 2 -->
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Loaded&nbsp;Container Type" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="contBean.ctr_load_name" /> 
						<s:textfield name="contBean.ctr_load_name" size="30" maxlength="200" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="contBean.ctr_load_cd"/>
						
						<g:Lookup 
							  lookupID="lookUpContainerLoadContainer"
					          fieldNames="ctr_load_desc,ctr_load_cd"
							  columnNames="Container Load"
						      textFieldNames="contBean.ctr_load_name,contBean.ctr_load_cd"
						      actionName="ImportExportApplicationAction.action" 
						      task="lookUpContainerLoad" 
							  lookupTitle="Loaded Container Type"
						      height="200"
						      width="350"
						/>
					</td>
					
<%-- 					<td><g:Fieldlabel text="Reffer" isRequired="false" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="contBean.reffer_flg" />  --%>
<%-- 						<s:select name="contBean.reffer_flg" label="Hazardous" --%>
<!-- 							list="hazardousCargoDesc" listKey="key" listValue="value" headerKey="Y" /> -->
<!-- 					</td> -->
				</tr>
				<!-- 3 -->
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Hazardous" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="contBean.hazardious_cargo" /> 
						<s:select name="contBean.hazardious_cargo" label="Hazardous"
							list="hazardousCargoDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
					<td><g:Fieldlabel text="Trade Type" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="contBean.trade_type" /> 
						<s:select name="contBean.trade_type" label="tradeType"
							list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F" onchange="tradeTypeContainer();"/>
					</td>
				</tr>
				<!-- 4 -->
				<!-- 5 -->
				
				<tr id="contigm">
					<td><g:Fieldlabel text="IGM No" isRequired="true" /></td>
					<td  width="300">
						<s:fielderror fieldName="contBean.igm_no" /> 
						<s:textfield name="contBean.igm_no" size="20" maxlength="7" cssClass="rightToLeft" /> 
					</td>
					
					<td><g:Fieldlabel text="IGM Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="contBean.igm_date_s" /> 
						<s:textfield name="contBean.igm_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
						<input type=button class=calB id="igmDateContainer"
								onclick="g_Calendar.show(event,'contBean.igm_date_s',false,'dd-mm-yyyy')">
					</td>
				</tr>
				<!-- 5 -->
				<!-- 6 -->
				<tr id="contline">
					<td><g:Fieldlabel text="Line No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="contBean.line_no" /> 
						<s:textfield name="contBean.line_no" size="5" maxlength="3" cssClass="rightToLeft"/>
					</td>
					
					<td><g:Fieldlabel text="Sub Line No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="contBean.sub_line_no" /> 
						<s:textfield name="contBean.sub_line_no" size="5" maxlength="3" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!--6 -->
				<!-- 7 -->
				<tr id="contsb">
					<td><g:Fieldlabel text="Shipping Bill No" isRequired="true" /></td>
					<td  width="300">
						<s:fielderror fieldName="contBean.sb_no" /> 
						<s:textfield name="contBean.sb_no" size="20" maxlength="7" cssClass="rightToLeft" /> 
					</td>
					
					<td><g:Fieldlabel text="Shipping Bill Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="contBean.sb_date_s" /> 
						<s:textfield name="contBean.sb_date_s" size="14" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
						<input type=button class=calB id="sbDateContainer"
								onclick="g_Calendar.show(event,'contBean.sb_date_s',false,'dd-mm-yyyy')">
					</td>
				</tr>
				<!-- 7 -->
				<!-- 7.5 -->
				<tr id="contcustom">
					<td><g:Fieldlabel text="Custom Declearation Document Id" isRequired="true" /></td>
					<td  width="300">
						<s:fielderror fieldName="contBean.cus_dec_id" /> 
						<s:textfield name="contBean.cus_dec_id" size="20" maxlength="20" /> 
					</td>
					
					<td><g:Fieldlabel text="Custom Declearation Document Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="contBean.cus_dec_doc_dt_s" /> 
						<s:textfield name="contBean.cus_dec_doc_dt_s" size="14" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
						<input type=button class=calB id="customDateContainer"
								onclick="g_Calendar.show(event,'contBean.cus_dec_doc_dt_s',false,'dd-mm-yyyy')">
					</td>
				</tr>
				<!-- 7.5 -->
				<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="Consignee&nbsp;name" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="contBean.consignee_name" /> 
						<s:textfield name="contBean.consignee_name" size="30" maxlength="256" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
					</td>
					<td><g:Fieldlabel text="Consignor name" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="contBean.consignor_name" /> 
						<s:textfield name="contBean.consignor_name" size="30" maxlength="256" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
					</td>
				</tr>
				<!-- 8 -->
				<!-- 10 -->
				<tr>
					<td><g:Fieldlabel text="Country&nbsp;of&nbsp;Origin/Destination" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="contBean.org_des_country_name" />
						<s:textfield name="contBean.org_des_country_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="contBean.org_des_country" />
						
						<g:Lookup 
						  lookupID="lookUpCountryContainer"
				          fieldNames="country_name,country_cd"
						  columnNames="Country"
					      textFieldNames="contBean.org_des_country_name,contBean.org_des_country"
					      actionName="ImportExportApplicationAction.action" 
					      task="lookUpCountry" 
						  lookupTitle="Country"
					      height="200"
					      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="Port&nbsp;of&nbsp;Origin/Destination" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="contBean.org_des_port_name" />
						<s:textfield name="contBean.org_des_port_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="contBean.org_des_port" />
						
						<g:Lookup 
						  lookupID="lookUpPortContainer"
				          fieldNames="port_nm,port_cd"
						  columnNames="Port"
					      textFieldNames="contBean.org_des_port_name,contBean.org_des_port"
					      actionName="ImportExportApplicationAction.action" 
					      task="lookUpPort" 
						  lookupTitle="Port"
					      height="200"
					      width="350"
						/>
					</td>
				</tr>
				<!-- 10 -->
				
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="okClickEditContainer" 
		 								    buttonId="portOperation.application.importExportApplication.tab2.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="CONTAINER_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Container Cargo:"
					fieldNames="cnt_len,qty_tons,ctr_load_name,consignee_name,consignor_name"
					columnNames="Length,Number of Containers,Container Load Type,Consignee,Consignor"
					columnLengths="5,10,20,15,15"
					hyperLinkdField="cnt_len" 
					primaryKeys="ia_ea_no,ia_ea_amend_srl_no,container_srl_no"
					actionName="ImportExportApplicationAction.action" 
					task="onGridClickContainer" 
					tableHeightInPx="270"
					gridID="CONTAINER_GRID"
					
        			deleteLinkAccessID="portOperation.application.importExportApplication.tab2.grid.delete"
					deleteLink="ImportExportApplicationAction.action"
					deleteLinkTask="onGridDeleteContainer"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
		</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.application.importExportApplication.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Import/Export Application Show Page" 
						     linkAccessId="portOperation.application.importExportApplication.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>
		<div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript">


function fn()
{
	
  var tabob = document.getElementById('conventionalTab');
  var tabob1 = document.getElementById('containerTab');
  var cargotype = document.getElementsByName('bean.manifest_cargo_type')[0].value;
  if(cargotype=='CNT' && tabob.className.indexOf('hide')==-1){setTab('tabberidx',0);alert("Conventional Cargo Details is not accessable since selected Cargo Type Is Container");}
  if(cargotype=='CON' && tabob1.className.indexOf('hide')==-1){setTab('tabberidx',0);alert("Container Details is not accessable since selected Cargo Type is Conventional");}
	
}
<%
Object isPageViewModeEnabled = request.getAttribute("_PAGE_VIEW_MODE_ENABLED");
%>
<% if(isPageViewModeEnabled != null && ((String)isPageViewModeEnabled).equals("true")){ %>
	remarksArea();
	buttonDisable();
<%}else{%>	
applicationType();
<%} %>
function remarksArea()
{
	document.getElementById('status_A').style.display="block";
	document.getElementById('status_R').style.display="block";
}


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

exemptedReason();
function exemptedReason()
{
	var exemptedValue=document.getElementsByName('bean.exempted')[0].value;
	//alert(exemptedValue);
	
	if(exemptedValue=='N')
	{
		var exembutton=document.getElementById("b_lookUpExemptionHeader");
		exembutton.style.display='none';
		document.getElementsByName('bean.exem_reason_name')[0].value="";
		document.getElementsByName('bean.exem_reason_cd')[0].value="";
	}
	if(exemptedValue=='Y')
	{
		var exembutton=document.getElementById("b_lookUpExemptionHeader");
		exembutton.style.display="inline-block";
	}
}



applicationType();
function applicationType()
{
	 var appType = document.getElementsByName('bean.purpose')[0].value;

	 if(appType=='I' || appType=="T")
	 {
// 		 document.getElementById("ImportExportApplicationAction_convBean_sb_no").className='rightToLeftReadOnlyTextBox';
// 		 document.getElementById("ImportExportApplicationAction_convBean_sb_no").readOnly=true;
// 		 document.getElementById("sbDateConventional").style.display='none';
		 
// 		 document.getElementById("ImportExportApplicationAction_convBean_line_no").className='rightToLeft';
// 		 document.getElementById("ImportExportApplicationAction_convBean_line_no").readOnly=false;
		 
// 		 document.getElementById("ImportExportApplicationAction_convBean_sub_line_no").className='rightToLeft';
// 		 document.getElementById("ImportExportApplicationAction_convBean_sub_line_no").readOnly=false;
		 
// 		 document.getElementById("ImportExportApplicationAction_convBean_igm_no").className='rightToLeft';
// 		 document.getElementById("ImportExportApplicationAction_convBean_igm_no").readOnly=false;
// 		 document.getElementById("igmDateConventional").style.display="inline-block";
		 
		 
		 document.getElementById("convigm").removeAttribute("style");
		 document.getElementById("convline").removeAttribute("style");
		 document.getElementById("convsb").style.display='none';
		 document.getElementById("ImportExportApplicationAction_convBean_sb_no").value="";
		 document.getElementById("ImportExportApplicationAction_convBean_sb_date_s").value="";

		 
		 
		 document.getElementById("contigm").removeAttribute("style");
		 document.getElementById("contline").removeAttribute("style");
		 document.getElementById("contsb").style.display='none';
		 document.getElementById("ImportExportApplicationAction_contBean_sb_no").value="";
		 document.getElementById("ImportExportApplicationAction_contBean_sb_date_s").value="";
		 
		 
		 
// 		 document.getElementById("ImportExportApplicationAction_contBean_sb_no").className='rightToLeftReadOnlyTextBox';
// 		 document.getElementById("ImportExportApplicationAction_contBean_sb_no").readOnly=true;
// 		 document.getElementById("sbDateContainer").style.display='none';
		 
// 		 document.getElementById("ImportExportApplicationAction_contBean_line_no").className='rightToLeft';
// 		 document.getElementById("ImportExportApplicationAction_contBean_line_no").readOnly=false;
		 
// 		 document.getElementById("ImportExportApplicationAction_contBean_sub_line_no").className='rightToLeft';
// 		 document.getElementById("ImportExportApplicationAction_contBean_sub_line_no").readOnly=false;
		 
// 		 document.getElementById("ImportExportApplicationAction_contBean_igm_no").className='rightToLeft';
// 		 document.getElementById("ImportExportApplicationAction_contBean_igm_no").readOnly=false;
// 		 document.getElementById("igmDateContainer").style.display="inline-block";
	 }
	 if(appType=='E')
	 {
// 		 document.getElementById("ImportExportApplicationAction_convBean_sb_no").className='rightToLeft';
// 		 document.getElementById("ImportExportApplicationAction_convBean_sb_no").readOnly=false;
// 		 document.getElementById("sbDateConventional").style.display="inline-block";
		 
// 		 document.getElementById("ImportExportApplicationAction_convBean_line_no").className='rightToLeftReadOnlyTextBox';
// 		 document.getElementById("ImportExportApplicationAction_convBean_line_no").readOnly=true;
		 
// 		 document.getElementById("ImportExportApplicationAction_convBean_sub_line_no").className='rightToLeftReadOnlyTextBox';
// 		 document.getElementById("ImportExportApplicationAction_convBean_sub_line_no").readOnly=true;
		 
// 		 document.getElementById("ImportExportApplicationAction_convBean_igm_no").className='rightToLeftReadOnlyTextBox';
// 		 document.getElementById("ImportExportApplicationAction_convBean_igm_no").readOnly=true;
// 		 document.getElementById("igmDateConventional").style.display='none';
		 
		 document.getElementById("convigm").style.display='none';
		 document.getElementById("convline").style.display='none';
		 document.getElementById("convsb").removeAttribute("style");
		 document.getElementById("ImportExportApplicationAction_convBean_line_no").value="";
		 document.getElementById("ImportExportApplicationAction_convBean_sub_line_no").value="";
		 document.getElementById("ImportExportApplicationAction_convBean_igm_no").value="";
		 document.getElementById("ImportExportApplicationAction_convBean_igm_date_s").value="";
		 
		 
		 document.getElementById("contigm").style.display='none';
		 document.getElementById("contline").style.display='none';
		 document.getElementById("contsb").removeAttribute("style");
		 document.getElementById("ImportExportApplicationAction_contBean_line_no").value="";
		 document.getElementById("ImportExportApplicationAction_contBean_sub_line_no").value="";
		 document.getElementById("ImportExportApplicationAction_contBean_igm_no").value="";
		 document.getElementById("ImportExportApplicationAction_contBean_igm_date_s").value="";
		 
// 		 document.getElementById("ImportExportApplicationAction_contBean_sb_no").className='rightToLeft';
// 		 document.getElementById("ImportExportApplicationAction_contBean_sb_no").readOnly=false;
// 		 document.getElementById("sbDateContainer").style.display="inline-block";
		 
// 		 document.getElementById("ImportExportApplicationAction_contBean_line_no").className='rightToLeftReadOnlyTextBox';
// 		 document.getElementById("ImportExportApplicationAction_contBean_line_no").readOnly=true;
		 
// 		 document.getElementById("ImportExportApplicationAction_contBean_sub_line_no").className='rightToLeftReadOnlyTextBox';
// 		 document.getElementById("ImportExportApplicationAction_contBean_sub_line_no").readOnly=true;
		 
// 		 document.getElementById("ImportExportApplicationAction_contBean_igm_no").className='rightToLeftReadOnlyTextBox';
// 		 document.getElementById("ImportExportApplicationAction_contBean_igm_no").readOnly=true;
// 		 document.getElementById("igmDateContainer").style.display='none';
	 }
	 tradeTypeConvantional();
	 tradeTypeContainer();
}

cargoCatagory();
function cargoCatagory()
{
	var cargoCatagory = document.getElementsByName('convBean.cargo_category')[0].value;
	if(cargoCatagory=='B')
	{
// 		document.getElementById("ImportExportApplicationAction_convBean_no_of_packages").readOnly=false;
// 		document.getElementById("ImportExportApplicationAction_convBean_no_of_packages").className='';
// 		document.getElementById("b_lookUpPackageConv").style.display="inline-block";
		
		document.getElementById("package").removeAttribute("style");
	}
	else
	{
// 		document.getElementById("ImportExportApplicationAction_convBean_no_of_packages").readOnly=true;
// 		document.getElementById("ImportExportApplicationAction_convBean_no_of_packages").className='readOnlyTextBox';
// 		document.getElementById("b_lookUpPackageConv").style.display='none';
		
		document.getElementById("package").style.display='none';
		document.getElementById("ImportExportApplicationAction_convBean_no_of_packages").value="";
		document.getElementById("ImportExportApplicationAction_convBean_package_name").value="";
		document.getElementById("ImportExportApplicationAction_convBean_package_cd").value="";
	}
}
tradeTypeConvantional();
function tradeTypeConvantional()
{
	var tradeTypeConv = document.getElementsByName('convBean.trade_type')[0].value;
	var appType = document.getElementsByName('bean.purpose')[0].value;
	
	if(tradeTypeConv=="F") 
	{
		if(appType=="I" || appType=="T")
		{
			document.getElementById("convigm").removeAttribute("style");
			document.getElementById("convline").removeAttribute("style");
			document.getElementById("convsb").style.display='none';
			document.getElementById("convcustom").style.display='none';
     		document.getElementById("ImportExportApplicationAction_convBean_sb_no").value="";
			document.getElementById("ImportExportApplicationAction_convBean_sb_date_s").value="";
			document.getElementById("ImportExportApplicationAction_convBean_cus_dec_id").value="";
			document.getElementById("ImportExportApplicationAction_convBean_cus_dec_doc_dt_s").value="";
		}
		if(appType=="E")
		{
			document.getElementById("convigm").style.display='none';
			document.getElementById("convline").style.display='none';
			document.getElementById("convsb").removeAttribute("style");
			document.getElementById("convcustom").style.display='none';
			document.getElementById("ImportExportApplicationAction_convBean_line_no").value="";
			document.getElementById("ImportExportApplicationAction_convBean_sub_line_no").value="";
			document.getElementById("ImportExportApplicationAction_convBean_igm_no").value="";
			document.getElementById("ImportExportApplicationAction_convBean_igm_date_s").value="";
			document.getElementById("ImportExportApplicationAction_convBean_cus_dec_id").value="";
			document.getElementById("ImportExportApplicationAction_convBean_cus_dec_doc_dt_s").value="";
		}
	}
	else
	{
		document.getElementById("convigm").style.display='none';
		document.getElementById("convline").style.display='none';
		document.getElementById("convsb").style.display='none';
		document.getElementById("convcustom").removeAttribute("style");
		document.getElementById("ImportExportApplicationAction_convBean_sb_no").value="";
		document.getElementById("ImportExportApplicationAction_convBean_sb_date_s").value="";
		document.getElementById("ImportExportApplicationAction_convBean_line_no").value="";
		document.getElementById("ImportExportApplicationAction_convBean_sub_line_no").value="";
		document.getElementById("ImportExportApplicationAction_convBean_igm_no").value="";
		document.getElementById("ImportExportApplicationAction_convBean_igm_date_s").value="";
	}
}


tradeTypeContainer();
function tradeTypeContainer()
{
	var tradeTypeCont = document.getElementsByName('contBean.trade_type')[0].value;
	var appType = document.getElementsByName('bean.purpose')[0].value;
	
	if(tradeTypeCont=="F") 
	{
		if(appType=="I" || appType=="T")
		{
			document.getElementById("contigm").removeAttribute("style");
			document.getElementById("contline").removeAttribute("style");
			document.getElementById("contsb").style.display='none';
			document.getElementById("contcustom").style.display='none';
			document.getElementById("ImportExportApplicationAction_contBean_sb_no").value="";
			document.getElementById("ImportExportApplicationAction_contBean_sb_date_s").value="";
			document.getElementById("ImportExportApplicationAction_contBean_cus_dec_id").value="";
			document.getElementById("ImportExportApplicationAction_contBean_cus_dec_doc_dt_s").value="";
		}
		if(appType=="E")
		{
			document.getElementById("contigm").style.display='none';
			document.getElementById("contline").style.display='none';
			document.getElementById("contsb").removeAttribute("style");
			document.getElementById("contcustom").style.display='none';
			document.getElementById("ImportExportApplicationAction_contBean_line_no").value="";
			document.getElementById("ImportExportApplicationAction_contBean_sub_line_no").value="";
			document.getElementById("ImportExportApplicationAction_contBean_igm_no").value="";
			document.getElementById("ImportExportApplicationAction_contBean_igm_date_s").value="";
			document.getElementById("ImportExportApplicationAction_contBean_cus_dec_id").value="";
			document.getElementById("ImportExportApplicationAction_contBean_cus_dec_doc_dt_s").value="";
		}
	}
	else
	{
		document.getElementById("contigm").style.display='none';
		document.getElementById("contline").style.display='none';
		document.getElementById("contsb").style.display='none';
		document.getElementById("contcustom").removeAttribute("style");
		document.getElementById("ImportExportApplicationAction_contBean_sb_no").value="";
		document.getElementById("ImportExportApplicationAction_contBean_sb_date_s").value="";
		document.getElementById("ImportExportApplicationAction_contBean_line_no").value="";
		document.getElementById("ImportExportApplicationAction_contBean_sub_line_no").value="";
		document.getElementById("ImportExportApplicationAction_contBean_igm_no").value="";
		document.getElementById("ImportExportApplicationAction_contBean_igm_date_s").value="";
		
	}
}

function openReport(params,task){ 
	var purpose=document.getElementsByName('bean.purpose')[0].value;
	
	var igm=document.getElementsByName('convBean.igm_no')[0].value;
	var igmDate=document.getElementsByName('convBean.igm_date_s')[0].value;
	
	var sb=document.getElementsByName('convBean.sb_no')[0].value;
	var sbDate=document.getElementsByName('convBean.sb_date_s')[0].value;
	
	var flag=false;
	if(purpose=='I' || purpose=='T')
	{
		if(igm=='')
		{
			alert("IGM No is Required.")
		}
		else if(igmDate=='')
		{
			alert("IGM Date is Required.")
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
			alert("Shipping Bill No is Required.")
		}
		else if(sbDate=='')
		{
			alert("Shipping Bill Date is Required.")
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
</script>
</html>