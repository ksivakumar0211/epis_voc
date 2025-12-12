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
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\portOperation\po_021\PO_021.rptdesign" />
		<!--<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				 <div class="tabbertab" style="height:150px;overflow: auto;">
				<H2>Commoditywise Import Cargo Despatched By Different Modes Of Transport</H2> -->
				<table cellpadding="2" cellspacing="2">
				<tr>
				<%-- <td><g:Fieldlabel text="From Year"  isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="fromYrMessage" style="display:none;">
                       	<li><span>From Date is required.</span></li>
       				</ul>
					<s:select name="FROM_YR" label="From Year" 
						list="yearDesc" listKey="key" listValue="value" headerKey="2000" />
				</td> --%>
				</tr>
				<tr>
				<!-- 
				<td width="60%">
					<input type="text" name="From_date"
							value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
					
					<input type=button class=calB onclick="g_Calendar.show(event,'From_date',false,'dd-mm-yyyy')">						
				</td>
				-->
					
					<%-- <td><g:Fieldlabel text="To Year"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="toYrMessage" style="display:none;">
	                       	<li><span>To Year is required.</span></li>
	       				</ul>
						<s:select name="TO_YR" label="To Year" 
						list="yearDesc" listKey="key" listValue="value" headerKey="2000" />
					</td> --%>
					
					<td width="140"><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="FROM_YR" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'FROM_YR',false,'dd-mm-yyyy')">
					</td>
					
					<td width="140"><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="TO_YR" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'TO_YR',false,'dd-mm-yyyy')">
					</td>
					
					<!-- 
					<td>		
						<input type="text" name="To_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'To_date',false,'dd-mm-yyyy')">
					</td>
					-->
				</tr>
				</table>
				<table width="100%">
				<tr>					
					<td align=center width="100%">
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
// 		var formYr = document.forms[0].elements['FROM_YR'].value;
// 		var toYr = document.forms[0].elements['TO_YR'].value;
		
		
// 		if(formYr == '')
// 		{
// 			alert("Form Year is required.");
// 			return false;
// 		}
// 		if(toYr == '')
// 		{
// 			alert("To Year is required.");
// 			return false;
// 		}
// 		return;
// 	}

function validate()
	{
		/* var fromYr=document.getElementById('FROM_YR').value;
		var toYr=document.getElementById('TO_YR').value;
		var found=false;
		if(fromYr=='')
		{
			document.getElementById('fromYrMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('fromYrMessage').style.display='none';
			//found=false;
		}
		if(toYr=='')
		{
			document.getElementById('toYrMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('toYrMessage').style.display='none';
			//found=false;
		}
		if(found){
			return false;
		}
		
		return true; */
		
	var formDt = document.forms[0].elements['FROM_YR'].value;
	var toDt = document.forms[0].elements['TO_YR'].value;		
			
			
	if(formDt == '')
	{
		alert("From Date is required.");
		return false;
	}
	if(toDt == '')
	{
		alert("To Date is required.");
		return false;
	} 
		
	}
</script>
</html>
