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
	
	
	<s:form action="RentDemandNtGenAction" enctype="multipart/form-data" method="POST">
	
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
				<!-- Commented by Soumita on 29.03.2013 as per caro_mom_3 -->
				<!-- <td width="150"><g:Fieldlabel text="Assessment Date" isRequired="true" /></td> -->
				
				<td width="150"><g:Fieldlabel text="Generation Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.assess_date_s" /> 
					<s:textfield name="bean.assess_date_s" readonly="true" size="15" cssClass="readOnlyTextBox" />
					<!-- <input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.assess_date_s',false,'dd-mm-yyyy')">	 -->				
				</td>
				
				<td><g:Fieldlabel text="Allotment&nbsp;Order&nbsp;Number" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent_nm" /> 
					<s:hidden name="bean.agent_nm"></s:hidden>
					<s:textfield name="bean.allotment_order_no" size="20" maxlength="20" />		
					<s:hidden name="bean.allotment_order_date"></s:hidden>
					<s:hidden name="bean.location"></s:hidden>
					<s:hidden name="bean.plotNo"></s:hidden>
					
					<g:Lookup 
						 	lookupID="lookup_party"
					     	fieldNames="allotment_order_no,allotment_order_date_s,agent_name,location_desc,position"
						 	columnNames="Allotment No.,Allotment Order Date,Party,Location,Plot No."
						 	textFieldNames="bean.allotment_order_no,bean.allotment_order_date,bean.agent_nm,bean.location,bean.plotNo"
						 	actionName="RentDemandNtGenAction.action" task="lookUpParty" 
						 	lookupTitle="Allotment Order Number"
						 	height="300"
						 	width="750"
					/>
				</td>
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
						<g:SubmitButton buttonId="cargoOperation.transaction.rentDemandNtGen.add.save" buttonLabel="Generate" />
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to Rental Demand Note Generation show" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	<!-- Added By Soumita on 22.03.2013 -->
	<script type="text/javascript">
	load();
	function load()
	{
		var date=new Date();
		var month=date.getMonth()+1;
		var day=date.getDate();
		var year=date.getFullYear();
		
		/* var hour=date.getHours();
		var minute = date.getMinutes(); */
		
		if(month<10)
			month="0"+month;
		if(day<10)
			day="0"+day;
		
		/* if(hour<10)
			hour="0"+hour;
		if(minute<10)
			minute="0"+minute; */
		
	
		//var today=day+"-"+month+"-"+year+" "+hour+":"+minute;
		var today=day+"-"+month+"-"+year;
		document.forms[0].elements['bean.assess_date_s'].value=today;
		document.forms[0].elements['bean.assess_date_s'].readOnly=true;
		document.forms[0].elements['bean.assess_date_s'].className ='readOnlyTextBox';
		
	}
	
	$(document).ready(function(){

		setAutoComplete('RentDemandNtGenAction.action','lookUpAutoParty','bean.allotment_order_no,bean.allotment_order_date,bean.agent_nm,bean.location,bean.plotNo',1, 'Allotment No.,150,Allotment Order Date,150,Party,250', null);
	});
	
	</script>
</body>

</html>