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
	<s:form action="RentVacationApplicationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<table>			
			<!-- R1 Start -->
			<tr>	
				<td><g:Fieldlabel text="Allotment Order No" isRequired="true" /></td>
				<td width="220">
					<s:fielderror fieldName="bean.allotment_order_no" /> 
					<s:textfield name="bean.allotment_order_no" size="20" maxlength="10" cssClass="readOnlyTextBox"/> 
					<%-- <g:Lookup 
							  lookupID="lookup_allotment_order"
					          fieldNames="allotment_order_no,allotment_order_date_s,rent_req_document_no,rent_req_amend_no,party_name,party_code"
							  columnNames="Allotment Order No,Allotment Order Date,Rent Requisition Document No,Rent Requisition Ammendment No,Party"
						      textFieldNames="bean.allotment_order_no,bean.allotment_order_date_s,bean.rent_req_document_no,bean.rent_req_amend_no,bean.party_name,bean.party_code"
						      actionName="RentVacationApplicationAction.action" task="lookUpAllotMentOrder" 
							  lookupTitle="Allotment Order"
						      height="300"
						      width="500"
					/> --%>
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookup_allotment_order" -->
<!-- 					          fieldNames="allotment_order_no,allotment_order_date_s,party_name,party_code" -->
<!-- 							  columnNames="Allotment Order No,Allotment Order Date,Party Name" -->
<!-- 						      textFieldNames="bean.allotment_order_no,bean.allotment_order_date_s,bean.party_name,bean.party_code" -->
<!-- 						      actionName="RentVacationApplicationAction.action" task="lookUpAllotMentOrder"  -->
<!-- 							  lookupTitle="Allotment Order" -->
<!-- 						      height="300" -->
<!-- 						      width="500" -->
<!-- 					/> -->
						<g:Lookup 
							  lookupID="lookup_allotment_order"
					          fieldNames="allotment_order_no,party_name,allotment_order_date_s,quantity,party_code"
							  columnNames="Allotment Order No,Agent,Allotment Order Date,Area"
						      textFieldNames="bean.allotment_order_no,bean.party_name,bean.allotment_order_date_s,bean.quantity,bean.party_code"
						      actionName="RentVacationApplicationAction.action" 
						      task="lookUpAllotMentOrder" 
							  lookupTitle="Allotment Order"
						      height="300"
						      width="700"
						/>
					
					<%-- <s:hidden name="bean.rent_req_document_no" /> 
					<s:hidden name="bean.rent_req_amend_no" />  --%>
					
				</td>
				<td><g:Fieldlabel text="Agent" isRequired="false"/></td>
				<td>				
				<s:textfield name="bean.party_name" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name="bean.party_code" /> 
				</td>
				</tr>
				<tr>
				<td width="190"><g:Fieldlabel text="Allotment Order Date" isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.allotment_order_date_s" /> 
					<s:textfield name="bean.allotment_order_date_s" size="12" readonly="true" cssClass="readOnlyTextBox"/>
<!-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')"> -->
				</td>
				<td><g:Fieldlabel text="Area" isRequired="false"/></td>
				<td>				
				<s:textfield name="bean.quantity" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Vacation Date" isRequired="true" /></td> 
					<td width = "220">
					<s:fielderror fieldName="bean.vacation_on_s" /> 
					<s:textfield name="bean.vacation_on_s" size="12" onblur='check_date(this,10)' />
<!-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.vacation_on_s',false,'dd-mm-yyyy')">	 -->
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.vacation_on_s',false,'dd-mm-yyyy')">
					</td>
				</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>					
				<%-- <td><g:Fieldlabel text="Rent Requisition Document No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_req_document_no" /> 
					<s:textfield name="bean.rent_req_document_no" size="20" maxlength="50" cssClass="readOnlyTextBox" />
				</td>
				<td><g:Fieldlabel text="Rent Requisition Ammendment No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_req_amend_no" /> 
					<s:textfield name="bean.rent_req_amend_no" size="20" readonly="true" cssClass="readOnlyTextBox" />
					
				</td> --%>				
			</tr>
			<!-- R2 End -->
			<!-- R3 Start -->
<!-- 			<tr>					 -->
<%-- 				<td><g:Fieldlabel text="Application No" isRequired="true"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.application_no" /> 				 --%>
<%-- 				<s:textfield name="bean.application_no" size="20" maxlength="10" />  --%>
<!-- 				</td>	 -->
				
<!-- 			</tr> -->
			<!-- R3 End -->
			<!-- R4 Start -->
<!-- 			<tr>	 -->
<%-- 				<td width="190"><g:Fieldlabel text="Application Date" isRequired="true" /></td> --%>
<!-- 				<td width = "190"> -->
<%-- 					<s:fielderror fieldName="bean.application_date_s" />  --%>
<%-- 					<s:textfield name="bean.application_date_s" readonly="true" size="20" --%>
<!-- 						         cssClass="readOnlyTextBox" /> -->
<!-- 					<input type=button class=calB  -->
<!-- 					onclick="g_Calendar.show(event,'bean.application_date_s',true,'dd-mm-yyyy')">					 -->
<!-- 				</td> -->
<%-- 				<td><g:Fieldlabel text="Applicant Name" isRequired="true"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.applicant_name" /> 				 --%>
<%-- 				<s:textfield name="bean.applicant_name" size="20" maxlength="30" />  --%>
<!-- 				</td>				 -->
<!-- 			</tr> -->
			<!-- R4 End -->
			<!-- R5 Start -->			
			<tr>				
<%-- 				<td width="190"><g:Fieldlabel text="Vacation Reason" isRequired="false" /></td> --%>
<!-- 				<td width="190"> -->
<%-- 					<s:fielderror fieldName="bean.vacation_reason" />  --%>
<%-- 					<s:textfield name="bean.vacation_reason" size="20" maxlength="30"/>  --%>
<!-- 				</td> -->
<%-- 				<td><g:Fieldlabel text="Status" isRequired="true" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:select name="bean.status_flag" label="Status" list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"/> --%>
<!-- 				</td>		 -->
				<s:hidden name="bean.status_flag" />
			</tr>	
			<!-- R5 End -->
		</table>
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>
			<!-- Save Button -->
			<table width=100% >
				<tr>
<!-- 					<td colspan="4" align="right"> --> <!-- commented by priyanka as per instruction of subhobrata da -->
					<td align="center">
						<g:SubmitButton buttonId="portOperation.transaction.rentVacationApplication.add.save" buttonLabel="Save" />
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to Rent Vacation Application Show page" 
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