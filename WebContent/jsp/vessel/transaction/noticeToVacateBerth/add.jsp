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
		<s:form action="NoticeToVacateBerthAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>
				<!-- R1 Start -->
				<tr>				
					<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td width="350px">
					    <s:fielderror fieldName="bean.vessel_no" /> 
					    <s:textfield name="bean.vessel_no" size="15" readonly="true" cssClass="readOnlyTextBox" />
					    
					    <g:Lookup 
							lookupID="lookup_vesselInfo"
							fieldNames="vessel_no,vessel_name,calinv_vcn,agent,currentLocationName,party_cd,currentLocationCode"
							columnNames="Vessel No,Vessel Name,VCN,Agent Name"
							textFieldNames="bean.vessel_no,bean.vesselName,bean.calinv_vcn,bean.agentName,bean.currentLocation,bean.party_cd,bean.current_location_cd"
							actionName="NoticeToVacateBerthAction.action" task="lookupVesselInfo" 
							lookupTitle="VCN"
							height="500"
							width="850"	
							paginated="true"										     
						/>	
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" /></td>
					<td>
					    <s:fielderror fieldName="bean.vesselName" /> 
					    <s:textfield name="bean.vesselName" size="30" readonly="true" cssClass="readOnlyTextBox" />
					</td>		
					
					
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>				
					<td><g:Fieldlabel text="VCN" /></td>
					<td>
					    <s:fielderror fieldName="bean.calinv_vcn" /> 
					    <s:textfield name="bean.calinv_vcn" size="17" readonly="true" cssClass="readOnlyTextBox" />
					</td>	
					
					<td><g:Fieldlabel text="Agent" /></td>
					<td>
					    <s:fielderror fieldName="bean.party_cd" /> 
					    <s:hidden name="bean.party_cd" />
					    <s:textfield name="bean.agentName" size="30" readonly="true" cssClass="readOnlyTextBox" />
					</td>					
					
				</tr>
				<!-- R2 End -->

				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Current Berth" /></td>
					<td>
					    <s:fielderror fieldName="bean.current_location_cd" /> 
					    <s:hidden name="bean.current_location_cd" />
					    <s:textfield name="bean.currentLocation" size="30" readonly="true" cssClass="readOnlyTextBox" />
					</td>		
					
					<td><g:Fieldlabel text="Notice Issued Date" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.notice_issued_dt_s" /> 
					    <s:textfield name="bean.notice_issued_dt_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
					    <input type=button class=calB onclick="g_Calendar.show(event,'bean.notice_issued_dt_s',true,'dd-mm-yyyy')">
					</td>	
				</tr>			
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>				
					<td><g:Fieldlabel text="Additional Charges Starting Date" /></td>
					<td>
					    <s:fielderror fieldName="bean.add_charg_st_dt_s" /> 
					    <s:textfield name="bean.add_charg_st_dt_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
					    <!-- Achintya Start - 02-AUG-2012
					    	 The following Date Picker is blocked as advised by Suvasis Da
					    
					    <input type=button class=calB onclick="g_Calendar.show(event,'bean.add_charg_st_dt_s',true,'dd-mm-yyyy')">
					    
					    Achintya End - 02-AUG-2012 -->
					</td>
					<!-- Added by Subhajit Basak:Starts -->
					<td><g:Fieldlabel text="Remarks" /></td>
					<td>
					    <s:fielderror fieldName="bean.remarks" /> 
					    <s:textarea name="bean.remarks" cols="30" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" />
					</td>
					<!-- Added by Subhajit Basak:Ends -->
				</tr>
				<!-- R4 End -->
				
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="vessel.transaction.noticeToVacateBerth.add.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Notice To Vacate Berth Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Notice To Vacate Berth added by this user after his/her last login"
		    fieldNames="vessel_no,vesselName,calinv_vcn,agentName,currentLocation,notice_issued_dt_s,add_charg_st_dt_s"
			columnNames="Vessel No,Vessel Name,VCN,Agent,Current Berth,Notice Issued Date,Additional Charges Starting Date"
			columnLengths="10,10,10,10,10,10,10"
			hyperLinkdField="vessel_no" primaryKeys="notice_vb_id"
			actionName="NoticeToVacateBerthAction.action" task="edit" 
			
			tableHeightInPx="190"
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
	
	<script>
	
		populateAddlChrgStartingDt();
		
		/* This function populates Additional Charge Starting Date. */
		function populateAddlChrgStartingDt()
		{
			var selected_date = document.forms[0].elements['bean.notice_issued_dt_s'].value ;

			if(selected_date == '')
			{
				document.forms[0].elements['bean.add_charg_st_dt_s'].value = '';
				return;
			}
			
			var dateChar =  selected_date.substring(0,2);
			var monthChar =  selected_date.substring(3,5);
			var yearChar =  selected_date.substring(6,11);
			var timeChar =  selected_date.substring(11);
			var month_name = "";
			
			
			if(monthChar == '01'){
				month_name = 'Jan';
			}
			
			if(monthChar == '02'){
				month_name = 'Feb';
			}
			
			if(monthChar == '03'){
				month_name = 'Mar';
			}
			
			if(monthChar == '04'){
				month_name = 'Apr';
			}
			
			if(monthChar == '05'){
				month_name = 'May';
			}
			
			if(monthChar == '06'){
				month_name = 'Jun';
			}
			
			if(monthChar == '07'){
				month_name = 'Jul';
			}
			
			if(monthChar == '08'){
				month_name = 'Aug';
			}
			
			if(monthChar == '09'){
				month_name = 'Sep';
			}
			
			if(monthChar == '10'){
				month_name = 'Oct';
			}
			
			if(monthChar == '11'){
				month_name = 'Nov';
			}
			
			if(monthChar == '12'){
				month_name = 'Dec';
			}
			
			var concatDate = month_name + " "+dateChar+"," + " " + yearChar+ " " +timeChar;
			
			var dateString = concatDate;
			
			var noticeIssuedDt = new Date(dateString);
	
			
			var newDateObj = new Date(noticeIssuedDt.getTime() + 12*60*60*1000);			
		
			/* New Coded Added by Achintya - 31-07-2012
			 * Reason: Bug Fixing. */
			 
			var date_s = (newDateObj.getDate()).toString();
		    var month_s = (newDateObj.getMonth() + 1).toString(); //Months are zero based
		    var year_s = (newDateObj.getFullYear()).toString();
		    
		    var hour_s = (newDateObj.getHours()).toString();
		    var min_s = (newDateObj.getMinutes()).toString();
		    		    
		    if(date_s.length == 1)
		    {		    	
		    	date_s = "0" + date_s;
		    }
		    
		    if(month_s.length == 1)
		    {		    	
		    	month_s = "0" + month_s;
		    }
		    if(year_s.length == 1)
		    {		    	
		    	year_s = "0" + year_s;
		    }
		    if(hour_s.length == 1)
		    {		    	
		    	hour_s = "0" + hour_s;
		    }
		    if(min_s.length == 1)
		    {		    	
		    	min_s = "0" + min_s;
		    }
		    
		    var addChargStDt_s = date_s + "-" + month_s + "-"+ year_s + " " + hour_s + ":" + min_s;
			//var addChargStDt_s = newDateObj.toString('dd-MM-yyyy hh:mm');
			
			/* Achintya End - 31-07-2012 */

			document.forms[0].elements['bean.add_charg_st_dt_s'].value = addChargStDt_s;
		}
		
		/* This function invokes after closing the Date Picker. */
		function afterDateTimePicker(fld)
		{
			if(fld == "bean.notice_issued_dt_s")
			{
				populateAddlChrgStartingDt();
			}
		}
		
	</script>
</html>