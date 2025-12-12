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
	<s:form action="AllotmentOrderGenerationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<s:hidden name="bean.application_date_s" />	
		<s:hidden name="bean.rent_req_amend_no" />
		<s:hidden name="bean.zone_id" />
		<s:hidden name="bean.vcn" />
		<s:hidden name="bean.application_date_s" />
		<s:hidden name="bean.rent_start_date" />
		<s:hidden name="bean.agent_category" />
		<s:hidden name="bean.status_flag" />
		<s:hidden name="bean.payment_mode" />	
	<div align="left" >
	  <!-- <div align="left" style="width:99%" id="tabberidx" class="tabber" > -->
		
		<!-- *** Allotment Order Generation Header Tab Starts Here***  -->
		<!-- <div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2> -->
	
		<table width="100%">
		<!-- R1 Start -->
		<tr>
				<td width="180"><g:Fieldlabel text="Allotment Order No" isRequired="false" /></td>
				<td>
				<s:fielderror fieldName="bean.allotment_order_no" />
				<s:textfield name="bean.allotment_order_no" size="30" id="alotNo" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
				
				</td>	
		</tr>
		<tr>
		<td><g:Fieldlabel text="Allotment Order Date" isRequired="true" /></td>
		<td>
				<s:fielderror fieldName="bean.allotment_order_date_s" />
				<s:textfield name="bean.allotment_order_date_s" size="12" />
