<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="DisowingCargoDetailsAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<table width="100%">			
		<!-- R1 Start -->
		<tr>				
		<td width="200"><g:Fieldlabel text="Unclaim Date"/></td>
		<td width="300">
				<s:fielderror fieldName="bean.unclaim_date_s" /> 
				<s:textfield name="bean.unclaim_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.unclaim_date_s',true,'dd-mm-yyyy')">
		</td>
		</tr>
		
		<tr>
		<td width="200"><g:Fieldlabel text="Allotment No."/></td>
		<td width="300">
			<s:fielderror fieldName="bean.allotment_no" /> 
			<s:textfield name="bean.allotment_no" maxlength="" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		<g:Lookup 
						  lookupID="lookupAllotOrder"
				          fieldNames="allotment_order_no,vessel_no,vessel_name,party_code,cargo_desc,uom_desc,caution_deposit_opbal,claim_paid_upto_s,last_rent_paid_date_s,agent_code,cargo_code,uom,area,location_code,location_desc,allotment_order_date_s"
						  columnNames="Allotment Order Number,Vessel No,Vessel Name,Agent Name,Cargo Name"
					      textFieldNames="bean.allotment_no,bean.vessel_no,bean.vessel_name,bean.agent_nm,bean.cargo_desc,bean.uom_desc,bean.advance_amt,bean.last_rent_claimed_dt_s,bean.rent_paid_date_upto_s,bean.agent_cd,bean.cargo_cd,bean.uom,bean.area,bean.warehouse_type,bean.warehouse_type_desc,bean.allotment_date_s"
					      actionName="DisowingCargoDetailsAction.action" 
					      task="lookupAllotOrder" 
						  lookupTitle="Allotment Details :"
					      height="300"
					      width="900"
				/>	      
		</td>
		
		
		<td><g:Fieldlabel text="Allotment Date"/></td>
		<td>
				<s:fielderror fieldName="bean.allotment_date_s" /> 
				<s:textfield name="bean.allotment_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.allotment_date_s',true,'dd-mm-yyyy')">
		</td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Agent Code"/></td>
		<td><s:textfield name="bean.agent_cd" maxlength="" size="20" readonly="true" cssClass="readOnlyTextBox"/></td>
		
		<td><g:Fieldlabel text="Agent Name"/></td>
		<td><s:textfield name="bean.agent_nm" maxlength="" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Vessel No"/></td>
		<td><s:textfield name="bean.vessel_no" maxlength="" size="20" readonly="true" cssClass="readOnlyTextBox"/>
<%-- 		<g:Lookup  --%>
<!-- 						  lookupID="lookupVessel" -->
<!-- 				          fieldNames="vessel_no,vessel_name" -->
<!-- 						  columnNames="Vessel No,Vessel Name" -->
<!-- 					      textFieldNames="bean.vessel_no,bean.vessel_name" -->
<!-- 					      actionName="DisowingCargoDetailsAction.action" task="lookupVessel"  -->
<!-- 						  lookupTitle="Vessel :" -->
<!-- 					      height="300" -->
<!-- 					      width="500" -->
<!-- 				/>	       -->
		</td>
		
		<td><g:Fieldlabel text="Vessel Name"/></td>
		<td><s:textfield name="bean.vessel_name" maxlength="" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Cargo"/></td>
		<td><s:hidden name="bean.cargo_cd"/>
		<s:textfield name="bean.cargo_desc" maxlength="" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/></td>
		
		<td><g:Fieldlabel text="UOM"/></td>
		<td><s:hidden name="bean.uom"/>
		<s:textfield name="bean.uom_desc" maxlength="" size="20" readonly="true" cssClass="readOnlyTextBox"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Consignee"/></td>
		<td><s:textfield name="bean.consignee_desc" maxlength="" size="30" readonly="true" cssClass="readOnlyTextBox"/>
		<s:hidden name="bean.consignee"></s:hidden>
		<g:Lookup 
						  lookupID="lookupConsignee"
				          fieldNames="consign_name,consignee_code"
						  columnNames="Consignee"
					      textFieldNames="bean.consignee_desc,bean.consignee"
					      actionName="DisowingCargoDetailsAction.action" task="lookupConsignee" 
						  lookupTitle="Consignee :"
					      height="300"
					      width="500"
				/>	      
		</td>
		
		<td><g:Fieldlabel text="Rental/Transit "/></td>
		<td width="250">
		<s:select name="bean.rental_transit_flag" label="Rental/Transit"
		list="rental_transit_flag_desc" listKey="key" listValue="value" headerKey="R"
		 onchange="onRentalTransitChange();"/></td>
		</tr>
		
		<tr>
		<td>
		<div id='magicDiv_rentalTransit_div_R1' style='display: none'>
		<g:Fieldlabel text="Area occupied"/>
		</div>
		</td>
		<td>
		<div id='magicDiv_rentalTransit_div_R2' style='display: none'>
		<s:textfield name="bean.area" maxlength="" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
		</div>
		</td>
		</tr>
		
		<tr>
		<td>
		<div id='magicDiv_rentalTransit_div_R3' style='display: none'>
		<g:Fieldlabel text="Ware House Type"/>
		</div>
		</td>
		
		<td>
		<div id='magicDiv_rentalTransit_div_R4' style='display: none'>
		<s:textfield name="bean.warehouse_type_desc" maxlength="" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
		<s:hidden name="bean.warehouse_type"></s:hidden>
