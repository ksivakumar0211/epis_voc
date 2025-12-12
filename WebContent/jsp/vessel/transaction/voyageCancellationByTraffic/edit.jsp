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

<s:form action="VoyageCancellationByTrafficAction" method="POST">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<!-- Priyanka added as per instruction of suvashish da @ 03.04.2013 -->
	<s:hidden name="bean.zone_id" />
	
<div align="center" ><div align="left" style="width:99%" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:250px;overflow:auto">
	<H2>Header</H2>
	
	<table>
		<!-- R1 Start -->
		<tr>
			<td><g:Fieldlabel text="Vessel&nbsp;No" isRequired="false" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>      
				<g:Lookup 
						  lookupID="lookupVslNo"
				          fieldNames="vessel_no,calinv_vcn,vessel_name,agent_name,expected_arrival_date_s,expected_departure_date_s,voyage_number,imo_number,vsl_type_nm,statusForeignCoastalDesc,dept_port_nm,last_port_nm,expected_draft,purpose_of_visit,call_sign,tot_num_20_ft_import,tot_num_20_ft_export,tot_num_40_ft_import,tot_num_40_ft_export,tot_container_tonnage,cargo_desc,cargo_tonnage,ship_operation_type,berthing,berthTypeDesc,voyage_type,deck_cargo_tonnage,ballastCargoBcDesc"
						  columnNames="Vessel No,VCN,Vessel Name,Shipping Agent,Expected Date of Arrival,Expected Date of Departure"
					      textFieldNames="bean.vessel_no,bean.calinv_vcn,bean.vessel_name,bean.agent_name,bean.expected_arrival_date_s,bean.expected_departure_date_s,bean.voyage_number,bean.imo_number,bean.vsl_type_nm,bean.statusForeignCoastalDesc,bean.dept_port_nm,bean.last_port_nm,bean.expected_draft,bean.purpose_of_visit,bean.call_sign,bean.tot_num_20_ft_import,bean.tot_num_20_ft_export,bean.tot_num_40_ft_import,bean.tot_num_40_ft_export,bean.tot_container_tonnage,bean.cargo_desc,bean.cargo_tonnage,bean.ship_operation_type,bean.berthing,bean.berthTypeDesc,bean.voyage_type,bean.deck_cargo_tonnage,bean.ballastCargoBcDesc"
					      actionName="VoyageCancellationByTrafficAction.action" 
					      task="lookupVslNo" 
						  lookupTitle="Vessel No"
					      height="200"
					      width="800"
				/>
			</td>
			<s:hidden name="bean.calinv_vcn" />
<%-- 			<td><g:Fieldlabel text="VCN" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.calinv_vcn" />  --%>
<%-- 				<s:textfield name="bean.calinv_vcn" size="20" readonly="true" cssClass="readOnlyTextBox"/>   --%>
<!-- 			</td> -->
			
<!-- 			</tr> -->
		<!-- R1 End -->
		
		<!-- R2 Start -->
<!-- 		<tr> -->
			<td><g:Fieldlabel text="Vessel Name" /></td>
				<td>
				<s:fielderror fieldName="bean.vessel_name" /> 
				<s:textfield name="bean.vessel_name" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
			<s:hidden name="bean.agent_name" />
<%-- 			<td><g:Fieldlabel text="Shipping Agent" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.agent_name" size="35" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  -->
<!-- 				</td> -->
			
		</tr>
		<!-- R2 End -->
		
		<!-- R3 Start -->
		<s:hidden name="bean.expected_arrival_date_s" />
		<s:hidden name="bean.expected_departure_date_s" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Expected Date of Arrival"/></td> --%>
<!-- 			<td> -->
<%-- 				<s:textfield name="bean.expected_arrival_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
<%-- 			<td><g:Fieldlabel text="Expected Date of Departure" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.expected_departure_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R3 End -->
		
		<!-- R4 Start -->
		<tr>
			
			<td><g:Fieldlabel text="Voyage Number" /></td>
				<td>
				<s:textfield name="bean.voyage_number" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<s:hidden name="bean.imo_number" />
<%-- 			<td><g:Fieldlabel text="IMO Number"/></td> --%>
<!-- 			<td> -->
<%-- 				<s:textfield name="bean.imo_number" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R4 End -->
		
		<!-- R5 Start -->
		<s:hidden name="bean.vsl_type_nm" />
		<s:hidden name="bean.statusForeignCoastalDesc" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Type of Vessel"/></td> --%>
<!-- 			<td> -->
				
<%-- 				<s:textfield name="bean.vsl_type_nm" size="30" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  -->
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Voyage Status" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.statusForeignCoastalDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R5 End -->
		
		<!-- R6 Start -->
		<s:hidden name="bean.dept_port_nm" />
		<s:hidden name="bean.last_port_nm" />
<!-- 		<tr> -->
	
<%-- 			<td><g:Fieldlabel text="Original port of Dept" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.dept_port_nm" size="25" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />  -->
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Last port of Call" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.last_port_nm" />  --%>
<%-- 				<s:textfield name="bean.last_port_nm" size="25" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />  -->
<!-- 			</td> -->
			
			
<!-- 		</tr> -->
		<!-- R6 End -->
		
		<!-- R6 Start -->
		<s:hidden name="bean.expected_draft" />
		<s:hidden name="bean.purpose_of_visit" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Expected Draft" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.expected_draft" />  --%>
