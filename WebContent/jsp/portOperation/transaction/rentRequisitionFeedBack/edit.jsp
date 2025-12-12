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
	<s:form action="RentRequisitionFeedBackAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->

		<s:hidden name="bean.rent_req_document_no" />		
		<s:hidden name="bean.rent_req_amend_no" />	

		<table>			
			<!-- R1 Start -->
			<tr>	
				<td><g:Fieldlabel text="Application No" isRequired="true" /></td>
				<td>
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
				<td width="190"><g:Fieldlabel text="Rent Start Date" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.rent_start_date_s" /> 
					<s:textfield name="bean.rent_start_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />
					<input type=button class=calB id="rentStartDt"
					onclick="g_Calendar.show(event,'bean.rent_start_date_s',true,'dd-mm-yyyy')">					
				</td>
				<td width="190"><g:Fieldlabel text="Rent End Date" isRequired="false" /></td>
				<td width = "190">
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
					<s:textfield name="bean.no_of_periods" size="10" maxlength="5" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Party" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.party_code" /> 
					<s:textfield name="bean.agent_nm" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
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
				<td><g:Fieldlabel text="Quantity" isRequired="true"/></td>
				<td>	
					<s:fielderror fieldName="bean.quantity" /> 			
					<s:textfield name="bean.quantity" size="20" maxlength="15" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" /> 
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
			    	<s:select name="bean.dangerous_category_type" id="dCatg" label="Dangerous Category" list="dangerousCategoryTypeDesc" listKey="key" listValue="value" headerKey="N"/>
			    </td>	
				<td><g:Fieldlabel text="Fresh Allotment" isRequired="false" /></td>
				<td>
			    	<s:select name="bean.fresh_allotment" id="fAllot" label="Fresh Allotment" list="freshAllotmentDesc" listKey="key" listValue="value" headerKey="Y"/>
			   </td>
			</tr>
			<!-- R7 End -->
			<!-- R8 Start -->
			<tr>
				<td><g:Fieldlabel text="Previous Allotment Number" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.previous_allotment_number" size="20" maxlength="10" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Feed Back" isRequired="true" /></td>
					<td width="150">
					<s:fielderror fieldName="bean.feedback" labelposition="left" requiredposition="right" />
					<s:textarea name="bean.feedback" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											  id="rejectReason" /> 
				</td>			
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
				</td>--%>
				<%-- <td><g:Fieldlabel text="Status" isRequired="true" /></td>
				<td>
					<s:select name="bean.status_flag" label="Status" list="statusFlagDesc" listKey="key" listValue="value" headerKey="S" onchange="statusChange()"/>
				</td> --%>	
			</tr>
			<!-- R9 Start End -->	
		</table>
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.rentRequisitionFeedBack.edit.save" buttonLabel="Save" />
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to Rent Requisition FeedBack Show page" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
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
		    	
		    	
		    	//var selStatus = document.forms[0].elements['bean.status_flag'].value;
		    	//alert(document.forms[0].elements['bean.status_flag'].value);
		    	
		    	elem1.disabled = true;
		    	elem2.disabled = true;
		    	elem3.disabled = true;
		    	elem4.disabled = true;
		    	elem5.disabled = true;
		    	
		    	/* if(selStatus == 'N'){
		    		
		    		document.forms[0].elements['bean.rejection_reason'].readOnly = false;
					document.forms[0].elements['bean.rejection_reason'].className = '';	
					document.forms[0].elements['bean.status_flag'].readOnly = false;
					document.forms[0].elements['bean.status_flag'].disabled = false;
		    	}
		    	else if( selStatus== 'S' || selStatus== 'T'){
		    		
		    		document.forms[0].elements['bean.feedback'].readOnly = true;
					document.forms[0].elements['bean.feedback'].className = 'readOnlyTextBox';	
		    		document.forms[0].elements['bean.status_flag'].readOnly = false;
					document.forms[0].elements['bean.status_flag'].disabled = false;
		    	}
		    	else{
		    		
		    		document.forms[0].elements['bean.feedback'].readOnly = true;
					document.forms[0].elements['bean.feedback'].className = 'readOnlyTextBox';	
		    		document.forms[0].elements['bean.status_flag'].readOnly = true;
					document.forms[0].elements['bean.status_flag'].disabled = true;
		    	}
		    	
				//document.forms[0].elements['save'].disabled = false;
				*/	   
		    }
	 			
</script>
	
</html>