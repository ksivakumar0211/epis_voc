<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report" value="reports\railOperation\RL06\rl06_PenaltyAmount.rptdesign" />
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:150px;overflow: auto;">
				<H2>Penalty Amount</H2>
				<table cellpadding="2" cellspacing="2">
				<tr>
				<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="fromDateMessage" style="display:none;">
                       	<li><span>From Date is required.</span></li>
       				</ul>
					<s:textfield name="P_FROM_DATE" size="25" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd-mm-yyyy')">
				</td>
				</tr>
				<tr>
					
				<!-- 
				<td width="60%">
					<input type="text" name="From_date"
							value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
					
					<input type=button class=calB onclick="g_Calendar.show(event,'From_date',false,'dd-mm-yyyy')">						
				</td>
				-->
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="toDateMessage" style="display:none;">
	                       	<li><span>To Date is required.</span></li>
	       				</ul>
						<s:textfield name="P_TO_DATE" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd-mm-yyyy')">
					</td>
					
					<tr>
                    <td><g:Fieldlabel text="Module"  isRequired="true" /></td>
           
                    <td width="300">
<%--                            <ul class="errorMessage" id="moduleMsg" style="display:none;">
                              	<li><span>Module is required.</span></li>
	       				</ul> --%>
                            <s:select name="P_Module" label="Module"
                            list="moduleDesc" listKey="key" listValue="value" headerKey="Railway"
                        />
                            
                    </td>
        
				</tr>
				<tr><td></td></tr>
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return validate();">
					</td>
				</tr>
				
				</table>
				</div>
			</div>
		</div>					
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
// 	function formValidate()
// 	{
// 		var formDate = document.forms[0].elements['From_date'].value;
// 		var toDate = document.forms[0].elements['To_date'].value;
		
		
// 		if(formDate == '')
// 		{
// 			alert("Form Date is required.");
// 			return false;
// 		}
// 		if(toDate == '')
// 		{
// 			alert("To Date is required.");
// 			return false;
// 		}
// 		return;
// 	}
	
	
	function validate()
	{
		var fromDate=document.getElementById('P_FROM_DATE').value;
		var toDate=document.getElementById('P_TO_DATE').value;
		var module=document.getElementById('P_Module').value;
		var found=false;
		
		if(fromDate=='')
		{
			document.getElementById('fromDateMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('fromDateMessage').style.display='none';
			//found=false;
		}
		if(toDate=='')
		{
			document.getElementById('toDateMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('toDateMessage').style.display='none';
			//found=false;
		}
		if(found){
			return false;
		}
		
		return true;
		
	}
</script>
</html>
