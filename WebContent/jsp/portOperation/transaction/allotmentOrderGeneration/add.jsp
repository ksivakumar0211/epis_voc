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
	<s:form action="AllotmentOrderGenerationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<s:hidden name="bean.vcn" />
		<s:hidden name="bean.application_date_s" />
		<s:hidden name="bean.rent_start_date" />
		<s:hidden name="bean.agent_category" />
		<s:hidden name="bean.status_flag" />
		<s:hidden name="bean.payment_mode" value="P"/>			
	<div align="left" >
	  
		<table width="100%">
		<!-- R1 Start -->
		<tr>
		<td><g:Fieldlabel text="Request No" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.rent_req_document_no" />
				<s:textfield tabindex="1" name="bean.rent_req_document_no" />
				<s:hidden name="bean.rentBasisDesc"/>	
				<g:Lookup 
				  lookupID="lookupReqNo"
		          fieldNames="request_no,requested_area,party_name,land_type,min_rate,rate_uom,rent_basis_desc,vessel_no,vessel_name,cargo_cd_desc,open_covered,rent_basis,application_date_s,rent_start_date,party_code,cargo_code,land_type_code,open_covered,rent_basis,vcn,agent_category,multi_fact"
				  columnNames="Request No,Requested Area(Sqm),Agent,Location,Min. Rate,Rate UOM,Rent Basis"
			      textFieldNames="bean.rent_req_document_no,bean.requested_area,bean.agent_nm,bean.location_name,bean.min_rate,bean.rateUom,bean.rent_basis_desc,bean.vessel_no,bean.vessel_name,bean.cargo_cd_desc,bean.OpenClosedFlag,bean.rent_basis,bean.application_date_s,bean.rent_start_date,bean.party_code,bean.cargo_code,bean.location_code,bean.OpenClosedFlagDesc,bean.rentBasisDesc,bean.vcn,bean.agent_category,bean.multi_fact"
			      actionName="AllotmentOrderGenerationAction.action" 
			      task="lookupReqNo" 
				  lookupTitle="Request No"
			      height="250"
			      width="500"
				/>
			</td>
			
		<td><g:Fieldlabel text="Allotment Order Date" isRequired="true" /></td>
		<td>
				<s:fielderror fieldName="bean.allotment_order_date_s" />
				<s:textfield name="bean.allotment_order_date_s" size="12" />
