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
	
<!-- // Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//	 -->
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
<!-- // Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//	 -->	

	<s:form action="RentRequisitionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->

		<table>			
			<!-- R1 Start -->
			<tr>	
<%-- 				<td width="190"><g:Fieldlabel text="Application No" isRequired="true" /></td> --%>
<!-- 				<td width="230"> -->
<%-- 					<s:fielderror fieldName="bean.application_no" />  --%>
<%-- 					<s:textfield name="bean.application_no" size="20" maxlength="10"/>  --%>
<!-- 				</td> -->
				
				<td width="140"><g:Fieldlabel text="Request Date" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.application_date_s" /> 
					<s:textfield name="bean.application_date_s" size="12" onblur='check_date(this,10)' tabindex="1"/>
<%-- 					onblur='check_date(this,10)' /> --%>
<%-- 					<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT> --%>
<!-- 					<input type=button class=calB  -->
<!-- 					onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')">					 -->
				</td>
<!-- 			</tr> -->
			<!-- R1 End -->
			<!-- R2 Start -->
<!-- 			<tr> -->
				</tr>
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
<%-- 				<td width="190"><g:Fieldlabel text="No Of Days" isRequired="true" /></td> --%>
<!-- 				<td width="190"> -->
<%-- 					<s:fielderror fieldName="bean.no_of_periods" />  --%>
<%-- 					<s:textfield name="bean.no_of_periods" size="10" maxlength="5"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>  --%>
<!-- 				</td> -->
				<tr>
				<td><g:Fieldlabel text="Agents" isRequired="true" /></td>
				<td width="400">
					<s:fielderror fieldName="bean.party_code" /> 
					<s:textfield name="bean.agent_nm" size="24" tabindex="2"
						onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" />
			         <s:textfield name="bean.party_code" size="10" readonly="true"  cssClass="readOnlyTextBox"/>
			         <s:textfield name="bean.agent_category" size="8" readonly="true" cssClass="readOnlyTextBox"/>
			       <!--    <s:hidden name="bean.message"/>
			         <s:hidden name="bean.activity_flag"/>-->
