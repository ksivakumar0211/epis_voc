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

		<s:hidden name="__report" value="reports\vessel\vesselSailing\VesselSailing.rptdesign" />
<!-- 		<div align="center" > -->
<!-- 			<div align="left" style="width:100%;" id="tabberidx" class="tabber"> -->
<!-- 				<div class="tabbertab" style="height:150px;overflow: auto;"> -->
<!-- 				<H2>Vessel Sailing</H2> -->
				<table cellpadding="2" cellspacing="2">
				<tr>
				<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
				<td width="50%">
					<ul class="errorMessage" id="fromDateMessage" style="display:none;">
                       	<li><span>From Date is required.</span></li>
       				</ul>
					<s:textfield name="From_date" size="11" readonly="true" onblur='check_date(this,10)' />
<!-- 					<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT> -->
					<input type=button class=calB onclick="g_Calendar.show(event,'From_date',false,'dd-mm-yyyy')">
				</td>
<!-- 				</tr> -->
<!-- 				<tr> -->
				<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
			
				<td>
					<ul class="errorMessage" id="toDateMessage" style="display:none;">
                       	<li><span>To Date is required.</span></li>
       				</ul>
					<s:textfield name="To_date" size="11" readonly="true" class="readOnlyTextBox" onblur='check_date(this,10)' />
<!-- 					<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT> -->
					<input type=button class=calB onclick="g_Calendar.show(event,'To_date',false,'dd-mm-yyyy')">
				</td>
				</tr>
				
				<tr>
				<td align="center" colspan="4">
					<input type = "submit"  value="Report" onclick="return validate();">
				</td>
				</tr>
				
				</table>
<!-- 				</div> -->
<!-- 			</div> -->
<!-- 		</div>					 -->
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	
	function validate()
	{
		var fromDate=document.getElementById('From_date').value;
		var toDate=document.getElementById('To_date').value;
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