<%-- 				onblur='check_date(this,10)' /> --%>
<%-- 				<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT> --%>
<%-- 							 readonly="true" cssClass="readOnlyTextBox" />					  --%>
<%-- 				<input type=button class=calB  onclick="g_Calendar.show(event,'bean.allotment_order_date_s',false,'dd-mm-yyyy')"> --%>
			</td>
			<td><g:Fieldlabel text="Request No" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.rent_req_document_no" />
				<s:textfield name="bean.rent_req_document_no"  readonly="true" cssClass="readOnlyTextBox" />
				
				<g:Lookup 
				  lookupID="lookupReqNo"
		          fieldNames="request_no,requested_area,party_name,vessel_no,vessel_name,cargo_cd_desc,open_covered,land_type,rent_basis,application_date_s,rent_start_date,party_code,cargo_code,land_type_code,open_covered,rent_basis,vcn"
				  columnNames="Request No,Requested Area(Sqm)"
			      textFieldNames="bean.rent_req_document_no,bean.requested_area,bean.agent_nm,bean.vessel_no,bean.vessel_name,bean.cargo_cd_desc,bean.OpenClosedFlag,bean.location_name,bean.rent_basis,bean.application_date_s,bean.rent_start_date,bean.party_code,bean.cargo_code,bean.location_code,bean.OpenClosedFlagDesc,bean.rentBasisDesc,bean.vcn"
			      actionName="AllotmentOrderGenerationAction.action" 
			      task="lookupReqNo" 
				  lookupTitle="Request No"
			      height="250"
			      width="300"
				/>
			</td>
			
			</tr>	
			<tr>
				<td><g:Fieldlabel text="Requested Area(Sqm)" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.requested_area" /> 
					<s:textfield name="bean.requested_area" size="16" readonly="true" cssClass="readOnlyTextBox" />
				</td>
				<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.party_code" /> 
					<s:textfield name="bean.agent_nm" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"
					/>
					<s:hidden name="bean.party_code"/>					

				</td>	
			</tr>
			<tr>
				<td><g:Fieldlabel text="Vessel No" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.vessel_no" /> 
					<s:textfield name="bean.vessel_no" size="18" readonly="true" cssClass="readOnlyTextBox"/>
					
				</td>	
				
				<td><g:Fieldlabel text="Vessel Name" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:textfield name="bean.vessel_name" size="30" readonly="true" cssClass="readOnlyTextBox" 
												onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				</td>					
			</tr>
			<!-- R3 End -->	
			<!-- R4 Start -->
			<tr>
				<td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cargo_code" /> 
					<s:textfield name="bean.cargo_cd_desc" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"
					/>
					<s:hidden name="bean.cargo_code"/>					

				</td>	
				<td><g:Fieldlabel text="Land Type" isRequired="false" /></td>
				<td>
					<s:hidden name="bean.OpenClosedFlag" />
			    	<s:select name="bean.OpenClosedFlagDesc" label="Open/Covered" 
			    	list="OpenClosedFlagDesc" listKey="key" listValue="value" disabled="true"/>
			    </td>
			    </tr>
			    <tr>	
				<td><g:Fieldlabel text="Location" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.location_code" /> 
					<s:textfield name="bean.location_name" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
					<s:hidden name="bean.location_code"/>					
				</td>			
				<%-- <td><g:Fieldlabel text="Allotment type" isRequired="false" /></td>	
				<td>
					<s:hidden name="bean.rent_basis" />
					<s:select name="bean.rentBasisDesc" label="RentReq" id="rentBas"
					list="rentBasisDesc" listKey="key" listValue="value" headerKey="W" disabled="true"/>
				</td> --%>
				
				<td><g:Fieldlabel text="Rent Basis" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_basis_desc" /> 
					<s:textfield name="bean.rent_basis_desc" size="15" readonly="true" cssClass="readOnlyTextBox" 
					/>
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Plot/Warehouse" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.groundLocDesc" />
				<s:textfield name="bean.groundLocDesc"  size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				<s:hidden name="bean.ground_location_code" />
				<s:hidden name="bean.position_id" />
				<s:hidden name="bean.w_val" />
				<s:hidden name="bean.m_val" />
				<g:Lookup 
							  lookupID="lookupPlotNo"
					          fieldNames="warehouse_desc,total_area,rate,rate_uom,warehouse_id,advance_amt_rate,ground_category,warehouse_type,warehouse_type_desc,w_val,m_val,position_id"
							  columnNames="Plot No,Area,Rate,Unit"
						      textFieldNames="bean.groundLocDesc,bean.quantity,bean.rate,bean.rate_uom,bean.ground_location_code,bean.advance_amount,a,b,c,bean.w_val,bean.m_val,bean.position_id"
						      actionName="AllotmentOrderGenerationAction.action" 
						      task="lookupPlotNo" 
							  lookupTitle="Plot No/Warehouse"
						      height="250"
						      width="300"
				/>
				</td>
				<td><g:Fieldlabel text="Area (SQM)" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.quantity" /> 
					<s:textfield name="bean.quantity" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				
				<tr>
				<td><g:Fieldlabel text="Bay From" isRequired="false" id="fromBayLabel"/></td>
				<td>
					<s:fielderror fieldName="bean.bay_from" /> 
					<s:textfield name="bean.bay_from" size="20" id="fromBay"/>
				</td>
				
				<td><g:Fieldlabel text="Bay To" isRequired="false" id="toBayLabel"/></td>
				<td>
					<s:fielderror fieldName="bean.bay_to" /> 
					<s:textfield name="bean.bay_to" size="20" id="toBay"/>
				</td>
				</tr>
				
				<tr>
				<td><g:Fieldlabel text="Rate" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.rate" /> 
					<s:textfield name="bean.rate" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					
					<s:hidden name="a" />
					<s:hidden name="b" />
					<s:hidden name="c" />
					
				</td>
				<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.rate_uom" /> 
					<s:textfield name="bean.rate_uom" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Advance Amount" isRequired="false" /></td>
			    <td>
			    <s:fielderror fieldName="bean.caution_deposit_opbal" />
			    <s:textfield name="bean.caution_deposit_opbal" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
			    </td>
