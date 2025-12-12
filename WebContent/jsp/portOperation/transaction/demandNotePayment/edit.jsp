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
	<s:form action="DemandNotePaymentAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<s:hidden name="bean.demand_note_type" />		
		<s:hidden name="bean.party_code" />	
		<s:hidden name="bean.created_on" />		
		<s:hidden name="detailBean.schedule_id" />

	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber" >
		
		<!-- *** License Rent Demand Note Generation Header Tab Starts Here ***  -->
		<div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2>
		<table>
		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="Process ID" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.process_id" />
				<s:textfield name="bean.process_id" size="30" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="Assessment Date" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.assess_date" />
				<s:textfield name="bean.assess_date_s" size="15" maxlength="35" readonly="true" cssClass="readOnlyTextBox" />			 			
			</td>		 			
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Allotment Order No" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.allotment_order_no" />
				<s:textfield name="bean.allotment_order_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="Rent Amount" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.rent_amount" />
				<s:textfield name="bean.rent_amount" size="20" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/>			 			
			</td>		 			
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		 <tr>
		 	<td><g:Fieldlabel text="Demand Note Type" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.demand_note_type" /> 
					<s:select name="bean.demand_note_type" label="Active" list="demandNoteTypeDesc" listKey="key" listValue="value" headerKey="R"  id="dType" />
				</td>
				
				<td>
		  		<g:Fieldlabel text="GL Code" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.gl_code" /> 
					<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
				</td>
		 	
		 </tr>
		  <tr>
	  		<td><g:Fieldlabel text="Penalty Amount" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.penality_amt" /> 
				<s:textfield name="bean.penality_amt" size="14" maxlength="14" cssClass="rightToLeftReadOnlyTextBox"/>		
			</td>
			
			<td><g:Fieldlabel text="Status" isRequired="false" /></td>
			<td width="350">
			    <s:select name="bean.status_flag" label="Active"
				list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
		 </tr>
		<!-- R3 Ends -->
		</table>
		</div>
		<!-- *** License Rent Demand Note Generation Header Tab Ends Here *** -->
	
		<!-- *** License Rent Demand Note Generation Detail Tab Starts Here *** -->
		<div class="tabbertab" style="height: 360px; overflow: auto;">
		<H2>Demand Note Generation Detail</H2>				
		
		<g:Grid tableLabel="Demand Not Generation Detail List :"
	    	fieldNames="process_id,assess_date,allotment_order_no,partyDesc,schedule_id,interval_start_date,interval_end_date,rent_rate,rent_amount"
			columnNames="Process ID,Assessment Date,Allotment Order No,Party Name,Schedule ID,Interval Start Date,Interval End Date,Rent Rate,Rent Amount"
			columnLengths="10,10,10,15,5,10,10,10,10,10"
			hyperLinkdField="" 
			primaryKeys="process_id,party_code,schedule_id,allotment_order_no"
			actionName="DemandNotePaymentAction.action" 
			task="" 
			gridID="licenseDemandNoteGenDtl_grid_id"
        	tableHeightInPx="350"
        	
        	/>
        	
        	<!-- deleteLinkAccessID="portOperation.transaction.licenseRentDemandNoteGeneration.detail.delete"
			deleteLink="LicenseRentDemandNoteGenerationAction.action"
			deleteLinkTask="onGridDeleteLicenseRentDemandDtl"
			deleteLinkToolTip="Click to Delete this Demand Note Generation Detail"
			deleteLinkConfirmationMsg="Sure to delete Demand Note Generation Detail Parmanently ?"   -->	
		
		</div>
		<!-- *** Demand Note Generation Detail Tab Ends Here *** -->
		</div></div>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.licenseRentDemandNoteGeneration.edit.save" buttonLabel="Save" />
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to Demand Note Generation show" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript"  language="javascript">
			
		    /* function disableDate() */   	
		    	var elem1 = document.getElementById("dType");
		    	elem1.disabled = true;
		    	   
</script>	

</html>