<%-- 				onblur='check_date(this,10)' /> --%>
<%-- 				<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT> --%>
<%-- 							 readonly="true" cssClass="readOnlyTextBox" />					  --%>
<%-- 				<input type=button class=calB  onclick="g_Calendar.show(event,'bean.allotment_order_date_s',false,'dd-mm-yyyy')"> --%>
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
					<s:textfield name="bean.agent_nm" size="30" readonly="true" cssClass="readOnlyTextBox" 
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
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
			    	list="OpenClosedFlagDesc" listKey="key" listValue="value" headerKey="OPEN" disabled="true"/>
			    </td>
			    </tr>
			    <tr>	
				<td><g:Fieldlabel text="Location" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.location_code" /> 
					<s:textfield name="bean.location_name" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
					<s:hidden name="bean.location_code"/>					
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
					<s:hidden name="bean.multi_fact"/>					
					<s:hidden name="bean.rent_basis" />
				</td>	
				
				</tr>
				<tr>
				<td><g:Fieldlabel text="Plot/Warehouse" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.groundLocDesc" />
				<s:textfield name="bean.groundLocDesc" tabindex="2" size="30" onclick="displayAlert();" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" onblur="specificTabIndex();"/>  
				<s:hidden name="bean.ground_location_code" />
				<s:hidden name="bean.position_id" />
				<s:hidden name="bean.w_val" />
				<s:hidden name="bean.m_val" />
				<s:hidden name="bean.ground_category" />
				<s:hidden name="bean.unit_length" />
				<s:hidden name="bean.unit_width" />
				<s:hidden name="bean.max_bay" />
				<s:hidden name="bean.rate" />
				<s:hidden name="bean.rate_uom" />
				<g:Lookup 
							  lookupID="lookupPlotNo"
					          fieldNames="warehouse_desc,total_area,warehouse_id,advance_amt_rate,ground_category,warehouse_type,warehouse_type_desc,w_val,m_val,position_id,unit_length,unit_width,max_bay,total_area,rate,rate_uom"
							  columnNames="Plot No,Area"
						      textFieldNames="bean.groundLocDesc,bean.quantity,bean.ground_location_code,bean.advance_amount,bean.ground_category,b,c,bean.w_val,bean.m_val,bean.position_id,bean.unit_length,bean.unit_width,bean.max_bay,bean.alloted_area,bean.rate,bean.rate_uom"
						      actionName="AllotmentOrderGenerationAction.action" 
						      task="lookupPlotNo" 
							  lookupTitle="Plot No/Warehouse"
						      height="250"
						      width="500"
						      paramFieldNames="Location"
						      paramLists="bean.location_code"
				/>
				</td>
				<td><g:Fieldlabel text="Total Area(SQM)" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.alloted_area" /> 
					<s:textfield name="bean.alloted_area" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				<tr>
				
				<tr>
				<td><g:Fieldlabel text="Bay From" isRequired="false" id="fromBayLabel"/></td>
				<td>
					<s:fielderror fieldName="bean.bay_from" /> 
					<s:textfield name="bean.bay_from" size="20" id="fromBay" onblur="calculateArea();"/>
				</td>
				
				<td><g:Fieldlabel text="Bay To" isRequired="false" id="toBayLabel"/></td>
				<td>
					<s:fielderror fieldName="bean.bay_to" /> 
					<s:textfield name="bean.bay_to" size="20" id="toBay" onblur="calculateArea();"/>
				</td>
				</tr>
				
				<tr>
				<%-- <td><g:Fieldlabel text="Rate" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.rate" /> 
					<s:textfield name="bean.rate" size="20" readonly="true" cssClass="readOnlyTextBox"/> --%>
					
				<td><g:Fieldlabel text="Rate" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.min_rate" /> 
					<s:textfield name="bean.min_rate" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="a" />
					<s:hidden name="b" />
					<s:hidden name="c" />
					
				</td>
				<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.rateUom" /> 
					<s:textfield name="bean.rateUom" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Advance Amount" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.advance_amount" /> 
					<s:textfield name="bean.advance_amount" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Cargo Quantity" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cargo_qty_mt" /> 
					<s:textfield name="bean.cargo_qty_mt" size="10"  maxlength="10" />
				</td>
<!-- BLOCKED PAYMENT MODE AS PER INSTRUCTION OF SUMAN DA, ONLY DEFAULT PCS,HIDDEN FIELD UPPER -->				
<%-- 				<td><g:Fieldlabel text="Payment Mode" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:select name="bean.payment_mode" label="payment"  --%>
<!-- 					list="paymentModeDesc" listKey="key" listValue="value" headerKey="E" onchange="enablePD();blankLOV();" /> -->
<!-- 				</td>	 -->
				</tr>
				<tr>
				
				<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.rejection_reason" /> 
					<s:textarea name="bean.rejection_reason" rows="2" cols="30" />
<%-- 					<s:textfield name="bean.rejection_reason" size="20" /> --%>
				</td>
				
				<td><g:Fieldlabel text="Alloted Area(SQM)" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.quantity" /> 
					<s:textfield name="bean.quantity" size="20" readonly="true" id="areaQty" cssClass="readOnlyTextBox" />
					<!-- onblur="validateArea(document.forms[0].elements['bean.quantity'].value);"/-->
				</td>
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
	
		
		</div>
		
		<table width=100% >
			<tr>
				<td align="center">