<!-- BLOCKED PAYMENT MODE AS PER INSTRUCTION OF SUMAN DA, ONLY DEFAULT PCS,HIDDEN FIELD UPPER -->
<%-- 			    <td><g:Fieldlabel text="Payment Mode" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:select name="bean.payment_mode" label="payment"  --%>
<!-- 					list="paymentModeDesc" listKey="key" listValue="value" headerKey="E" onchange="enablePD();blankLOV();" /> -->
<!-- 				</td>	 -->
			   
				</tr>
			    <tr>
			    <td><g:Fieldlabel text="Cargo Quantity" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cargo_qty_mt" /> 
					<s:textfield name="bean.cargo_qty_mt" size="10" maxlength="10" />
				</td>
				 <td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.rejection_reason" /> 
					<s:textarea name="bean.rejection_reason" rows="2" cols="30" />
				</tr>
				<tr id="PD">
				<td><g:Fieldlabel text="Payment Ref. No" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.instrument_no" /> 
					<s:textfield name="bean.instrument_no" size="20" maxLength="20"/>
				</td>
				
				<td><g:Fieldlabel text="Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.instrument_date_s" /> 
					<s:textfield name="bean.instrument_date_s"  size="12" onblur='check_date(this,10)' />
					<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT>
				</td>
				</tr>
<!-- 			<tr>	 -->
<%-- 				<td width="190"><g:Fieldlabel text="Application No" isRequired="false" /></td> --%>
<!-- 				<td width="230"> -->
<%-- 					<s:fielderror fieldName="bean.application_no" />  --%>
<%-- 					<s:textfield name="bean.application_no" size="20" maxlength="10"/>  --%>
<!-- 				</td> -->
				
<%-- 				<td width="190"><g:Fieldlabel text="Application Date" isRequired="false" /></td> --%>
<!-- 				<td width = "190"> -->
<%-- 					<s:fielderror fieldName="bean.application_date_s" />  --%>
<%-- 					<s:textfield name="bean.application_date_s" readonly="true" size="15" --%>
<!-- 						         cssClass="readOnlyTextBox" /> -->
<!-- 					<input type=button class=calB  -->
<!-- 					onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')">					 -->
<!-- 				</td> -->
<!-- 			</tr> -->
			<!-- R1 End -->
			<!-- R2 Start -->
<!-- 			<tr> -->
<%-- 				<td width="190"><g:Fieldlabel text="Rent Start Date" isRequired="false" /></td> --%>
<!-- 				<td width = "190"> -->
<%-- 					<s:fielderror fieldName="bean.rent_start_date_s" />  --%>
<%-- 					<s:textfield name="bean.rent_start_date_s" readonly="true" size="20" --%>
<!-- 						         cssClass="readOnlyTextBox" /> -->
<!-- 					<input type=button class=calB  -->
<!-- 					onclick="g_Calendar.show(event,'bean.rent_start_date_s',true,'dd-mm-yyyy')">					 -->
<!-- 				</td> -->
				
<%-- 				<td width="190"><g:Fieldlabel text="Rent End Date" isRequired="false" /></td> --%>
<!-- 				<td width = "190"> -->
<%-- 					<s:fielderror fieldName="bean.rent_end_date_s" />  --%>
<%-- 					<s:textfield name="bean.rent_end_date_s" readonly="true" size="20" --%>
<!-- 						         cssClass="readOnlyTextBox" /> -->
<!-- 					<input type=button class=calB  -->
<!-- 					onclick="g_Calendar.show(event,'bean.rent_end_date_s',true,'dd-mm-yyyy')"> -->
<!-- 				</td> -->
<!-- 			</tr> -->
			<!-- R2 End -->
			<!-- R3 Start -->
