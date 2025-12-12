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
	<s:form action="LicenseRentDemandNoteGenerationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:320px;overflow: auto;">
			<H2>Header</H2>
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Assessment Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.assess_date_s" /> 
					<s:textfield name="bean.assess_date_s" readonly="true" size="15" cssClass="readOnlyTextBox" />
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.assess_date_s',false,'dd-mm-yyyy')">					
				</td>
				<td width="150"><g:Fieldlabel text="Demand Note Type" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.demand_note_type" /> 
					<s:select name="bean.demand_note_type" label="Active" list="demandNoteTypeDesc" listKey="key" listValue="value" headerKey="R" />
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>	
				<td><g:Fieldlabel text="Party" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent_nm" /> 
					<s:textfield name="bean.agent_nm" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>		
					<g:Lookup 
						 	lookupID="lookup_party"
					     	fieldNames="agent_nm"
						 	columnNames="Party"
						 	textFieldNames="bean.agent_nm"
						 	actionName="LicenseRentDemandNoteGenerationAction.action" task="lookUpParty" 
						 	lookupTitle="Party"
						 	height="300"
						 	width="500"
					/>
				</td>
<!-- Commented by Ayan -->
<%-- 				<td><g:Fieldlabel text="Status" isRequired="false" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 			    	<s:select name="bean.status_flag" label="Active" list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" /> --%>
<!-- 				</td> -->
<!-- Commented by Ayan -->
		 	</tr>
			<!-- R2 End -->
		</table>
		</div>
		</div>
		</div>	
			<g:PopupMessage height="100" width="40" top="70" left="140"/>
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.licenseRentDemandNoteGeneration.add.save" buttonLabel="Submit" />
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
<%-- <script>
function afterDateTimePicker(s)
{
	
	if(s=='bean.rent_end_date_s')
	{
		var startTime=document.getElementsByName('bean.rent_start_date_s')[0].value;
		var endTime=document.getElementsByName('bean.rent_end_date_s')[0].value;
		var chk=getDateTimeDiff(startTime,endTime);
		var a=parseFloat(chk)/(3600*1000);
		
		document.getElementsByName('bean.no_of_periods')[0].value=a/24;//Divided By 24 Hrs To Get The Number Of Days
		
		/* var one_day=1000*60*60*24
		var a = Math.ceil(endTime.getTime()-startTime.getTime())/(one_day);
		//Calculate difference btw the two dates, and convert to days
		//document.write(Math.ceil((today.getTime()-millennium.getTime())/(one_day))+ " days has gone by since the millennium!");
		var a = Math.ceil(endTime.getTime()-startTime.getTime())/(one_day); */		
	}
}

function getDateTimeDiff(d1,d2)
{
  var da1 = d1.split("-");
  var db1 = da1[2].split(" ");
  var dc1 = db1[1].split(":");
  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

  var da2 = d2.split("-");
  var db2 = da2[2].split(" ");
  var dc2 = db2[1].split(":");
  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);

  return dt2-dt1;
}
</script> --%>
</html>