<%-- 		<g:Lookup  --%>
<!-- 						  lookupID="lookupWareHouseType" -->
<!-- 				          fieldNames="warehouse_type_desc,warehouse_type" -->
<!-- 						  columnNames="Ware House Type" -->
<!-- 					      textFieldNames="bean.warehouse_type_desc,bean.warehouse_type" -->
<!-- 					      actionName="DisowingCargoDetailsAction.action" task="lookupWareHouseType"  -->
<!-- 						  lookupTitle="Ware House Type :" -->
<!-- 					      height="300" -->
<!-- 					      width="500" -->
<!-- 				/>	 -->
		</div>      
		</td>
		
		<td>
		<div id='magicDiv_rentalTransit_div_R5' style='display: none'>
		<g:Fieldlabel text="Weekly/Monthly"/>
		</div>
		</td>
		<td width="250">
		<div id='magicDiv_rentalTransit_div_R6' style='display: none'>
		<s:select name="bean.weekly_monthly" label="Weekly/Monthly"
		list="weekly_monthly_desc" listKey="key" listValue="value" headerKey="W"
		/>
		</div>
		</td>
		</tr>
		
		<tr>
		<td>
		<div id='magicDiv_rentalTransit_div_T1' style='display: none'>
		<g:Fieldlabel text="Lld/gate in date"/>
		</div>
		</td>
		
		<td>
		<div id='magicDiv_rentalTransit_div_T2' style='display: none'>
				<s:fielderror fieldName="bean.lld_gate_in_date_s" /> 
				<s:textfield name="bean.lld_gate_in_date_s" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.lld_gate_in_date_s',true,'dd-mm-yyyy')">
		</div>
		</td>
<!-- 		</tr> -->
		