<!-- 			<tr> -->
<%-- 				<td width="190"><g:Fieldlabel text="No Of Days" isRequired="false" /></td> --%>
<!-- 				<td width="190"> -->
<%-- 					<s:fielderror fieldName="bean.no_of_periods" />  --%>
<%-- 					<s:textfield name="bean.no_of_periods" size="10" maxlength="5" />  --%>
<!-- 				</td> -->
			<!-- R4 End -->
			<!-- R5 Start -->
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="UOM" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.uom" />  --%>
<%-- 					<s:textfield name="bean.uom_desc" size="20" readonly="true" --%>
<!-- 						         cssClass="readOnlyTextBox"/> -->
<%-- 					<s:hidden name="bean.uom"/>					 --%>
<!-- 				</td>		 -->
<%-- 				<td><g:Fieldlabel text="Area" isRequired="false"/></td> --%>
<!-- 				<td>	 -->
<%-- 					<s:fielderror fieldName="bean.quantity" /> 			 --%>
<%-- 					<s:textfield name="bean.quantity" size="20" maxlength="15" />  --%>
<!-- 				</td>	 -->
<!-- 			</tr> -->
			<!-- R5 End -->
			<!-- R6 Start -->
<!-- 			<tr>	 -->
<%-- 				<td><g:Fieldlabel text="Package Type" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.package_type_code" />  --%>
<%-- 					<s:textfield name="bean.package_type_desc" size="20" readonly="true" --%>
<!-- 						         cssClass="readOnlyTextBox"/> -->
<%-- 					<s:hidden name="bean.package_type_code"/>					 --%>
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookup_pack_type" -->
<!-- 					          fieldNames="package_type_desc,package_type_code" -->
<!-- 							  columnNames="Package Type" -->
<!-- 						      textFieldNames="bean.package_type_desc,bean.package_type_code" -->
<!-- 						      actionName="RentRequisitionAction.action" task="lookUpPackType"  -->
<!-- 							  lookupTitle="PackType" -->
<!-- 						      height="250" -->
<!-- 						      width="300" -->
<!-- 					/> -->
<!-- 				</td> -->
												
<!-- 			</tr> -->
			<!-- R6 End -->
			<!-- R7 Start -->
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="Hazardous Flag" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 			    	<s:select name="bean.dangerous_category_type" label="Dangerous Category"  --%>
<!-- 			    	list="dangerousCategoryTypeDesc" listKey="key" listValue="value" headerKey="N"/> -->
<!-- 			    </td>	 -->
<%-- 				<td><g:Fieldlabel text="Fresh Allotment" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 			    	<s:select name="bean.fresh_allotment" label="Fresh Allotment"  --%>
<!-- 			    	list="freshAllotmentDesc" listKey="key" listValue="value" headerKey="Y"/> -->
<!-- 			   </td> -->
<!-- 			</tr> -->
			<!-- R7 End -->
			<!-- R8 Start -->
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="Previous Allotment Number" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:textfield name="bean.previous_allotment_number" size="20" /> --%>
<!-- 				</td> -->
							
<%-- 				<td width="100"><g:Fieldlabel text="Allotment Order No" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.allotment_order_no" /> --%>
<%-- 				<s:textfield name="bean.allotment_order_no" size="30" id="alotNo" maxlength="20" readonly="true" cssClass="readOnlyTextBox" /> --%>
				
<!-- 				</td>	 -->
			<!-- R8 End -->	
			<!-- R9 Start -->	
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="Advance Amount" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.caution_deposit_opbal" /> --%>
<%-- 				<s:textfield name="bean.caution_deposit_opbal" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> --%>
<!-- 				</td> -->
			
<!-- 				<tr> -->
<!-- 				<td> -->
<!-- 					<div id='magicDiv_manVehicleType_div_S1' style='display:none'> -->
<%-- 					<g:Fieldlabel text="DD/Cheque/Cash" isRequired="false" /> --%>
<!-- 					</div> -->
<!-- 				</td> -->
<!-- 				<td> -->
<!-- 					<div id='magicDiv_manVehicleType_div_S2' style='display:none'> -->
<%-- 					<s:select name="bean.dd_chq_csh_flag" label="payment" id="ddChqCsID" --%>
<!-- 					list="ddChqCshFlagDesc" listKey="key" listValue="value" headerKey="C" -->
<!-- 					onchange="enableDdChqCash()"/> -->
<!-- 					</div> -->
<!-- 				</td>	 -->
<!-- 			</tr> -->
			<!-- R9 End -->	
