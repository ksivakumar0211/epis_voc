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
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<s:form id="BillReprintingOptionActionForm" action="BillReprintingOptionAction" enctype="multipart/form-data" method="POST">
  	<%-- <form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST"> --%>
  	
		<%-- <s:hidden name="task" value="editSave" /> --%>
		<s:hidden name="task" value="billGenerate" />
		
				<table cellpadding="2" cellspacing="2">
				<%-- <tr>
					<td width="150"><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
					<td width="200">
						<s:textfield name="p_allotment_order_no" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
						<g:Lookup 	lookupID="lookupAllotmentNo"
									fieldNames="allotment_order_no,party"
									columnNames="Allotment Number,Agent"
									textFieldNames="p_allotment_order_no"
									actionName="RentalOccupancyAction.action" 
									task="lookupAllotmentNoForReportTransitBasis" 
									lookupTitle="Allotment Number"
									height="300"
									width="600"
					/>
					</td>
				</tr> --%>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
		    	     <td width="200"><g:Fieldlabel text="Charges Type to Report" isRequired="true" /></td>
			         <td width="370">
			           <%--  <ul class="errorMessage" id="rptTyp" style="display:none;">
		                   <li><span>Charges Type to Report is required.</span></li>
		       		    </ul> --%>		    	      
			            
			            <s:hidden name="type_cd" id="rptId"/>
			            <s:textfield name="bill_type" size="38" tabindex="1" 
			            	onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
				        
				        <g:Lookup lookupID="lookUp_Report_Type"
									fieldNames="bill_type,type_cd"
									columnNames="Charges Type to Report"
									textFieldNames="bill_type,type_cd"
									actionName="BillReprintingOptionAction.action" 
									task="lookupChargesType"
									lookupTitle="Charges Type to Report" 
									height="300" 
									width="350" 
								/>
				    </td>
				</tr>
				
				<tr>    
				    <td  width="100"><g:Fieldlabel text="Bill Number" isRequired="true" /></td>
			        <td  width="200">
			            <s:textfield name="bill_no" size="20"  tabindex="2"  /> 
			            <%-- <s:hidden name="bill_no_2" /> --%>
			            <s:hidden name="bill_dt_s" />
			            <s:hidden name="vesselNumber" />
			            <s:hidden name="agentName" />
			            
			            <g:Lookup lookupID="lookUp_Bill_No"
									fieldNames="bill_no,bill_dt_s,vesselNumber,agentName"
									columnNames="Bill Number,Bill Date,Vessel No,Agent Name"
									textFieldNames="bill_no,bill_dt_s,vesselNumber,agentName"
									actionName="BillReprintingOptionAction.action" 
									task="lookupBillNo"
									lookupTitle="Bill Number" 
									height="320" 
									width="650" 
									paramFieldNames="Charges Type to Report"
									paramLists="type_cd"
								/>
				    </td>
		    	</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report"  tabindex="3" 
								onclick="return formValidate();" >
					</td>
				</tr>
				
				</table>
				
  	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		var billType = document.forms[0].elements['bill_type'].value;
		var type = document.forms[0].elements['type_cd'].value;
		var billNo = document.forms[0].elements['bill_no'].value;
		
		if(billType == '')
		{
			alert("Charges Type to Report is required.");
			return false;
		} 
		if(billNo == '')
		{
			alert("Bill Number is required.");
			return false;
		} 
		
		
		//location.href = "BillReprintingOptionAction.action?task=billGenerate&bill_type="+type+"&bill_no="+billNo;
		document.getElementById("BillReprintingOptionActionForm").submit();
		
		/* $.post("BillReprintingOptionAction.action", { task: "billGenerate", bill_type: type },
				function(rptPath) {
					//document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
					//document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
					//document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
					alert(rptPath);
					if(rptPath!=''){
						//document.forms[0].elements['__report'].value = document.forms[0].elements['rpt_path'].value;
						//document.getElementsByName("bean.st_amount")[0].value = rptPath;
						alert(1);
						document.forms[0].elements['__report'].value = rptPath;
						document.forms[0].submit();
					}else return false;
				}
			); */
			
		
		//return;
	}
</script>

<script>
	$(document).ready(
			
		function(){
		
		//var rpt =  document.getElementById('rptId').value;//28.06.2013
		
		setAutoComplete('BillReprintingOptionAction.action','lookUpAutoChargesType','bill_type,type_cd',0, 'Charges Type to Report,300', null);
		//setAutoComplete('BillReprintingOptionAction.action','lookUpAutoBillNo','bill_no,bill_no_2',0, 'Bill No,250', 'type_cd');
		setAutoComplete('BillReprintingOptionAction.action','lookUpAutoBillNo','bill_no,bill_dt_s,vesselNumber,agentName',0, 'Bill No,100,Bill Date,100,Vessel No,120,Agent Name,270', 'type_cd');
		
		if(!focusRequiredField())document.forms[0].elements['bill_type'].focus();
		
	});
		
</script>
</html>