<%-- 					<s:hidden name="bean.party_code"/>					 --%>
					<g:Lookup 
							  lookupID="lookup_party_cd"
					          fieldNames="agent_nm,party_cd,agent_category,message_field"
							  columnNames="Agent,Agent Code,Agent Category"
						      textFieldNames="bean.agent_nm,bean.party_code,bean.agent_category"
						      actionName="RentRequisitionAction.action" 
						      task="lookUpParty" 
							  lookupTitle="Party Code"
						      height="275"
						      width="575"
					/>
				</td>
				<td width="140"><g:Fieldlabel text="Vessel No" isRequired="false"/></td>
				<td width="375">
					<s:hidden name="bean.vcn"/>
					<s:fielderror fieldName="bean.vessel_no" /> 
					<s:textfield name="bean.vessel_no" size="18" tabindex="3"/>
					<s:textfield name="bean.vessel_name" size="25" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" />
					<g:Lookup 
								  lookupID="lookupVesselNo"
						          fieldNames="vessel_no,vessel_name,vcn"
								  columnNames="Vessel No,Vessel Name"
							      textFieldNames="bean.vessel_no,bean.vessel_name,bean.vcn"
							      actionName="RentRequisitionAction.action" 
							      task="lookupVesselNo" 
								  lookupTitle="Vessel No"
							      height="275"
							      width="525"
						/>
					
				</td>	
				</tr>
				<tr>
				<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.cargo_code" /> 
					<s:textfield name="bean.cargo_cd_desc" size="30" tabindex="4"
									onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
					<s:hidden name="bean.cargo_code"/>					
					<g:Lookup 
							  lookupID="lookup_cargo_cd"
					          fieldNames="cargo_cd_desc,cargo_cd"
							  columnNames="Cargo"
						      textFieldNames="bean.cargo_cd_desc,bean.cargo_code"
						      actionName="RentRequisitionAction.action" 
						      task="lookUpCargo" 
							  lookupTitle="Cargo"
						      height="275"
						      width="525"
					/>
				</td>							
				<td><g:Fieldlabel text="Land Type" isRequired="false" /></td>
				<td>
			    	<s:select name="bean.OpenClosedFlag" label="Open/Covered" 
			    	list="OpenClosedFlagDesc" listKey="key" listValue="value" headerKey="OPEN" onchange="blankLOV()" tabindex="5"/>
			    </td>
			    </tr>
			    <tr>	
				<td><g:Fieldlabel text="Location" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.location_code" /> 
					<s:textfield name="bean.location_name" size="30" tabindex="6"
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
					<s:hidden name="bean.location_code"/>	
					<s:hidden name="bean.rent_basis"/>
					<s:hidden name="bean.base_rate"/>						
					<%-- <g:Lookup 
							  lookupID="lookupLandType"
					          fieldNames="location_name,location_cd"
							  columnNames="Location"
						      textFieldNames="bean.location_name,bean.location_code"
						      actionName="RentRequisitionAction.action" 
						      task="lookupLandType" 
							  lookupTitle="Land Type"
						      height="250"
						      width="300"
						      paramFieldNames="Open/Covered"
						      paramLists="bean.OpenClosedFlag"
					/> --%>
					
					<g:Lookup 
							  lookupID="lookupLandType"
					          fieldNames="location_name,rent_basis,base_rate,rent_basis_cd,location_cd"
							  columnNames="Location,Rent Basis,Base Rate"
						      textFieldNames="bean.location_name,bean.rentBasisDesc,bean.base_rate,bean.rent_basis,bean.location_code"
						      actionName="RentRequisitionAction.action" 
						      task="lookupLandType" 
							  lookupTitle="Location"
						      height="350"
						      width="500"
						      paramFieldNames="Open/Covered"
						      paramLists="bean.OpenClosedFlag"
					/>
					
				</td>
				<td><g:Fieldlabel text="Rent Basis" isRequired="false" /></td>
				<td>
					<%-- <s:select name="bean.rent_basis" label="RentReq" 
					list="rentBasisDesc" listKey="key" listValue="value" headerKey="W"/> --%>
					<s:fielderror fieldName="bean.rent_basis" /> 
					<s:textfield name="bean.rentBasisDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>		
				</tr>
				<tr>
				<td><g:Fieldlabel text="Area" isRequired="true"/></td>
				<td>	
					<s:fielderror fieldName="bean.requested_area" /> 			
					<s:textfield name="bean.requested_area" size="20" maxlength="15" cssClass="rightToLeft" tabindex="7"/> 
				</td>
				<td width="140"><g:Fieldlabel text="Required For" isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.rent_start_date" /> 
					<s:textfield name="bean.rent_start_date" size="12" tabindex="8"/>
					<g:Fieldlabel text="(in days)"  />
<%-- 					onblur='check_date(this,10)' /> --%>
<!--  					<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT> -->
<!-- 					<input type=button class=calB  -->
<!-- 					onclick="g_Calendar.show(event,'bean.rent_start_date_s',true,'dd-mm-yyyy')">					 -->
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Remarks" /></td>
				<td>	
					<s:fielderror fieldName="bean.remarks" /> 			
					<s:textfield name="bean.remarks" size="20" tabindex="9"/> 
				</td>
				</tr>