<!-- 			<tr> -->
<!-- 				<td> -->
<!-- 					<div id='magicDiv_manVehicleType_div_S3' style='display:none'> -->
<!-- 					<div id='magicDiv_ddChqCshFlg_div_D1' style='display:none'> -->
<%-- 					<g:Fieldlabel text="Instrument Number" isRequired="false"/> --%>
<!-- 					</div> -->
<!-- 					</div> -->
					
<!-- 					<div id='magicDiv_manVehicleType_div_S3' style='display:none'> -->
<!-- 					<div id='magicDiv_ddChqCshFlg_div_Q1' style='display:none'> -->
<%-- 					<g:Fieldlabel text="Instrument Number" isRequired="false"/> --%>
<!-- 					</div> -->
<!-- 					</div> -->
<!-- 				</td> -->
<!-- 				<td>	 -->
<!-- 					<div id='magicDiv_manVehicleType_div_S4' style='display:none'> -->
<!-- 					<div id='magicDiv_ddChqCshFlg_div_D2' style='display:none'> -->
<%-- 					<s:fielderror fieldName="bean.instrument_no" /> 			 --%>
<%-- 					<s:textfield name="bean.instrument_no" size="23" maxlength="20"  />  --%>
<!-- 					</div> -->
<!-- 					</div> -->
<!-- 					<tr> -->
<!-- 					<td> -->
<!-- 					<div id='magicDiv_manVehicleType_div_S4' style='display:none'> -->
<!-- 					<div id='magicDiv_ddChqCshFlg_div_Q2' style='display:none'> -->
<%-- 					<s:fielderror fieldName="bean.instrument_no" /> 			 --%>
<%-- 					<s:textfield name="bean.instrument_no_desc" size="23" maxlength="20"  />  --%>
<!-- 					</div> -->
<!-- 					</div> -->
<!-- 					</td> -->
				
<!-- 					<td> -->
<!-- 					<div id='magicDiv_manVehicleType_div_S5' style='display:none'> -->
<!-- 					<div id='magicDiv_ddChqCshFlg_div_D3' style='display:none'> -->
<%-- 					<g:Fieldlabel text="Instrument Date" isRequired="false" /> --%>
<!-- 					</div> -->
<!-- 					</div> -->
<!-- 					</td> -->
<!-- 					</tr> -->
<!-- 					<div id='magicDiv_manVehicleType_div_S5' style='display:none'> -->
<!-- 					<div id='magicDiv_ddChqCshFlg_div_Q3' style='display:none'> -->
<%-- 					<g:Fieldlabel text="Instrument Date" isRequired="false" /> --%>
<!-- 					</div> -->
<!-- 					</div> -->
<!-- 				</td> -->
<!-- 				<td> -->
<!-- 					<div id='magicDiv_manVehicleType_div_S6' style='display:none'> -->
<!-- 					<div id='magicDiv_ddChqCshFlg_div_D4' style='display:none'> -->
<%-- 					<s:fielderror fieldName="bean.instrument_date_s" />  --%>
<%-- 					<s:textfield name="bean.instrument_date_s" readonly="true" size="15" --%>
<!-- 						         cssClass="readOnlyTextBox" /> -->
<!-- 					<input type=button class=calB  -->
<!-- 					onclick="g_Calendar.show(event,'bean.instrument_date_s',false,'dd-mm-yyyy')"> -->
<!-- 					</div> -->
<!-- 					</div> -->
					
