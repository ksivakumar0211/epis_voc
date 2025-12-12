<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>
<%
SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\general\GN016\RPT_GN016.rptdesign" />
		<br>
		<table cellpadding="2" cellspacing="2">
				<tr>
						              
					<td>&nbsp;&nbsp;</td>
					<td>&nbsp;&nbsp;</td>
					<td><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td width="300">
						<ul class="errorMessage" id="fromDate" style="display:none;">
                        	<li><span>From Date is required.</span></li>
        				</ul>
						<s:textfield name="P_FROM_DATE" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd/mm/yyyy')"> 
					</td>
					<td><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td>
						<ul class="errorMessage" id="toDate" style="display:none;">
                        	<li><span>To Date is required.</span></li>
        				</ul>
						<s:textfield name="P_TO_DATE" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd/mm/yyyy')"> 
					</td>
				</tr>
				
				
				<tr>
					<td>&nbsp;&nbsp;</td>
					<td>&nbsp;&nbsp;</td>
					<td><g:Fieldlabel text="Category"  /></td>
					<td>
					<ul class="errorMessage" id="paymentCategory" style="display:none;">
                        	<li><span>Payment Category is required.</span></li>
        				</ul>
						<s:select name="p_category" label="Payment Category"
							list="paymentRefundList" listKey="key" listValue="value" headerKey="DEBIT"
						/>			
					</td>
					
					<td><g:Fieldlabel text="Type"  />	</td>
					<td>
				<!--  	<ul class="errorMessage" id="paymantMode" style="display:none;">
                        	<li><span>Payment Mode is required.</span></li>
        				</ul>-->
						<s:select name="PP_PAYMENT_MODE" label="paymantMode"
							list="paymentModeList" listKey="key" listValue="value" headerKey="A" 
						/> 
						<s:hidden name="P_PAYMENT_MODE" id="hidden"/>				
					</td>
				</tr>
				<tr>	
				    <td>&nbsp;&nbsp;</td>
					<td>&nbsp;&nbsp;</td>
				    <td><g:Fieldlabel text="Bank" isRequired="false" /></td>
					<td>
				<!--  	<ul class="errorMessage" id="bankNm" style="display:none;">
                        	<li><span>Bank is required.</span></li>
        				</ul> -->
						<s:textfield name="p_bank_name" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						<g:Lookup 
							lookupID="lookUpBank"
							fieldNames="bank_name"
							columnNames="Bank"
							textFieldNames="p_bank_name"
							actionName="ChequeForwardingStatementForZoneA.action" 
							task="lookUpBank" 
							lookupTitle="Bank"
							height="200"
							width="200"	
																     
						/>
					</td>
					<td><g:Fieldlabel text="Zone"  /></td>
					<td>
					<ul class="errorMessage" id="zone" style="display:none;">
                        	<li><span>Zone is required.</span></li>
        				</ul>
						<s:select name="b_zone_id" label="Zone"
							list="zoneList" listKey="key" listValue="value" headerKey="ZONE/1"
						/>		
					</td>
					
					
				</tr>
				
		    </table>
		    <br>
		    <table align="center" cellpadding="2" cellspacing="2">		
				<tr align="left">					
					<td align="center" colspan="4"><input type="submit" value="Report" onclick="return formValidate();" ></td>
			    </tr>
				
			</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
function formValidate()
{
 
	var fromDate=document.getElementById('P_FROM_DATE').value;
	var toDate=document.getElementById('P_TO_DATE').value;
	var payCat=document.getElementById('p_category').value;
	var payMod=document.getElementById('PP_PAYMENT_MODE').value;
	//var bankNm=document.getElementById('p_bank_name').value;
	
	if(fromDate=='')
	{
		document.getElementById('fromDate').style.display="block";
		return false;
	}
	if(toDate=='')
	{
		document.getElementById('toDate').style.display="block";
		return false;
	}
	if(payCat=='')
	{
		document.getElementById('paymentCategory').style.display="block";
		return false;
	}
	 if(payMod=='A')
	{
		 document.getElementById('hidden').value=null;
		
	} 
	 else if(payMod=='EDI')
	{
		 document.getElementById('hidden').value='EDI';
		
	} 
	 else if(payMod=='PCS')
	{
		 document.getElementById('hidden').value='PCS';
		
	} 
	 else if(payMod=='DDQ')
		{
			 document.getElementById('hidden').value='DDQ';
			
		} 
	/* if(bankNm=='')
	{
		document.getElementById('bankNm').style.display="block";
		return false;
	} */

	
		return true;
}
</script>
</html>