<!-- 					<input type="submit" value="Save" onclick="valueIns();"> -->
				<g:SubmitButton buttonId="portOperation.transaction.allotmentOrderGeneration.add.save" buttonLabel="Save"/>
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

	<script type="text/javascript"  language="javascript">
	
	var maxArea = "";
	var minArea = "";
	var multiFact = "";
	load();
	function load()
	{
		var date=new Date();
		var month=date.getMonth()+1;
		var day=date.getDate();
		var year=date.getFullYear();
				
		if(month<10)
			month="0"+month;
		if(day<10)
			day="0"+day;

		
		var today=day+"-"+month+"-"+year+" ";
		document.forms[0].elements['bean.allotment_order_date_s'].value=today;
		document.forms[0].elements['bean.allotment_order_date_s'].readOnly=true;
		document.forms[0].elements['bean.allotment_order_date_s'].className ='readOnlyTextBox';
		
		/* Added By Soumita on 26.06.2013 as per new modifications instructed by Subhabrata da */
		/* document.getElementById("fromBay").style.display='none';
		document.getElementById("toBay").style.display='none';
		document.getElementById("fromBayLabel").style.display='none';
		document.getElementById("toBayLabel").style.display='none'; */
		/* Adding Ends : Soumita */
		
		/* Added By Soumita on 26.06.2013 as per new modifications instructed by Subhabrata da */
		var ground = document.forms[0].elements['bean.ground_category'].value;
		var groundDesc = document.forms[0].elements['bean.groundLocDesc'].value;
		var groundLocDesc = groundDesc.substr(0,1);
			if(ground=="WAREHOUSE" || groundLocDesc =='W')
				{
				//document.forms[0].elements['bean.quantity'].readOnly=false;
				//document.forms[0].elements['bean.quantity'].className ='';
				document.getElementById("fromBayLabel").style.display='block';
				document.getElementById("toBayLabel").style.display='block';
				document.getElementById("fromBay").style.display='block';
				document.getElementById("toBay").style.display='block';
				}
			else
				{
				document.forms[0].elements['bean.quantity'].readOnly=true;
				document.forms[0].elements['bean.quantity'].className ='readOnlyTextBox';
				document.getElementById("fromBay").style.display='none';
				document.getElementById("toBay").style.display='none';
				document.getElementById("fromBayLabel").style.display='none';
				document.getElementById("toBayLabel").style.display='none';
				}
			/* Adding Ends : Soumita */
	}
	
	enablePD();
	
	function enablePD ()
	{
		var pdId=document.getElementById("PD");
		pdId.style.display="none";
// 		var paymentMode=document.forms[0].elements['bean.payment_mode'].value;
// 		var pdId=document.getElementById("PD");
// 		pdId.style.display="none";
// 		if(paymentMode=='P')
// 			{
// 			pdId.removeAttribute("style");
// 			}
// 		else
// 			{
// 				pdId.style.display="none";
// 			}
	}
	
	/* function afterLookup(lookupID)
	{    
		if(lookupID=="lookupReqNo")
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
// 		var paymentMode = document.forms[0].elements['bean.payment_mode'].value;
// 		if(paymentMode=='E')
// 			{
// 				document.forms[0].elements['bean.paymentModeDesc'].value="EDI";
// 			}
// 		else
// 			{
// 				document.forms[0].elements['bean.paymentModeDesc'].value="PD";
// 			}
		}
	} */
	
	 function blankLOV()
		{
			document.forms[0].elements['bean.instrument_no'].value="";
			document.forms[0].elements['bean.instrument_date_s'].value="";
		}
	
// 	magicDiv("bean.payment_mode",false,"W","manVehicleType_div"); //Initially the fields won't appear.
	
// 	function enablePaymentMode(){
			
// 		magicDiv("bean.payment_mode",false,"E","manVehicleType_div"); //If other than E-EDI, then also disappear.
// 		magicDiv("bean.payment_mode",false,"P","ddChqCshFlg_div");
		
// 		}	
	
