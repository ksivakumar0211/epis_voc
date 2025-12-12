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
	<s:form action="RentalAreaOccupancyAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />

		<s:hidden name="bean.rent_req_document_no" />		
		<s:hidden name="bean.rent_req_amend_no" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<s:hidden name="bean.caution_deposit_clbal" />
		<s:hidden name="bean.rent_basis" />
		<s:hidden name="bean.payment_mode" />		
		<s:hidden name="bean.dd_chq_csh_flag" />	
		<s:hidden name="bean.instrument_no" />		
		<s:hidden name="bean.instrument_date" />	
		<s:hidden name="bean.zone_id" />

	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber" >
		
		<!-- *** Allotment Order Generation Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2>
	
		<table>
		<!-- R1 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Application No" isRequired="true" /></td>
				<td width="230">
					<s:fielderror fieldName="bean.application_no" /> 
					<s:textfield name="bean.application_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width="190"><g:Fieldlabel text="Application Date" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.application_date_s" /> 
					<s:textfield name="bean.application_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />
					<input type=button class=calB id="appDt"
					onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')">					
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Rent Start Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_start_date_s" /> 
					<s:textfield name="bean.rent_start_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />
					<input type=button class=calB id="rentStartDt"
					onclick="g_Calendar.show(event,'bean.rent_start_date_s',true,'dd-mm-yyyy')">					
				</td>
				<td><g:Fieldlabel text="Rent End Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_end_date_s" /> 
					<s:textfield name="bean.rent_end_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />
					<input type=button class=calB id="rentEndDt"
					onclick="g_Calendar.show(event,'bean.rent_end_date_s',true,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- R2 End -->
			<!-- R3 Start -->
			<tr>
				<td width="190"><g:Fieldlabel text="No Of Days" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.no_of_periods" /> 
					<s:textfield name="bean.no_of_periods" size="10" maxlength="5" cssClass="rightToLeftReadOnlyTextBox" readonly="true"/> 
				</td>
				
				<td><g:Fieldlabel text="Party" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.party_code" /> 
					<s:textfield name="bean.agent_nm" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.party_code"/>					
					<%-- <g:Lookup 
							  lookupID="lookup_party_cd"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Party"
						      textFieldNames="bean.agent_nm,bean.party_code"
						      actionName="RentRequisitionAction.action" task="lookUpParty" 
							  lookupTitle="Party Code"
						      height="250"
						      width="300"
					/> --%>
				</td>				
			</tr>
			<!-- R3 End -->	
			<!-- R4 Start -->
			<tr>
				<td><g:Fieldlabel text="Location" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.location_code" /> 
					<s:textfield name="bean.location_name" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.location_code"/>					
					<%-- <g:Lookup 
							  lookupID="lookup_location_code"
					          fieldNames="location_name,location_cd"
							  columnNames="Location"
						      textFieldNames="bean.location_name,bean.location_code"
						      actionName="RentRequisitionAction.action" task="lookUpLocMaster" 
							  lookupTitle="Location"
						      height="250"
						      width="300"
					/> --%>
				</td>
				
				<td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cargo_code" /> 
					<s:textfield name="bean.cargo_cd_desc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.cargo_code"/>					
					<%-- <g:Lookup 
							  lookupID="lookup_cargo_cd"
					          fieldNames="cargo_cd_desc,cargo_cd"
							  columnNames="Cargo"
						      textFieldNames="bean.cargo_cd_desc,bean.cargo_code"
						      actionName="RentRequisitionAction.action" task="lookUpCargo" 
							  lookupTitle="Cargo"
						      height="250"
						      width="300"
					/> --%>
				</td>						
			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
			<tr>
				<td><g:Fieldlabel text="Area" isRequired="true"/></td>
				<td>	
					<s:fielderror fieldName="bean.quantity" /> 			
					<s:textfield name="bean.quantity" size="20" maxlength="15" cssClass="rightToLeftReadOnlyTextBox" readonly="true" /> 
				</td>
				
				<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.uom" /> 
					<s:textfield name="bean.uom_desc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.uom"/>					
					<%-- <g:Lookup 
							  lookupID="lookup_uom"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="bean.uom_desc,bean.uom"
						      actionName="RentRequisitionAction.action" task="lookUpUom" 
							  lookupTitle="UOM"
						      height="250"
						      width="300"
					/> --%>
				</td>			
			</tr>
			<!-- R5 End -->
			<!-- R6 Start -->
			<tr>	
				<td><g:Fieldlabel text="Package Type" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.package_type_code" /> 
					<s:textfield name="bean.package_type_desc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.package_type_code"/>					
					<%-- <g:Lookup 
							  lookupID="lookup_pack_type"
					          fieldNames="package_type_desc,package_type_code"
							  columnNames="Package Type"
						      textFieldNames="bean.package_type_desc,bean.package_type_code"
						      actionName="RentRequisitionAction.action" task="lookUpPackType" 
							  lookupTitle="PackType"
						      height="250"
						      width="300"
					/> --%>
				</td>
				
				<td><g:Fieldlabel text="VCN" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vessel_name" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.vcn"/>
				<%-- <g:Lookup 
							  lookupID="lookup_vcn"
					          fieldNames="vessel_name,vcn"
							  columnNames="Vessel Name"
						      textFieldNames="bean.vessel_name,bean.vcn"
						      actionName="RentRequisitionAction.action" task="lookUpVcn" 
							  lookupTitle="VCN"
						      height="250"
						      width="300"
					/> --%>
				</td>								
			</tr>
			<!-- R6 End -->
			<!-- R7 Start -->
			<tr>
				<td><g:Fieldlabel text="Dangerous Category Type" isRequired="true" /></td>
				<td>
			    	<s:select name="bean.dangerous_category_type" id="dCatg" label="Dangerous Category" 
			    	list="dangerousCategoryTypeDesc" listKey="key" listValue="value" headerKey="N"/>
			    </td>	
			    
				<td><g:Fieldlabel text="Fresh Allotment" isRequired="false" /></td>
				<td>
			    	<s:select name="bean.fresh_allotment" id="fAllot" label="Fresh Allotment" 
			    	list="freshAllotmentDesc" listKey="key" listValue="value" headerKey="Y"/>
			   </td>
			</tr>
			<!-- R7 End -->
			<!-- R8 Start -->
			<tr>
				<td><g:Fieldlabel text="Previous Allotment Number" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.previous_allotment_number" size="20" maxlength="10" cssClass="rightToLeftReadOnlyTextBox" readonly="true" />
				</td>
				<td width="100"><g:Fieldlabel text="Allotment Order No" isRequired="false" /></td>
				<td>
				<s:fielderror fieldName="bean.allotment_order_no" />
				<s:textfield name="bean.allotment_order_no" size="30" id="alotNo" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
				
				</td>	
				<%--<td><g:Fieldlabel text="Status" isRequired="true" /></td>
				<td>
					<s:select name="bean.status_flag" label="Status" list="statusFlagDesc" listKey="key" listValue="value" headerKey="S" onchange="statusChange()"/>
				</td>--%>		
			</tr>
			<!-- R8 End -->			
			<!-- R9 Start -->		
			<tr>										
				<%-- <td><g:Fieldlabel text="Route To" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.routed_to" /> 
					<s:textfield name="bean.user_name" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.routed_to"/>					
					<g:Lookup 
							  lookupID="lookup_route"
					          fieldNames="user_name,user_id"
							  columnNames="User Name,Route"
						      textFieldNames="bean.user_name,bean.routed_to"
						      actionName="RentRequisitionApprovalAction.action" task="lookUpRoute" 
							  lookupTitle="Route To"
						      height="250"
						      width="300"
					/>
				</td> --%>
				<%-- <td><g:Fieldlabel text="Rejection Reason" isRequired="false" /></td>
					<td width="150">
					<s:fielderror fieldName="bean.rejection_reason" labelposition="left" requiredposition="right" />
					<s:textarea name="bean.rejection_reason" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											  id="rejectReason" /> 
				</td>		 --%>
			</tr>
			<!-- R9 Start End -->	
			<!-- R10 Start -->
			<tr>
		  		<td><g:Fieldlabel text="Allotment Order Date" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.allotment_order_date_s" />
				<s:textfield name="bean.allotment_order_date_s"	 id="alotDt"
							 readonly="true"  cssClass="readOnlyTextBox" />					 
				<input type=button class=calB id="allotOrdDt"
				onclick="g_Calendar.show(event,'bean.allotment_order_date_s',false,'dd-mm-yyyy')">
				</td>
			</tr>	
			<!-- R10 End -->
			<!-- R11 Start -->
			<tr>
				<td><g:Fieldlabel text="Caution Deposit Opening Balance" /></td>
				<td>
				<s:fielderror fieldName="bean.caution_deposit_opbal" />
				<s:textfield name="bean.caution_deposit_opbal" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
				</td>
				
				<!-- below field has been committed on 24.01.2013 by Prosenjit, as instructed by Subhabrata da. -->
				<%-- <td><g:Fieldlabel text="Caution&nbsp;Deposit&nbsp;Balance" /></td>
				<td>
				<s:fielderror fieldName="bean.caution_deposit_clbal" />
				<s:textfield name="bean.caution_deposit_clbal" size="15" maxlength="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
				</td> --%>
			</tr>
		</table>	
	</div>
	<!-- *** Allotment Order Generation Header Tab Ends Here *** -->
	
	
	<!-- *** Allotment Order Generation Detail Tab Starts Here *** -->
	<div class="tabbertab" style="height:300px;overflow: auto;" >
	<H2>Rental Area Occupancy</H2>
	<s:hidden name="detailBean.rent_req_document_no" />		
	<s:hidden name="detailBean.rent_req_amend_no" />
	<s:hidden name="detailBean.allot_order_dtl_no" />
	
	<table>
		<!-- R1 Start -->
		<tr>
		<td width="130"><g:Fieldlabel text="Position Id" isRequired="true" /></td>					
		<td width="250">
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
		
			<td width="130"><g:Fieldlabel text="Total Area" isRequired="true" /></td>
			<td width="230">
				<s:fielderror fieldName="detailBean.total_area" />
				<s:textfield name="detailBean.total_area" size="30" maxlength="20" readonly="false" id="totArea"  cssClass="rightToLeft"/>
			</td>
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		<tr>
		 <td><g:Fieldlabel text="UOM" isRequired="true" /></td>					
		 <td>
			<s:fielderror fieldName="detailBean.uom" /> 
			<s:textfield name="detailBean.uom_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.uom"/>					
			<g:Lookup 
						lookupID="lookup_uom_dtl"
					    fieldNames="uom_desc,uom_cd"
						columnNames="UOM Desc,UOM ID"
						textFieldNames="detailBean.uom_desc,detailBean.uom"
						actionName="AllotmentOrderGenerationAction.action" task="lookUpUomDetail" 
						lookupTitle="UOM"
						height="250"
						width="300"
					/>
		 </td>
		 </tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="Start Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.start_date_s" />
				<s:textfield name="detailBean.start_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'detailBean.start_date_s',false,'dd-mm-yyyy')">
			</td>
		
			<td><g:Fieldlabel text="End Date" isRequired="true" /></td>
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
				<g:MultiEntryButton task="onOkClickForAllotmentOrderGenerationOnEditPage" buttonId="portOperation.transaction.rentalAreaOccupancy.detail.tab1.ok" buttonLabel="OK" gridID="allotmentOrderGeneration_grid_id"/>
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Rental Area Occupancy Detail List :"
		    fieldNames="warehouse_desc,position_id,total_area,uom,start_date_s,end_date_s"
			columnNames="Allotment Order Detail,Position ID,Total Area,UOM,Start Date,End Date"
			columnLengths="10,10,10,10,10,10"
			hyperLinkdField="warehouse_desc" primaryKeys="rent_req_document_no,rent_req_amend_no,allot_order_dtl_no"
			actionName="RentalAreaOccupancyAction.action" task="onGridClickForAllotmentOrderGenerationOnEditPage" 
			gridID="allotmentOrderGeneration_grid_id"
	        tableHeightInPx="160"        
	        
			deleteLink="RentalAreaOccupancyAction.action"
			deleteLinkTask="onGridDeleteClickForAllotmentOrderGeneration"
			deleteLinkToolTip="Click to Delete this Rental Area Occupancy"
			deleteLinkConfirmationMsg="Sure To Delete this Rental Area Occupancy Parmanently ?"
			/>	
	
		</div>
		<!-- *** Allotment Order Generation Detail Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.rentalAreaOccupancy.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Rental Area Occupancy show" task="show" />	          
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
			statusView();
		    function statusView() {
		    	
		       	var elem1 = document.getElementById("appDt");
		    	var elem2 = document.getElementById("rentStartDt");
		    	var elem3 = document.getElementById("rentEndDt");
		    	var elem4 = document.getElementById("dCatg");
		    	var elem5 = document.getElementById("fAllot");
		    	var elem6 = document.getElementById("allotOrdDt");
		    	
		    	//var selStatus = document.forms[0].elements['bean.status_flag'].value;
		    	//alert(document.forms[0].elements['bean.status_flag'].value);
		    	
		    	elem1.disabled = true;
		    	elem2.disabled = true;
		    	elem3.disabled = true;
		    	elem4.disabled = true;
		    	elem5.disabled = true;
		    	elem6.disabled = true;
		    	
				//document.forms[0].elements['save'].disabled = false;
		    }
load();
function load(){
	var cautionOpBal = document.forms[0].elements['bean.caution_deposit_opbal'].value;
	
	if(cautionOpBal != '')
		{
		document.forms[0].elements['bean.caution_deposit_opbal'].readOnly=true;
		document.forms[0].elements['bean.caution_deposit_opbal'].className ='readOnlyTextBox';
		}
	}

</script>
	
</html>