<!-- 		<tr> -->
		<td>
		<div id='magicDiv_rentalTransit_div_T3' style='display: none'>
		<g:Fieldlabel text="Location"/>
		</div>
		</td>
		<td>
		<div id='magicDiv_rentalTransit_div_T4' style='display: none'>
		<s:textfield name="bean.location_desc" maxlength="" size="30" readonly="true" cssClass="readOnlyTextBox"/>
		<s:hidden name="bean.location_id"></s:hidden>
		<g:Lookup 
						  lookupID="lookupLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="Location"
					      textFieldNames="bean.location_desc,bean.location_id"
					      actionName="DisowingCargoDetailsAction.action" task="lookupLocation" 
						  lookupTitle="Location :"
					      height="300"
					      width="500"
				/>	
		</div>      
		</td>
		</tr>
		<tr>
		
		<td>
		<div id='magicDiv_rentalTransit_div_T5' style='display: none'>
		<g:Fieldlabel text="Foreign/Coastal"/>
		</div>
		</td>
		<td width="250">
		<div id='magicDiv_rentalTransit_div_T6' style='display: none'>
		<s:select name="bean.foreign_coastal" label="Foreign/Coastal"
		list="foreign_coastal_desc" listKey="key" listValue="value" headerKey="F"
		/>
		</div>
		</td>
		</tr>
		
		<tr>
		<td>
		<div id='magicDiv_rentalTransit_div_T7' style='display: none'>
		<g:Fieldlabel text="From Date"/>
		</div>
		</td>
		<td>
		<div id='magicDiv_rentalTransit_div_T8' style='display: none'>
				<s:fielderror fieldName="bean.from_date_s" /> 
				<s:textfield name="bean.from_date_s" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.from_date_s',true,'dd-mm-yyyy')">
		</div>
		</td>
		
		<td>
		<div id='magicDiv_rentalTransit_div_T9' style='display: none'>
		<g:Fieldlabel text="To Date"/>
		</div>
		</td>
		<td>
		<div id='magicDiv_rentalTransit_div_T10' style='display: none'>
				<s:fielderror fieldName="bean.to_date_s" /> 
				<s:textfield name="bean.to_date_s" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.to_date_s',true,'dd-mm-yyyy')">
		</div>
		</td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Bags Admitted"/></td>
		<td><s:textfield name="bean.bags_admitted" maxlength="" size="20"/></td>
		
		<td><g:Fieldlabel text="Quantity"/></td>
		<td><s:textfield name="bean.qty_admitted" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Bags Delivered"/></td>
		<td><s:textfield name="bean.bags_delivered" maxlength="" size="20"/></td>
		
		<td><g:Fieldlabel text="Quantity in mt"/></td>
		<td><s:textfield name="bean.qty_delivered" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		
		
		<td><g:Fieldlabel text="IGM/BE No"/></td>
		<td><s:textfield name="bean.igm_be_num" maxlength="" size="20"/></td>
		
		
		
  		<td><g:Fieldlabel text="Container No."/></td>
		<td><s:textfield name="bean.container_no" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Advance Amount"/></td>
		<td><s:textfield name="bean.advance_amt" maxlength="" size="20" readonly="true" cssClass="readOnlyTextBox"/></td>
		
		<td><g:Fieldlabel text="Landed Value"/></td>
		<td><s:textfield name="bean.landed_val" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Last Rent Claimed Date"/></td>
		<td>
				<s:fielderror fieldName="bean.last_rent_claimed_dt_s" /> 
				<s:textfield name="bean.last_rent_claimed_dt_s" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
		</td>
		
		<td><g:Fieldlabel text="Line Code"/></td>
		<td><s:textfield name="bean.line_cd" maxlength="" size="20"/></td>
		
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Rent Paid Date Upto"/></td>
		<td>
				<s:fielderror fieldName="bean.rent_paid_date_upto" /> 
				<s:textfield name="bean.rent_paid_date_upto_s" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
		</td>
		
		<td><g:Fieldlabel text="Reference"/></td>
		<td><s:textfield name="bean.reference" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Authorized By"/></td>
		<td><s:textfield name="bean.authorized_by" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Import/Export"/></td>
		<td width="250">
		<s:select name="bean.import_export_flag" label="Import/Export"
		list="import_export_flag_desc" listKey="key" listValue="value" headerKey="I"
		/>
		</td>
		
		<td><g:Fieldlabel text="FOB/CIF Value"/></td>
		<td><s:textfield name="bean.fob_cif_value" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Number Of 20 Feet Empty Container"/></td>
		<td><s:textfield name="bean.no_of_20ft_empty_container" maxlength="" size="20"/></td>
		
		<td><g:Fieldlabel text="Number Of 40 Feet Empty Container"/></td>
		<td><s:textfield name="bean.no_of_40ft_empty_container" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Remarks"/></td>
		<td><s:textfield name="bean.remarks" maxlength="" size="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="Auction Date"/></td>
		<td>
				<s:fielderror fieldName="bean.auction_date_s" /> 
				<s:textfield name="bean.auction_date_s" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.auction_date_s',true,'dd-mm-yyyy')">
				
		</td>
		
		<td><g:Fieldlabel text="Date Of Clearance"/></td>
		<td>
				<s:fielderror fieldName="bean.date_of_clearance_s" /> 
				<s:textfield name="bean.date_of_clearance_s" size="25" readonly="true" cssClass="readOnlyTextBox"/>
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.date_of_clearance_s',true,'dd-mm-yyyy')"> 
		</td>
		</tr>
		</table>
		<table width="10%" align="center">
			<tr>
				<td align="right"> 
						<g:MultiEntryButton task="calculateAmount" 
		 								    buttonId="cargoOperation.transaction.disowingCargoDetails.calculate" 
		 								    buttonLabel="Calculate" 
		 								    gridID="NA"/>
		 		</td>			
				<td align="left">
						<g:SubmitButton buttonId="cargoOperation.transaction.disowingCargoDetails.add.save" buttonLabel="Save"/>
				</td>
			</tr>
		</table>	
		
		<table width=100% >
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Disowing Cargo Details Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">