// 		magicDiv("bean.dd_chq_csh_flag",false,"X","ddChqCshFlg_div"); //Initially the fields won't appear.
	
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

 function afterLookup(lookupID)
	{   
		if(lookupID=="lookupPlotNo" || lookupID=="lookup_bean.groundLocDesc")
		{
			//var advAmt = document.forms[0].elements['bean.advance_amount'].value;
			
			multiFact = document.forms[0].elements['bean.multi_fact'].value;
			maxArea = document.forms[0].elements['bean.quantity'].value;
			var rate = document.forms[0].elements['bean.min_rate'].value;

			/* var advAmt = document.forms[0].elements['bean.advance_amount'].value;
			var allotmentType = document.forms[0].elements['bean.rentBasisDesc'].value;
		
			if(allotmentType=="W")
				{
					var w_val =document.forms[0].elements['bean.w_val'].value;
				
					document.forms[0].elements['bean.advance_amount'].value = parseInt(advAmt)*parseInt(w_val);
				}
			else
				{
					if(allotmentType=="M")
						{
							var m_val =document.forms[0].elements['bean.m_val'].value;
						
							document.forms[0].elements['bean.advance_amount'].value = parseInt(advAmt)*parseInt(m_val);
						}
				} */
				
				/* Added By Soumita on 26.06.2013 as per new modifications instructed by Subhabrata da */
			var ground = document.forms[0].elements['bean.ground_category'].value;
			
			if(ground=="WAREHOUSE" || ground=='')
				{
				
				document.getElementById("fromBayLabel").style.display='block';
				document.getElementById("toBayLabel").style.display='block';
				document.getElementById("fromBay").style.display='block';
				document.getElementById("toBay").style.display='block';
				document.forms[0].elements['bean.bay_from'].value='';
				document.forms[0].elements['bean.bay_to'].value='';
				}
			else
				{
				document.forms[0].elements['bean.quantity'].readOnly=true;
				document.forms[0].elements['bean.quantity'].className ='readOnlyTextBox';
				document.getElementById("fromBay").style.display='none';
				document.getElementById("toBay").style.display='none';
				document.getElementById("fromBayLabel").style.display='none';
				document.getElementById("toBayLabel").style.display='none';
				}
			/* Adding Ends : Soumita */
			
			//var x=parseFloat(advAmt)*parseFloat(multiFact);
				
				// changes made according to Solution manager ticket number is 8000001544
				
				var x = parseFloat(maxArea)*parseFloat(rate)*parseFloat(multiFact);
				var amt = Math.round(x);
				document.forms[0].elements['bean.advance_amount'].value =amt; // parseInt(advAmt)*parseFloat(multiFact);
				
				// changes made according to Solution manager ticket number is 8000001544	
			
		}
	} 
 

 /* Added By Soumita on 26.06.2013 as per new modifications instructed by Subhabrata da */
 function calculateArea(){
	 
	 //document.forms[0].elements['bean.quantity'].readOnly=false;
	// document.forms[0].elements['bean.quantity'].className ='';
	 
	 var bay_from = document.forms[0].elements['bean.bay_from'].value;
	 var bay_to = document.forms[0].elements['bean.bay_to'].value;
	 var max_bay = document.forms[0].elements['bean.max_bay'].value;
	 var unit_length = document.forms[0].elements['bean.unit_length'].value;
	 var unit_width = document.forms[0].elements['bean.unit_width'].value;
	 //var quantity = document.forms[0].elements['bean.quantity'].value;
	 var multiFact = document.forms[0].elements['bean.multi_fact'].value;
	 var rate = document.forms[0].elements['bean.min_rate'].value;

	 if(bay_from!="")
		{ 
		 if(parseInt(bay_from)>0)
			 {
	 			if(bay_to == '')
					 {
						 bay_to = parseInt(bay_from)+1; 
						 document.forms[0].elements['bean.bay_to'].value=bay_to;
					 } 
			 
				else{
					if(parseInt(bay_to)>=0)
						{
							if(parseInt(bay_to) <= parseInt(max_bay))
								{
									 if(parseInt(bay_from)<=parseInt(bay_to))
									 {
										 no_of_bay = (parseInt(bay_to)-parseInt(bay_from))+1;
										 length = no_of_bay*unit_length;
										 width = 2*unit_width;
										 area=length*width;
										 minArea = area;
										 document.forms[0].elements['bean.quantity'].value=area;
										 document.forms[0].elements['bean.advance_amount'].value=parseInt(rate)*area*multiFact;
									 }
									 else
										 {
										 alert("Bay To should be greater or equal to than Bay From");
										 document.forms[0].elements['bean.bay_to'].value='';
										 document.forms[0].elements['bean.bay_to'].focus();
										 }
								}
							else
								{
								alert("Bay To should be less than or equal to maximum no. of bays");
								document.forms[0].elements['bean.bay_to'].value='';
								document.forms[0].elements['bean.bay_to'].focus();
								}
						}
						else
						{
							alert("Please Enter a Positive Integer for Bay To");
			 				document.forms[0].elements['bean.bay_to'].value='';
			 				document.forms[0].elements['bean.bay_to'].focus();
						}
					}
			 }
	 		else
	 			{
	 				alert("Please Enter a Positive Integer for Bay From");
	 				document.forms[0].elements['bean.bay_from'].value='';
	 				document.forms[0].elements['bean.bay_to'].focus();
	 			}
	 			
		 }
	 /* else
		 {
		 	alert("Bay From is required");
		 	document.forms[0].elements['bean.bay_from'].focus();
		 } */
	 
 }
 
 function validateArea()
 {
	var areaNew = document.forms[0].elements['bean.quantity'].value;
	var r = document.forms[0].elements['bean.min_rate'].value;

	if(parseInt(areaNew)>parseInt(maxArea))
		{
			alert("Area cannot exceed "+maxArea);
		}
	else
		{
			if(parseInt(areaNew)<parseInt(minArea))
				{
				alert("Area cannot be less than "+minArea);
				}
		} 
	document.forms[0].elements['bean.advance_amount'].value = parseFloat(areaNew)*parseFloat(r)*parseFloat(multiFact); 
 }
 
 function specificTabIndex()
 {
   var val=document.forms[0].elements['bean.ground_category'].value;

 	 if(val =='WAREHOUSE')
 		{
 		 document.forms[0].elements['bean.bay_from'].focus();
 		 document.forms[0].elements['bean.bay_from'].tabIndex=3;	
 		 document.forms[0].elements['bean.bay_to'].tabIndex=4;	
 		 document.forms[0].elements['bean.cargo_qty_mt'].tabIndex=5;
 		 document.forms[0].elements['bean.rejection_reason'].tabIndex=6;	
 		 document.forms[0].elements['bean.quantity'].tabIndex=7;
 		 document.getElementById("_submitButton").tabIndex=8;
 		}
 	 else
 		{
 		 document.forms[0].elements['bean.cargo_qty_mt'].focus();
 		 document.forms[0].elements['bean.cargo_qty_mt'].tabIndex=3;
 		 document.forms[0].elements['bean.rejection_reason'].tabIndex=4;	
 		 document.getElementById("_submitButton").tabIndex=5;
 		}

 }
 
 /* Adding Ends : Soumita */
 
 
 $(document).ready(function(){
	    setAutoComplete('AllotmentOrderGenerationAction.action','lookupAutoPlotNo','bean.groundLocDesc,bean.quantity,bean.ground_location_code,bean.advance_amount,bean.ground_category,b,c,bean.w_val,bean.m_val,bean.position_id,bean.unit_length,bean.unit_width,bean.max_bay,bean.alloted_area,bean.rate,bean.rate_uom',1, 'Plot No,150,Area,150','bean.location_code');
		//setAutoComplete('AllotmentOrderGenerationAction.action','lookupAutoPlotNo','bean.groundLocDesc,bean.quantity,bean.rate,bean.rate_uom,bean.ground_location_code,bean.advance_amount,a,b,c,bean.w_val,bean.m_val,bean.position_id',1, 'Plot No,150,Area,150,Rate,150,Unit,150', 'bean.location_code');
		setAutoComplete('AllotmentOrderGenerationAction.action','lookupAutoReqNo','bean.rent_req_document_no,bean.requested_area,bean.agent_nm,bean.location_name,bean.min_rate,bean.rateUom,bean.rent_basis_desc,bean.vessel_no,bean.vessel_name,bean.cargo_cd_desc,bean.OpenClosedFlag,bean.rent_basis,bean.application_date_s,bean.rent_start_date,bean.party_code,bean.cargo_code,bean.location_code,bean.OpenClosedFlagDesc,bean.rentBasisDesc,bean.vcn,bean.agent_category,bean.multi_fact',1, 'Request No,100,Requested Area(Sqm),75,Agent,150,Location,150,Min. Rate,50,Rate UOM,100,Rent Basis,100', null);
		
		if(document.forms[0].elements['bean.rent_req_document_no'].value=='')
			document.forms[0].elements['bean.rent_req_document_no'].focus();
		else
			document.forms[0].elements['bean.groundLocDesc'].focus();
 });
 
 function displayAlert()
	{
		var locationCode = document.forms[0].elements['bean.location_code'].value;
		if(locationCode=="")
		{
			alert("Please Select Request No.");
			return false;
		}
	}
	</script>
	
	
</html>