<%-- 				<s:textfield name="bean.expected_draft" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Purpose of Visit" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.purpose_of_visit" size="20" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />  -->
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R6 End -->
		
		<!-- R7 Start -->
		<s:hidden name="bean.call_sign" />
		<s:hidden name="bean.tot_num_20_ft_import" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Call Sign"/></td> --%>
<!-- 			<td> -->
				
<%-- 				<s:textfield name="bean.call_sign" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Total number of 20 feet Container (I)" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.tot_num_20_ft_import" size="20" readonly="true" cssClass="readOnlyTextBox"/> --%>
<!-- 			</td> -->
			 
<!-- 		</tr> -->
		
		<!-- R7 End -->
		<!-- R8 Start -->
		<s:hidden name="bean.tot_num_20_ft_export" />
		<s:hidden name="bean.tot_num_40_ft_import" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Total number of 20 feet Container (E)" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.tot_num_20_ft_export" />  --%>
<%-- 				<s:textfield name="bean.tot_num_20_ft_export" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Total number of 40 feet & above Container (I)" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.tot_num_40_ft_import" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R8 End -->
		<!-- R9 Start -->
		<s:hidden name="bean.tot_num_40_ft_export" />
		<s:hidden name="bean.tot_container_tonnage" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Total number of 40 feet & above Container (E)" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.tot_num_40_ft_export" />  --%>
<%-- 				<s:textfield name="bean.tot_num_40_ft_export" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Total Container Tonnage" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.tot_container_tonnage" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R9 End -->
				
		<!-- R10 Start -->
		<s:hidden name="bean.cargo_desc" />
		<s:hidden name="bean.cargo_tonnage" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Cargo Description" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.cargo_desc" />  --%>
<%-- 				<s:textfield name="bean.cargo_desc" size="30" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />  -->
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Cargo Tonnage" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.cargo_tonnage" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R10 End -->
		<!-- R11 Start -->
		<s:hidden name="bean.ship_operation_type" />
		<s:hidden name="bean.berthing" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Ship Operation Type" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.ship_operation_type" />  --%>
<%-- 				<s:textfield name="bean.ship_operation_type" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Berthing Type" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.berthing" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R11 End -->
		
		<!-- R12 Start -->
		<s:hidden name="bean.berthTypeDesc" />
		<s:hidden name="bean.voyage_type" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Berth Type" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.berthTypeDesc" />  --%>
<%-- 				<s:textfield name="bean.berthTypeDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Voyage Type" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.voyage_type" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R12 End -->
		<!-- R13 Start -->
		<s:hidden name="bean.deck_cargo_tonnage" />
		<s:hidden name="bean.ballastCargoBcDesc" />
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Deck Cargo" isRequired="false"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.deck_cargo_tonnage" />  --%>
<%-- 				<s:textfield name="bean.deck_cargo_tonnage" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="In Ballast/with Cargo" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.ballastCargoBcDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
			
<!-- 		</tr> -->
		<!-- R13 End -->
		<!-- R14 Start -->
<!-- 		<tr> -->
			<td><g:Fieldlabel text="Voyage Cancelled" /></td>
				<td>
					<s:select name="bean.cancellationFlag" label="Voyage Cancelled"
						list="cancellationFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
					</td>
					</tr>
					<tr>
				<td><g:Fieldlabel text="Cancelled on" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.cancel_dt" />
					<s:textfield name="bean.cancel_dt" size="17" readonly="true" cssClass="readOnlyTextBox" />     			
						<!--  <input type=button class=calB onclick="g_Calendar.show(event,'bean.cancellationTime_s',true,'dd-mm-yyyy')" >  -->		
				</td> 
					<s:hidden name="bean.cancellationRemarks" />
<!-- 			</td> -->
<%-- 			<td><g:Fieldlabel text="Remarks" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.cancellationRemarks" size="30" maxLength="250"/>  --%>
<!-- 			</td>		 -->
		</tr>
		<!-- R14 End -->
		</table>	
	</div>
	<!-- *** Header Ends Here *** -->

	
	<!-- *** Cargo Detail Starts Here *** -->
	<div class="tabbertab" style="height:350px;overflow: auto;" >
	<H2>Cargo Detail</H2>
	
	<g:Grid tableLabel="Cargo Detail List"
	    fieldNames="cargo_type_desc"
		columnNames="Cargo Description"
		columnLengths="50"
		hyperLinkdField="na"
		primaryKeys="vessel_no,shifting_sl_no"
		actionName="VoyageCancellationByTrafficAction.action" task="na" 
		gridID="CargoDtl_grid_id"
        tableHeightInPx="300"        
     />	
     
	</div>
	<!-- *** Cargo Detail Ends Here *** -->
	
	</div>
	
	</div>
	
	<table width=100% >
		<%-- <tr>
		<td align="center"><g:SubmitButton buttonId="vessel.transaction.voyageCancellationByTraffic.add.save" classStyle="button_example" buttonLabel="Save"/></td>
		</tr>	 --%>
			
	<tr>
		<td align="right">	
		     
			<g:QuickLink text="Back to Vessel Allow Berth Prog Show" 
		                 task="show" />	          
		</td>
	</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
<script>

/* This function invokes after closing the LOV(s). */
	
	function afterLookup(lookupID)
	{    
		if(lookupID=="lookupVslNo")
		{
		document.forms[0].elements['task'].value='populateCargoDtl';
		var vcn = document.forms[0].elements['bean.calinv_vcn'].value;
		document.forms[0].submit();
		}
	}
	
/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
	
	
	</script>
</body>
		
	

</html>
