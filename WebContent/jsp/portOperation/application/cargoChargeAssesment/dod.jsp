<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
//String status = request.getParameter("status");
String status1 = request.getSession().getAttribute("SUBMIT").toString();
%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="CargoChargeAssesmentDODAction" method="POST">

	<s:hidden name="task" value="done" />
	<s:hidden name="pk" value="" />	
	<s:hidden name="lpk" value="" />
	
	
	
	<div align="center" style="overflow : auto;" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<!-- Detail Starts -->
	<div class="tabbertab" style="height:360px;overflow: auto;" >
			<H2>Requisition For Cargo Charge Assessment Detail</H2>
			<table>
			<!-- Hidden PK -->
			<s:hidden name="bean.reqcoc_cargo_number" />
			<s:hidden name="bean.reqcoc_document_number" />
			<s:hidden name="bean.reqcoc_amendment_number" />
			<%-- <s:hidden name="bean.statusDraftSubmit" value="<%=status1 %>"/> --%>
			
			<!-- Hidden PK -->
			
			<tr>
			<td width="150"><g:Fieldlabel text="Record number" isRequired="true" /></td>
			<td width="250">
			<input type="hidden" name="bean.statusDraftSubmit" value="<%=status1 %>" />
			<s:fielderror fieldName="bean.record_number" /> 
			<s:textfield name="bean.record_number" size="10" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<!-- below 2 fields modified on 23.02.2013 by Prosenjit. -->
			<td width="150"><g:Fieldlabel text="Service type" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.service_type" /> 
			<%-- <s:textfield name="bean.service_type_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/> --%>
			<s:textfield name="bean.service_type" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			<%-- <s:hidden name="bean.service_type"></s:hidden> --%>
			</td>
			
			<td width="150"><g:Fieldlabel text="Sub-Service type" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.sub_service_type" /> 
			<%-- <s:textfield name="bean.sub_service_type_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/> --%>
			<s:textfield name="bean.sub_service_type" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			<%-- <s:hidden name="bean.sub_service_type"></s:hidden> --%>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Cargo type" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.cargo_type"/> 
			<s:textfield name="bean.cargo_type_desc" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.cargo_type" />
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS Cargo Type Code" /></td>
			<td width="250">
			<s:textfield name="bean.pcs_cargo_type_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			
			
			
			<td width="150"><g:Fieldlabel text="Cargo CIF Value" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.cargo_value_cif" /> 
			<s:textfield name="bean.cargo_value_cif" size="10" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Quantity 1" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.quantity_weight1" /> 
			<s:textfield name="bean.quantity_weight1" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Quantity1" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.uom1" /> 
			<s:textfield name="bean.uom_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.uom1" />
			
			
			</td>
			<td width="150"><g:Fieldlabel text="PCS UOM Code For Quantity1" /></td>
			<td width="250">
			<s:textfield name="bean.pcs_uom_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Quantity 2" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.quantity_weight2" /> 
			<s:textfield name="bean.quantity_weight2" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Quantity2" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.uom2" /> 
			<s:textfield name="bean.uom2_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.uom2" />
			
			
			</td>
			<td width="150"><g:Fieldlabel text="PCS UOM Code For Quantity2" /></td>
			<td width="250">
			<s:textfield name="bean.pcs_uom2_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Volume" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.volume" /> 
			<s:textfield name="bean.volume" size="10" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Unit Of Volume" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.unit_of_volume" /> 
			<s:textfield name="bean.unit_of_volume_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.unit_of_volume" />
			
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS UOM Code For Volume" /></td>
			<td width="250">
			<s:textfield name="bean.pcs_uom_of_volume_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			
			</tr>
			
			<tr>
			
			
			<td width="150"><g:Fieldlabel text="No of Package" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.no_of_package" /> 
			<s:textfield name="bean.no_of_package" size="10" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Type of Package" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.type_of_package" /> 
			<s:textfield name="bean.type_of_package_desc" size="10" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.type_of_package" />
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS Package Type Code" /></td>
			<td width="250">
			<s:textfield name="bean.pcs_type_of_package_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Weight of Cargo for Demurrage" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.weight_demurrage" /> 
			<s:textfield name="bean.weight_demurrage" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Demurrage Quantity" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.uom_demurrage" /> 
			<s:textfield name="bean.uom_demurrage_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.uom_demurrage" />
			
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS UOM Code For Demurrage Quantity" /></td>
			<td width="250">
			<s:textfield name="bean.pcs_uom_demurrage_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			
			<td width="150"><g:Fieldlabel text="General landing Date" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.landing_date_s" /> 
			<s:textfield name="bean.landing_date_s" size="16" readonly="true" cssClass="readOnlyTextBox"/>  
			
			</td>
			
			<td width="150"><g:Fieldlabel text="Destination Nepal/Bhutan" isRequired="true"/></td>
			<td width="250">
			<s:fielderror fieldName="bean.destination" /> 
			<s:hidden name="bean.destination"></s:hidden>
			<s:select name="bean.destination" label="Destination Nepal/Bhutan"
			list="destinationDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Mode of Operation" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.mode_of_operation" /> 
			<s:hidden name="bean.mode_of_operation"></s:hidden>
			<s:select name="bean.mode_of_operation" label="Destination Nepal/Bhutan"
			list="modeOfOperationDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="No of DO" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.no_of_do" /> 
			<s:textfield name="bean.no_of_do" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Back to town" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.back_to_town" /> 
			<s:textfield name="bean.back_to_town" size="5" maxlength="1" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Disposal Mode" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.disposal_mode" /> 
			<s:hidden name="bean.disposal_mode"></s:hidden>
			<s:select name="bean.disposal_mode" label="Disposal Mode"
			list="disposalModeDesc" listKey="key" listValue="value" headerKey="L" disabled="true"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Area Occupied" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.area_occupied" /> 
			<s:textfield name="bean.area_occupied" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Is Charitable" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.is_charitable" /> 
			<s:hidden name="bean.is_charitable"></s:hidden>
			<s:select name="bean.is_charitable" label="Is Charitable"
			list="isCharitableDesc" listKey="key" listValue="value" headerKey="L" disabled="true"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="ICD Code" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.icd_code" /> 
			<s:textfield name="bean.icd_code" size="5" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Date till demurrage to be paid" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.date_demurrage_paid_s" /> 
			<s:textfield name="bean.date_demurrage_paid_s" size="16" readonly="true" cssClass="readOnlyTextBox"/>  
			</td>
			
			<td width="150"><g:Fieldlabel text="Handling type" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.handling_type" /> 
			<s:hidden name="bean.handling_type"></s:hidden>
			<s:select name="bean.handling_type" label="Handling type"
			list="handlingTypeDesc" listKey="key" listValue="value" headerKey="M" disabled="true"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Cargo FOB Value" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.cargo_value_fob" /> 
			<s:textfield name="bean.cargo_value_fob" size="10" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>		
			</table>
			
	</div>
	<!-- Detail Ends -->
	
	<!-- DOD 1 starts -->
	<div class="tabbertab" style="height:360px;overflow: auto;">
	<H2>Container Details</H2>
	<table>
	<!-- Hidden PK -->
	<s:hidden name="contDODBean.reqcoc_cargo_number" />
	<s:hidden name="contDODBean.reqcoc_document_number" />
	<s:hidden name="contDODBean.reqcoc_amendment_number" />
	<s:hidden name="contDODBean.reqcoc_cont_no" />
	<!-- Hidden PK -->
	<tr>
		<td width="170"><g:Fieldlabel text="Record Number" isRequired="true"/></td>
		<td width="200">
		<s:fielderror fieldName="contDODBean.record_number" /> 
		<s:textfield name="contDODBean.record_number" size="15" maxlength="6"/>
		</td>
		
		<td width="130"><g:Fieldlabel text="Container No" /></td>
		<td width="200">
		<s:fielderror fieldName="contDODBean.container_number" /> 
		<s:textfield name="contDODBean.container_number" size="15" maxlength="10"/>
		</td>
		
		<td width="100"><g:Fieldlabel text="Container Status" /></td>
		<td width="200">
		<s:fielderror fieldName="contDODBean.container_status" /> 
		<s:textfield name="contDODBean.container_status" size="35" maxlength="250" />
		<%-- <s:textfield name="contDODBean.container_status_desc" size="15" maxlength="250" readonly="true" cssClass="readOnlyTextBox"/> --%>
		<%-- <s:hidden name="contDODBean.container_status" />
		<g:Lookup 
			lookupID="lookUpContainerStatus"
			fieldNames="ctr_load_desc,ctr_load_cd"
			columnNames="Container Status"
			textFieldNames="contDODBean.container_status_desc,contDODBean.container_status"
			actionName="CargoChargeAssesmentDODAction.action" 
			task="lookUpContainerStatus" 
			lookupTitle="Container Status"
			height="200"
			width="350"
		/> --%>
		</td>
	</tr>
	</table>
	
	<table width="100%">
		<tr>
			<td align="right">
 				<g:MultiEntryButton task="okClickForContDOD" 
	 								buttonId="portOperation.application.cargoChargeAssesment.contDOD.ok" 
	 								buttonLabel="OK" 
	 								gridID="CONTAINER_DOD_GRID"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Container Details:"
			fieldNames="record_number,container_number,container_status"
			columnNames="Record Number,Container No,Container Status"
			columnLengths="20,20,20"
			hyperLinkdField="record_number" 
			primaryKeys="reqcoc_cont_no,reqcoc_cargo_number,reqcoc_document_number,reqcoc_amendment_number"
			actionName="CargoChargeAssesmentDODAction.action" 
			task="onGridClickContainerDOD" 
			tableHeightInPx="190"
			gridID="CONTAINER_DOD_GRID"
			
			deleteLinkAccessID="portOperation.application.cargoChargeAssesment.contDOD.grid.delete"
			deleteLink="CargoChargeAssesmentDODAction.action"
			deleteLinkTask="onGridDeleteContainerDOD"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
	</div>
	<!-- DOD 1 ends -->
	
	<!-- DOD 2 starts -->
	<div class="tabbertab" style="height:360px;overflow: auto;">
	<H2>Commodity Details</H2>
	<table>
	<!-- Hidden PK -->
	<s:hidden name="commDODBean.reqcoc_cargo_number" />
	<s:hidden name="commDODBean.reqcoc_document_number" />
	<s:hidden name="commDODBean.reqcoc_amendment_number" />
	<s:hidden name="commDODBean.reqcoc_comm_no"></s:hidden>
	<!-- Hidden PK -->
	<tr>
		<td width="150"><g:Fieldlabel text="Record Number" isRequired="true"/></td>
		<td width="200">
		<s:fielderror fieldName="commDODBean.record_number"/> 
		<s:textfield name="commDODBean.record_number" size="15" maxlength="6"/>
		</td>
		
		<td width="110"><g:Fieldlabel text="HS Commodity" /></td>
		<td width="200">
		<s:fielderror fieldName="commDODBean.comm_code" /> 
		<!-- LOV field has been added on 23.02.2013 by Prosenjit,as instructed by Subhabrata da. -->
		
		<%-- <s:textfield name="commDODBean.comm_code" size="15" maxlength="10" /> --%>
		<s:textfield name="commDODBean.hs_comm_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		<s:hidden name="commDODBean.comm_code" />
		<g:Lookup 
			lookupID="lookUp_CommodityCode"
			fieldNames="cargo_cd_desc,pcs_cargo_cd,cargo_cd"
			columnNames="HS Commodity,PCS Commodity Code"
			textFieldNames="commDODBean.hs_comm_desc,commDODBean.pcsCommCode,commDODBean.comm_code"
			actionName="CargoChargeAssesmentDODAction.action" 
			task="lookUpCommodityCode" 
			lookupTitle="HS Commodity"
			height="200"
			width="350"
		/>
		</td>
		
		<td width="150"><g:Fieldlabel text="PCS Commodity Code" isRequired="false"/></td>
		<td width="200">
		<s:fielderror fieldName="commDODBean.pcsCommCode"/> 
		<s:textfield name="commDODBean.pcsCommCode" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
	</tr>	
	
	<tr>
		<td width="100"><g:Fieldlabel text="Commodity Description" /></td>
		<td width="200">
		<s:fielderror fieldName="commDODBean.comm_desc" /> 
		<s:textfield name="commDODBean.comm_desc" size="15" maxlength="250"/>
		</td>
	</tr>
	</table>
	
	<table width="100%">
		<tr>
			<td align="right">
 				<g:MultiEntryButton task="okClickForCommDOD" 
	 								buttonId="portOperation.application.cargoChargeAssesment.commDOD.ok" 
	 								buttonLabel="OK" 
	 								gridID="COMMODITY_DOD_GRID"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Commodity Details:"
			fieldNames="record_number,hs_comm_desc,comm_desc"
			columnNames="Record Number,HS Commodity,Commodity Description"
			columnLengths="30,30,30"
			hyperLinkdField="record_number" 
			primaryKeys="reqcoc_comm_no,reqcoc_cargo_number,reqcoc_document_number,reqcoc_amendment_number"
			actionName="CargoChargeAssesmentDODAction.action" 
			task="onGridClickCommodityDOD" 
			tableHeightInPx="190"
			gridID="COMMODITY_DOD_GRID"
			
			deleteLinkAccessID="portOperation.application.cargoChargeAssesment.commDOD.grid.delete"
			deleteLink="CargoChargeAssesmentDODAction.action"
			deleteLinkTask="onGridDeleteCommodityDOD"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			
	</div>
	<!-- DOD 2 ends -->
	
	</div></div>
	<table width=100% >
	   	<tr align="right">
			<td align=right>
				<g:SubmitButton buttonId="portOperation.application.cargoChargeAssesment.DOD.done" 
								buttonLabel="Done"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
  <table width="100%">
		<tr>
		<td align="right">	          
			<g:QuickLink text="Back to Cargo Charge Assesment Show Page" 
			linkAccessId="portOperation.application.cargoChargeAssesment.show"
			task="show" />	          
		</td>
		</tr>
	</table>
 </s:form>
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
<script>
statusSubmit();
	function statusSubmit(){
		
		var sta = document.forms[0].elements['bean.statusDraftSubmit'].value;
		
		if(sta == 'S'){
			document.forms[0].elements['contDODBean.record_number'].readOnly = true;
			document.forms[0].elements['contDODBean.record_number'].className = 'readOnlyTextBox';
			
			//var elem = document.getElementById("igmDt");
			//elem.style.display = "block";
			
			document.forms[0].elements['contDODBean.container_number'].readOnly = true;
			document.forms[0].elements['contDODBean.container_number'].className = 'readOnlyTextBox';
			
			document.forms[0].elements['contDODBean.container_status'].readOnly = true;
			document.forms[0].elements['contDODBean.container_status'].className = 'readOnlyTextBox';
			
			document.forms[0].elements['commDODBean.record_number'].readOnly = true;
			document.forms[0].elements['commDODBean.record_number'].className = 'readOnlyTextBox';
			
			document.forms[0].elements['commDODBean.comm_code'].readOnly = true;
			document.forms[0].elements['commDODBean.comm_code'].className = 'readOnlyTextBox';
			
			document.forms[0].elements['commDODBean.comm_desc'].readOnly = true;
			document.forms[0].elements['commDODBean.comm_desc'].className = 'readOnlyTextBox';
			
			var elem = document.getElementById("b_lookUp_CommodityCode");
			elem.style.display = "none";
			}
		else{
			document.forms[0].elements['contDODBean.record_number'].readOnly = false;
			document.forms[0].elements['contDODBean.record_number'].className = '';
			
			//var elem = document.getElementById("igmDt");
			//elem.style.display = "block";
			
			document.forms[0].elements['contDODBean.container_number'].readOnly = false;
			document.forms[0].elements['contDODBean.container_number'].className = '';
			
			document.forms[0].elements['contDODBean.container_status'].readOnly = false;
			document.forms[0].elements['contDODBean.container_status'].className = '';
			
			document.forms[0].elements['commDODBean.record_number'].readOnly = false;
			document.forms[0].elements['commDODBean.record_number'].className = '';
			
			document.forms[0].elements['commDODBean.comm_code'].readOnly = false;
			document.forms[0].elements['commDODBean.comm_code'].className = '';
			
			document.forms[0].elements['commDODBean.comm_desc'].readOnly = false;
			document.forms[0].elements['commDODBean.comm_desc'].className = '';
			
			var elem = document.getElementById("b_lookUp_CommodityCode");  //get the id from Page source.
			elem.style.display = "inline-block";
		}
		}
</script>

</html>