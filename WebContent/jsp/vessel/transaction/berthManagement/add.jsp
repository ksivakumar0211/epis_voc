<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="VesselBerthManagementAction" method="POST">
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="bean.calinv_vcn" />
	
		<table>
		
<%-- 		<g:Lookup 
							lookupID="lookup_vessel_no"
							fieldNames="vessel_no,calinv_vcn,loa_meter,expected_arrival_date_s,expected_departure_date_s,draft_fwd_meter,vessel_type,location_cd,vsl_type_name,location_name"
							columnNames="Vessel No,CalInv VCN,Length,Expected Arrival Date,Expected Departure Date,Draft,Vessel Type,Location Cd ,Vessel Type Name,Location Name "
							textFieldNames="bean.vessel_no1,bean.calinv_vcn1,bean.loa_meter1,bean.expected_arrival_date_s,bean.expected_departure_date_s,bean.draft_fwd_meter1,bean.vessel_type,bean.location_cd,bean.vsl_type_name,bean.location_name"
							actionName="VesselBerthManagementAction.action" 
							task="lookUpVesselNo" 
							lookupTitle="Vessel No"
							height="200"
							width="750"							     
						/>		 --%>	
		
		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no1" size="20" cssClass="readOnlyTextBox" maxlength="6"/> 
				<s:hidden name="bean.vessel_no" />
				<s:hidden name="bean.vessel_type" /> 
				<s:hidden name="bean.location_cd" />
				<s:hidden name="bean.draft_aft_meter1" />
				<s:hidden name="bean.air_draft1" />
				<s:hidden name="bean.party_cd1" />
			
				<g:Lookup 
							lookupID="lookup_vessel_no"
							fieldNames="vessel_no,calinv_vcn,vessel_name,loa_meter,expected_arrival_date_s,expected_departure_date_s,draft_fwd_meter,vsl_type_name,location_name,draft_aft_meter,air_draft,party_cd,vessel_type,location_cd"
							columnNames="Vessel No,CalInv VCN,Vessel Name,Length,Expected Arrival Date,Expected Departure Date,Draft,Vessel Type Name,Berth Name"
							textFieldNames="bean.vessel_no1,bean.calinv_vcn1,bean.vessel_name1,bean.loa_meter1,bean.expected_arrival_date_s,bean.expected_departure_date_s,bean.draft_fwd_meter1,bean.vsl_type_name,bean.location_name,bean.draft_aft_meter1,bean.air_draft1,bean.party_cd1,bean.vessel_type,bean.location_cd"
							actionName="VesselBerthManagementAction.action" 
							task="lookUpVesselNo" 
							lookupTitle="Vessel No"
							height="200"
							width="900"							     
						/>	
						
						<%-- 						     
						<g:Lookup 
							lookupID="lookup_vessel_no"
							fieldNames="vessel_no,calinv_vcn,vessel_name,loa_meter,expected_arrival_date_s,expected_departure_date_s,draft_fwd_meter,vsl_type_name,location_name,draft_aft_meter,air_draft,party_cd,vessel_type,location_cd"
							columnNames="Vessel No,CalInv VCN,vessel name,Length,Expected Arrival Date,Expected Departure Date,Draft,Vessel Type Name,Location Name"
							textFieldNames="bean.vessel_no1,bean.calinv_vcn1,bean.vessel_name1,bean.loa_meter1,bean.expected_arrival_date_s,bean.expected_departure_date_s,bean.draft_fwd_meter1,bean.vsl_type_name,bean.location_name,bean.draft_aft_meter1,bean.air_draft1,bean.party_cd1,bean.vessel_type,bean.location_cd"
							actionName="VesselBerthManagementAction.action" 
							task="lookUpVesselNo" 
							lookupTitle="Vessel No"
							height="200"
							width="650"							     
						/>	
						 --%>
							
			</td>
			<td><g:Fieldlabel text="VCN" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.calinv_vcn" />
				<s:textfield name="bean.calinv_vcn1" readonly="true" cssClass="readOnlyTextBox" maxlength="7" /> 
			</td>
		</tr>
		<!-- R1 Ends -->
		
		<!-- R11 Starts -->
		<tr>
		<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
		    <td>
			    <s:fielderror fieldName="bean.vessel_name1" />
				<s:textfield name="bean.vessel_name1" readonly="true" cssClass="readOnlyTextBox" maxlength="10" />
			</td>
		</tr>
		<!-- R11 Ends -->
		
		
		<!-- R2 Starts -->
		<tr>
		<td><g:Fieldlabel text="Expected Arrival Date" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.expected_arrival_date_s" />
				<s:textfield name="bean.expected_arrival_date_s" readonly="true"
					         cssClass="readOnlyTextBox" maxlength="10" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.expected_arrival_date_s',true,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Expected Departure Date" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.expected_departure_date_s" />
				<s:textfield name="bean.expected_departure_date_s" readonly="false"
					         cssClass="readOnlyTextBox" readonly="true" maxlength="10" />
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.expected_departure_date_s',true,'dd-mm-yyyy')">	         					 
			</td>
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			<td><g:Fieldlabel text="Length" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.loa_meter" />
				<s:textfield name="bean.loa_meter1" readonly="true" cssClass="readOnlyTextBox" maxlength="10" />
			</td>
			<td><g:Fieldlabel text="Draft" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.draft_fwd_meter" />
				<s:textfield name="bean.draft_fwd_meter1" readonly="true" cssClass="readOnlyTextBox" maxlength="7"/> 
				
			</td>	
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<%-- <tr>
			<td><g:Fieldlabel text="Vessel Type" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.vessel_type" />
				<s:textfield name="bean.vessel_type" readonly="true" cssClass="readOnlyTextBox" maxlength="10" />
			</td>
			<td><g:Fieldlabel text="Location Cd"  isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.location_cd" />
				<s:textfield name="bean.location_cd" readonly="true" cssClass="readOnlyTextBox" maxlength="7"/> 
				
			</td>	
		</tr> --%>
		<!-- R4 Ends -->
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="Vessel Type" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.vsl_type_name" />
				<s:textfield name="bean.vsl_type_name" readonly="true" cssClass="readOnlyTextBox" maxlength="10" />
			</td>
			<td><g:Fieldlabel text="Berth"  isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.location_name" />
				<s:textfield name="bean.location_name" readonly="true" cssClass="readOnlyTextBox" maxlength="7"/> 
				
			</td>	
		</tr>
		<!-- R5 Ends -->
		</table>	
			
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:SubmitButton buttonId="vessel.transaction.berthManagement.add.save" buttonLabel="Show"/>
			</td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Possible Alocation" task="show" />	          
			</td>
		</tr>
		</table>
		
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