<!-- 					<div id='magicDiv_manVehicleType_div_S6' style='display:none'> -->
<!-- 					<div id='magicDiv_ddChqCshFlg_div_Q4' style='display:none'> -->
<%-- 					<s:fielderror fieldName="bean.instrument_date_s" />  --%>
<%-- 					<s:textfield name="bean.instrument_date_s_desc" readonly="true" size="15" --%>
<!-- 						         cssClass="readOnlyTextBox" /> -->
<!-- 					<input type=button class=calB  -->
<!-- 					onclick="g_Calendar.show(event,'bean.instrument_date_s_desc',false,'dd-mm-yyyy')"> -->
<!-- 					</div> -->
<!-- 					</div> -->
<!-- 				</td> -->
<!-- 			</tr> -->
						
		</table>	
	<!-- </div> -->
	<!-- *** Allotment Order Generation Header Tab Ends Here *** -->
	
	
	
<!-- ************************************************************************************************** -->	
<!-- Detail Tab has been commented on 24.01.2013 by Prosenjit Dutta,as instructed by Subhabrata da. -->

	<!-- *** Allotment Order Generation Detail Tab Starts Here *** -->
	<%-- <div class="tabbertab" style="height:300px;overflow: auto;" >
	<H2>Allotment Order Generation</H2>
	<s:hidden name="detailBean.rent_req_document_no" />		
	<s:hidden name="detailBean.rent_req_amend_no" />
	<s:hidden name="detailBean.allot_order_dtl_no" />
	
	<table width="100%">
		<!-- R1 Start -->
		<tr>
		<td><g:Fieldlabel text="Position Id" isRequired="false" /></td>					
		<td>
			<s:fielderror fieldName="detailBean.position_id" /> 
			<s:textfield name="detailBean.warehouse_desc" size="20" readonly="true" cssClass="readOnlyTextBox" id="pid"/>
			<s:hidden name="detailBean.position_id"/>					
			<g:Lookup 
						lookupID="lookup_position"
					    fieldNames="warehouse_desc,position_id"
						columnNames="Warehouse Desc,Position ID"
						textFieldNames="detailBean.warehouse_desc,detailBean.position_id"
						actionName="AllotmentOrderGenerationAction.action" task="lookUpPosition" 
						lookupTitle="Position"
						height="250"
						width="300"
					/>
		</td>
		
		<td width="100"><g:Fieldlabel text="Total Area" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.total_area" />
				<s:textfield name="detailBean.total_area" size="30" maxlength="20" readonly="false" id="totArea" />
				
			</td>			
			
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		<tr>
		 <td><g:Fieldlabel text="UOM" isRequired="false" /></td>					
		 <td>
			<s:fielderror fieldName="detailBean.uom" /> 
			<s:textfield name="detailBean.uom_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.uom"/>					
<%-- 			<g:Lookup  --%>
<!-- 						lookupID="lookup_uom_dtl" -->
<!-- 					    fieldNames="uom_desc,uom_cd" -->
<!-- 						columnNames="UOM Desc,UOM ID" -->
<!-- 						textFieldNames="detailBean.uom_desc,detailBean.uom" -->
<!-- 						actionName="AllotmentOrderGenerationAction.action" task="lookUpUomDetail"  -->
<!-- 						lookupTitle="UOM" -->
<!-- 						height="250" -->
<!-- 						width="300" -->
<!-- 					/> -->
		 <%-- </td>
			<td><g:Fieldlabel text="Start Date" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.start_date_s" />
				<s:textfield name="detailBean.start_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'detailBean.start_date_s',false,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="End Date" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.end_date_s" />
				<s:textfield name="detailBean.end_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'detailBean.end_date_s',false,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R3 End -->

		</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForAllotmentOrderGenerationOnEditPage" buttonId="portOperation.transaction.allotmentOrderGeneration.tab.ok" buttonLabel="OK" gridID="allotmentOrderGeneration_grid_id"/>
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Allotment Order Generation Detail List"

	    fieldNames="allot_order_dtl_no,position_id,total_area,uom,start_date_s,end_date_s"
		columnNames="Allotment Order Detail,Position ID,Total Area,UOM,Start Date,End Date"
		columnLengths="10,10,10,10,10,10"
		hyperLinkdField="allot_order_dtl_no" primaryKeys="rent_req_document_no,rent_req_amend_no,allot_order_dtl_no"
		actionName="AllotmentOrderGenerationAction.action" task="onGridClickForAllotmentOrderGenerationOnEditPage" 

	    fieldNames="position_id,total_area,uom,start_date_s,end_date_s"
		columnNames="Position ID,Total Area,UOM,Start Date,End Date"
		columnLengths="10,10,10,10,10"
		hyperLinkdField="position_id" 
		primaryKeys="rent_req_document_no,rent_req_amend_no,allot_order_dtl_no"
		actionName="AllotmentOrderGenerationAction.action" 
		task="onGridClickForAllotmentOrderGenerationOnEditPage" 

		gridID="allotmentOrderGeneration_grid_id"
        tableHeightInPx="160"        
        
		deleteLink="AllotmentOrderGenerationAction.action"
		deleteLinkTask="onGridDeleteClickForAllotmentOrderGeneration"
		deleteLinkToolTip="Click to Delete this Allotment Order"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/>	 --%>