<%-- 				<td><g:Fieldlabel text="UOM" isRequired="true" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.uom" />  --%>
<%-- 					<s:textfield name="bean.uom_desc" size="20" readonly="true" --%>
<!-- 						         cssClass="readOnlyTextBox"/> -->
<%-- 					<s:hidden name="bean.uom"/>					 --%>
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookup_uom" -->
<!-- 					          fieldNames="uom_desc,uom_cd" -->
<!-- 							  columnNames="UOM" -->
<!-- 						      textFieldNames="bean.uom_desc,bean.uom" -->
<!-- 						      actionName="RentRequisitionAction.action" task="lookUpUom"  -->
<!-- 							  lookupTitle="UOM" -->
<!-- 						      height="250" -->
<!-- 						      width="300" -->
<!-- 					/> -->
<!-- 				</td>			 -->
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
<%-- 				<td><g:Fieldlabel text="VCN" isRequired="true"/></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.vcn" />  --%>
<%-- 					<s:textfield name="bean.vessel_name" size="20" readonly="true" --%>
<!-- 						         cssClass="readOnlyTextBox"/> -->
<%-- 					<s:hidden name="bean.vessel_no"/> --%>
<%-- 					<s:hidden name="bean.vcn"/> --%>
<%-- 					<g:Lookup  --%>
<!-- 								  lookupID="lookup_vcn" -->
<!-- 						          fieldNames="vessel_name,vessel_no,vcn" -->
<!-- 								  columnNames="Vessel Name,Vessel No.,VCN" -->
<!-- 							      textFieldNames="bean.vessel_name,bean.vessel_no,bean.vcn" -->
<!-- 							      actionName="RentRequisitionAction.action" task="lookUpVcn"  -->
<!-- 								  lookupTitle="VCN" -->
<!-- 							      height="350" -->
<!-- 							      width="400" -->
<!-- 						/> -->
<!-- 				</td>								 -->
<!-- 			</tr> -->
			<!-- R6 End -->
			<!-- R7 Start -->
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="Dangerous Category Type" isRequired="true" /></td> --%>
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
<!-- 			<tr> -->
<%-- 			<td><g:Fieldlabel text="Status" isRequired="true" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:select name="bean.status_flag" label="Status"  --%>
<!-- 					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"/> -->
<!-- 				</td>			 -->
<!-- 			</tr> -->
			<!-- R9 End -->
			<%-- <tr>										
				<td><g:Fieldlabel text="Route" isRequired="true" /></td>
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
						      actionName="RentRequisitionAction.action" task="lookUpRoute" 
							  lookupTitle="Route To"
						      height="250"
						      width="300"
					/>
				</td>		
			</tr> --%>
		</table>
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.rentRequisition.add.save" buttonLabel="Save" tabindex="10"/>
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to Rent Requisition Show page" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
 <script>
 
 function blankLOV()
	{
		document.forms[0].elements['bean.location_name'].value="";
		document.forms[0].elements['bean.location_code'].value="";
	}
 
// function afterDateTimePicker(s)
// {
	
// 	if(s=='bean.rent_end_date_s')
// 	{
// 		var startTime=document.getElementsByName('bean.rent_start_date_s')[0].value;
// 		var endTime=document.getElementsByName('bean.rent_end_date_s')[0].value;
// 		var chk=getDateTimeDiff(startTime,endTime);
// 		var a=parseFloat(chk)/(3600*1000);
		
// 		document.getElementsByName('bean.no_of_periods')[0].value=a/24;//Divided By 24 Hrs To Get The Number Of Days
		
		
// 	}
// }

// function getDateTimeDiff(d1,d2)
// {
//   var da1 = d1.split("-");
//   var db1 = da1[2].split(" ");
//   var dc1 = db1[1].split(":");
//   var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

//   var da2 = d2.split("-");
//   var db2 = da2[2].split(" ");
//   var dc2 = db2[1].split(":");
//   var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);

//   return dt2-dt1;
// }

function afterLookup(lookupID)
	{    
//	alert(1);
// 		if(lookupID=="lookupLandType")
// 		{
// 		var rentBasis = document.forms[0].elements['bean.rent_basis'].value;
		
// 		if(rentBasis=='W')
// 			{
// 				document.forms[0].elements['bean.rentBasisDesc'].value="Weekly";
// 			}
// 		else
// 			{
// 				document.forms[0].elements['bean.rentBasisDesc'].value="Monthly";
// 			}
// 		}
	}
	
//Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
$(document).ready(function(){

	setAutoComplete('RentRequisitionAction.action','lookUpAutoVesselNo','bean.vessel_no,bean.vessel_name,bean.vcn',1, 'Vessel No,125,Vessel Name,200', null);
	setAutoComplete('RentRequisitionAction.action','lookUpAutoAgent','bean.agent_nm,bean.party_code,bean.agent_category',1, 'Agent,300,Agent Code,100,Agent Category,175', null,"3###Bank A/C not Found");
	setAutoComplete('RentRequisitionAction.action','lookUpAutoLandType','bean.location_name,bean.rentBasisDesc,bean.base_rate,bean.rent_basis,bean.location_code',1, 'Location,150,Rent Basis,125,Base Rate,125', 'bean.OpenClosedFlag');
	setAutoComplete('RentRequisitionAction.action','lookUpAutoCargo','bean.cargo_cd_desc,bean.cargo_code',1, 'Cargo,350', null);
	
	document.forms[0].elements['bean.application_date_s'].focus();
	
});
// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
</script> 
</html>