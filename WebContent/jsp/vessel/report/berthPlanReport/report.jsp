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
  	
  	<!--  Achintya Start - 02092013
  	      Type of Change: Block the following code & re-write the corrected code -->
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
  	<!--  Achintya End - 02092013 -->
  	
		<s:hidden name="task" />
		<s:hidden name="__report" value="reports\vessel\Berth_Plan\Berthing_Plan.rptdesign" />
		<!-- <div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:150px;overflow: auto;">
				<H2>Berth Plan</H2> -->
				<table cellpadding="2" cellspacing="2">
				<tr>
				<td ><g:Fieldlabel text="Berthing Program Date"  isRequired="true" /></td>
				<td width="200px">
					<ul class="errorMessage" id="dateMessage" style="display:none;">
                       	<li><span>Berthing Program Date is required.</span></li>
       				</ul>
					<s:textfield name="P_DATE" size="11" readonly="true" cssClass="readOnlyTextBox" onblur="maxAmendmentNo();check_date(this,10)" /><!-- <FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT> -->
					<input type=button class=calB onclick="g_Calendar.show(event,'P_DATE',false,'dd-mm-yyyy')">
				</td>
				<!-- </tr>
				<tr> -->
				<td><g:Fieldlabel text="Amendment No"  isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="amendMessage" style="display:none;">
                       	<li><span>Amendment No is required.</span></li>
       				</ul>
					<s:textfield name="P_AMD_NO" size="10" ize="30" readonly="true" cssClass="readOnlyTextBox" />	
						<g:Lookup 
							lookupID="lookupAmendmentNo"
							fieldNames="meeting_amd_no"
							columnNames="Amendment No"
							textFieldNames="P_AMD_NO"
							actionName="BerthPlanReportAction.action" 
							task="lookupAmendmentNo" 
							lookupTitle="Amendment No"
							height="200"
							width="200"	
							paramLists="P_DATE"										     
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
				<!-- </div>
			</div>
		</div>			 -->		
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	
	maxAmendmentNoForLoad();
	meetingDtForLoad();

	function afterDateTimePicker(bid)
	{
		maxAmendmentNo();
	}
	function maxAmendmentNoForLoad()
	{
		<%
		Object meetingAmend = request.getAttribute("maxAmend");
		%>
		document.getElementById('P_AMD_NO').value='<%=meetingAmend%>';
	}
	
	function meetingDtForLoad()
	{
		<%
		String meetingDt = request.getAttribute("berthingDt").toString();
		System.out.println("Date="+meetingDt);
		if(meetingDt!=null)
		{
		%>
		var dt='<%=meetingDt%>';
		document.getElementById('P_DATE').value=dt;
		<%
		}
		%>
	}
	
	function maxAmendmentNo()
	{
// 		document.forms[0].elements['task'].value='maxAmendmentNo';
// 		document.forms[0].action = "BerthPlanReportAction";
//         document.forms[0].submit();
        
        var dt = document.getElementsByName('P_DATE')[0].value;
    	var paramNames = ["dt"];	  
		var paramValues = [dt];	  
		var returnMethodName="ajaxCallReturn";
		
		commonAjaxCall("BerthPlanReportAction.action","maxAmendmentNo",paramNames,paramValues,returnMethodName);
	}
	
	function ajaxCallReturn(data)
	{
		
		document.getElementsByName('P_AMD_NO')[0].value=data;
		
	}
	
	function validate()
	{
		var date=document.getElementById('P_DATE').value;
		var amendNo=document.getElementById('P_AMD_NO').value;
		var found=false;
		
		if(date=='')
		{
			document.getElementById('dateMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('dateMessage').style.display='none';
			//found=false;
		}
		if(amendNo=='')
		{
			document.getElementById('amendMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('amendMessage').style.display='none';
			//found=false;
		}
		if(found){
			return false;
		}
		
		return true;
		
	}
</script>
</html>