<!--  Previous Codes:Blocked By Ayan -->	
<!-- 		fieldNames="allot_order_dtl_no,position_id,total_area,uom,start_date_s,end_date_s" -->
<!-- 		columnNames="Allotment Order Detail,Position ID,Total Area,UOM,Start Date,End Date" -->
<!-- 		columnLengths="10,10,10,10,10,10" -->
	
		<!-- </div> -->
		<!-- *** Allotment Order Generation Detail Tab Ends Here *** -->
		<!-- </div> -->
		
		<!-- End of Comment by Prosenjit on 24.01.2013 -->
<!-- ************************************************************************************************** -->
		
		</div>
		
		<table width=100% >
			<tr>
				<td align="center"><%-- <g:SubmitButton buttonId="portOperation.transaction.allotmentOrderGeneration.edit.save" buttonLabel="Save" onClick="valueIns()"/> --%>
					<input type="submit" value="Save" onclick="valueIns();">
				</td>
			</tr>		
			<tr>
				<td align="left">			     
					<g:QuickLink text="Back to Allotment Order Generation show" task="show" />	          
				</td>
			</tr>
		</table>
		
   	
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	</s:form>
				
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<%-- <script type="text/javascript"  language="javascript">
			/* appDate();
		    function appDate() {		    	
		    	var elem1 = document.getElementById("appDt");
		    	elem1.disabled = true;		    	
		    } */
		    
			function statusChange(){
				
				var rejectRsn = document.forms[0].elements['bean.status_flag'].value;		
						
				if(rejectRsn == 'N'){
					
					document.forms[0].elements['bean.rejection_reason'].readOnly = false;
					document.forms[0].elements['bean.rejection_reason'].className = '';										
				}
				else 					//if(pdAcnt == 'E'){
					{					
					
					document.forms[0].elements['bean.rejection_reason'].readOnly = true;
					document.forms[0].elements['bean.rejection_reason'].value = "";
					document.forms[0].elements['bean.rejection_reason'].className = 'readOnlyTextBox';
				}
			}			   	   
</script> --%>