magicDiv("bean.rental_transit_flag", false, "R", "rentalTransit_div");
function onRentalTransitChange() {
	var rental_transit = document.getElementsByName('bean.rental_transit_flag')[0].value;
	if (rental_transit == "R") {
		var elem = document.getElementById("magicDiv_rentalTransit_div_R1");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_R2");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_R3");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_R4");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_R5");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_R6");
		elem.style.display = "inline-block";
		
		var elem = document.getElementById("magicDiv_rentalTransit_div_T1");
		elem.style.display = "none";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T2");
		elem.style.display = "none";
		document.getElementsByName('bean.lld_gate_in_date_s')[0].value = "";
		
		var elem = document.getElementById("magicDiv_rentalTransit_div_T3");
		elem.style.display = "none";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T4");
		elem.style.display = "none";
		document.getElementsByName('bean.location_desc')[0].value = "";
		document.getElementsByName('bean.location_id')[0].value = "";
		
		var elem = document.getElementById("magicDiv_rentalTransit_div_T5");
		elem.style.display = "none";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T6");
		elem.style.display = "none";
		document.getElementsByName('bean.foreign_coastal')[0].value = "";
		
		var elem = document.getElementById("magicDiv_rentalTransit_div_T7");
		elem.style.display = "none";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T8");
		elem.style.display = "none";
		document.getElementsByName('bean.from_date_s')[0].value = "";
		
		var elem = document.getElementById("magicDiv_rentalTransit_div_T9");
		elem.style.display = "none";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T10");
		elem.style.display = "none";
		document.getElementsByName('bean.to_date_s')[0].value = "";
	} else {

		var elem = document.getElementById("magicDiv_rentalTransit_div_R1");
		elem.style.display = "none";
		var elem = document.getElementById("magicDiv_rentalTransit_div_R2");
		elem.style.display = "none";
		document.getElementsByName('bean.area')[0].value = "";
		
		var elem = document.getElementById("magicDiv_rentalTransit_div_R3");
		elem.style.display = "none";
		var elem = document.getElementById("magicDiv_rentalTransit_div_R4");
		elem.style.display = "none";
		document.getElementsByName('bean.warehouse_type_desc')[0].value = "";
		document.getElementsByName('bean.warehouse_type')[0].value = "";
		
		var elem = document.getElementById("magicDiv_rentalTransit_div_R5");
		elem.style.display = "none";
		var elem = document.getElementById("magicDiv_rentalTransit_div_R6");
		elem.style.display = "none";
		document.getElementsByName('bean.weekly_monthly')[0].value = "";
		
		var elem = document.getElementById("magicDiv_rentalTransit_div_T1");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T2");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T3");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T4");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T5");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T6");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T7");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T8");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T9");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_rentalTransit_div_T10");
		elem.style.display = "inline-block";
	}
	magicDiv("bean.rental_transit_flag", false, "Z", "rental_transit_flag");

}
</script>
</html>