<script type="text/javascript"  language="javascript">

		enablePD();
		load();
		//comboBox();
		
		function enablePD ()
		{
			var paymentMode=document.forms[0].elements['bean.payment_mode'].value;
			var pdId=document.getElementById("PD");
			pdId.style.display="none";
// 			if(paymentMode=='P')
// 				{
// 					pdId.removeAttribute("style");
// 				}
// 			else
// 				{
// 					pdId.style.display="none";
// 				}
		}
		
		
		function load(){
			var cautionOpBal = document.forms[0].elements['bean.caution_deposit_opbal'].value;
			
			if(cautionOpBal != '')
				{
				document.forms[0].elements['bean.caution_deposit_opbal'].readOnly=true;
				document.forms[0].elements['bean.caution_deposit_opbal'].className ='rightToLeftReadOnlyTextBox';
				}		    	
			}
		
		/* Added By Soumita on 26.06.2013 as per new modifications instructed by Subhabrata da */
		var allotNo = document.forms[0].elements['bean.allotment_order_no'].value;
		var ground = allotNo.substring(14);

		if(ground=="WH")
			{
			document.getElementById("fromBayLabel").style.display='block';
			document.getElementById("toBayLabel").style.display='block';
			document.getElementById("fromBay").style.display='block';
			document.getElementById("toBay").style.display='block';
			}
		else
			{
			document.getElementById("fromBay").style.display='none';
			document.getElementById("toBay").style.display='none';
			document.getElementById("fromBayLabel").style.display='none';
			document.getElementById("toBayLabel").style.display='none';
			}
		
		/* function comboBox()
		{    
			var rentBasis = document.forms[0].elements['bean.rent_basis'].value;
			if(rentBasis=='W')
				{
					document.forms[0].elements['bean.rentBasisDesc'].value="Weekly";
				}
			else
				{
					document.forms[0].elements['bean.rentBasisDesc'].value="Monthly";
				}
// 			var paymentMode = document.forms[0].elements['bean.payment_mode'].value;
// 			if(paymentMode=='E')
// 				{
// 					document.forms[0].elements['bean.paymentModeDesc'].value="EDI";
// 				}
// 			else
// 				{
// 					document.forms[0].elements['bean.paymentModeDesc'].value="PD";
// 				}
			} */
		
		
 function blankLOV()
	{
		document.forms[0].elements['bean.instrument_no'].value="";
		document.forms[0].elements['bean.instrument_date_s'].value="";
	}


 
 
 function displayAlert()
	{
		var locationCode = document.forms[0].elements['bean.location_code'].value;
		if(locationCode=="")
		{
			alert("Please Select Request No.");
			return false;
		}
	}
		 
		
// 			statusView();
// 		    function statusView() {
		    	
// 		       	var elem1 = document.getElementById("appDt");
// 		    	var elem2 = document.getElementById("rentStartDt");
// 		    	var elem3 = document.getElementById("rentEndDt");
// 		    	var elem4 = document.getElementById("dCatg");
// 		    	var elem5 = document.getElementById("fAllot");
// 		    	var elem6 = document.getElementById("rentBas");
		    	
		    	
// 		    	var selStatus = document.forms[0].elements['bean.status_flag'].value;
// 		    	alert(document.forms[0].elements['bean.status_flag'].value);
		    	
// 		    	elem1.disabled = true;
// 		    	elem2.disabled = true;
// 		    	elem3.disabled = true;
// 		    	elem4.disabled = true;
// 		    	elem5.disabled = true;
// 		    	elem6.disabled = true;
		    	
		    	
// 				document.forms[0].elements['save'].disabled = false;
// 		    }
		    

// 	magicDiv("bean.payment_mode",false,"W","manVehicleType_div"); //Initially the fields won't appear.
	
// 	function enablePaymentMode(){
			
// 		magicDiv("bean.payment_mode",false,"E","manVehicleType_div"); //If other than E-EDI, then also disappear.
		
// 		}	

// 	magicDiv("bean.dd_chq_csh_flag",false,"X","ddChqCshFlg_div"); //Initially the fields won't appear.
	
// 	function enableDdChqCash(){
			
// 		magicDiv("bean.dd_chq_csh_flag",false,"C","ddChqCshFlg_div"); //If other than D(DD)/Q(Cheque), then also disappear.
					
// 		}			
	
// 		function valueIns(){
			
// 			var elem10 = document.getElementById("ddChqCsID").value;
// 			if(elem10 == 'Q'){
// 				/* document.forms[0].elements['bean.instrument_no'].value = null; */
// 				document.forms[0].elements['bean.instrument_no'].value = document.forms[0].elements['bean.instrument_no_desc'].value;
// 				document.forms[0].elements['bean.instrument_date_s'].value = document.forms[0].elements['bean.instrument_date_s_desc'].value;
// 			}
// 		}
	</script>
	
	
</html>