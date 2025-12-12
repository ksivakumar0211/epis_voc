<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%-- <%
String param1=request.getSession().getAttribute("PARAM1").toString();
//String param2=request.getSession().getAttribute("PARAM2").toString();
System.out.println(param1);
//System.out.println(param2);
%> --%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Bill Generation</title>
</head>
<body>
   <jsp:include page="/jsp/common/header.jsp" />
   
 <!-- <div id=section_to_print1 style='width:400px'><h4 align=center>VOCPT - TRAFFIC DEPT - PASS SECTION</h4><table class='prntbl' style='width:100%'><tr><td>Date:</td><td>25-03-2013</td><tr><td>Location:</td><td colspan=3>GG</td></tr><tr><td>Location:</td><td colspan=3>Green Gatepass Section</td></tr></table></div> -->	
 <!-- //by KB,not required as said by Suman da on 26.03.2013. -->
 
   
   <s:form id="AgentRemittanceSlipGenForm" action="AgentRemittanceSlipGenAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task"  />
	<div align="center" >
	<!-- <div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;"> -->
	<br>
	<div align="center" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:40%">
	 <table width="100%" align="center">
	    	
	    	 <%-- <tr>
			    <td  width="100"><g:Fieldlabel text="Vessel Name"  /></td>
		        <td  width="200">
		            <s:fielderror fieldName="bean.vessel_name" /> 
		            <s:textfield name="bean.vessel_name" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
			    </td>
	    	</tr> --%>
	    	
	    	<tr>
	    		<td>
	    			<br>
	    		</td>
	    	</tr>
	    	<tr align="center">
	    	    <td><g:Fieldlabel text="Date" isRequired="true"/></td>
	    	    <td>  
	    	    	<ul class="errorMessage" id="closeDt" style="display:none;">
	                   <li><span>Closing Date is required.</span></li>
	       		    </ul>
	       		    
	    	      <s:textfield 	name="bean.remittance_for_date_s" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
	    	      <input type=button class=calB onclick="g_Calendar.show(event,'bean.remittance_for_date_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<tr>
				<td>
					<br>
				</td>
			</tr>
			
			<tr align="center">
	    	    <td><g:Fieldlabel text="Location"  isRequired="true"/></td>
				<td>
					<ul class="errorMessage" id="locValue" style="display:none;">
	                   <li><span>Location is required.</span></li>
	       		    </ul>
	       		    
					<s:select name="bean.location" label="Location" onchange="printBtnEnable()"
						list="locationDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
	    	</tr>
	    	<tr>
				<td>
					<br>
				</td>
			</tr>	    	  	
			</table>
	</div>
	<br></br>
	<div align="center" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:40%">
			<table width="100%" align="center">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
					<td align="center">
					<input type=button value="Generate" class="button_example" id="closeDayBtn" onclick="valueReturn()">
			 		<!-- tabindex="1" -->
			 		
					<%-- <td align="right">
		 				<g:MultiEntryButton task="closeDayRemittance" 
		 								    buttonId="portOperation.application.cargoChargeAssesment.tab1.ok" 
		 								    buttonLabel="Close Day" 
		 								    gridID=""/>
					</td> --%>
					
		 				<%-- <g:MultiEntryButton task="cancelRemittance" 
		 								    buttonId="cargoOperation.transaction.remittanceSlipGen.cancel.ok" 
		 								    buttonLabel="Cancel" 
		 								    gridID=""/> --%>
					
		 				<%-- <g:MultiEntryButton task="show" 
		 								    buttonId="cargoOperation.transaction.remittanceSlipGen.exit.ok" 
		 								    buttonLabel="Exit" 
		 								    classStyle="button_example"
		 								    gridID=""/> --%>
		 				<!-- <input type=button value="Exit" class="button_example" onclick="javascript:exitShow();" > -->
		 				<input id="exitBtn" type=button value="Exit" class="button_example" onclick="confirm('Do you want to Exit?')==true?(document.forms[0].elements['task'].value='show',document.forms[0].submit()):''" onblur="focusChange()">
						<!-- tabindex="2" -->
					</td>
				</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
			</table>
	</div>
	<br>
		<%-- <div style="width: 99%"  align="center" id="linkReport" >
	    	<!-- <a title="Click to Generate Bill" onclick="return confirmChieldLink('Do you want to Generate Bill?')" href="ReportGenerationAction.action?task=billGenerate2">Generate Bill</a> -->
	    	<font size="3"><a title="Click to Generate Bill" onclick="return confirmChieldLink('Do you want to Generate Bill?')" href="javascript:showDetailVsl()">Generate Bill</a></font>
	    	<g:QuickLink linkAccessId="portOperation.transaction.calinf.add" 
	    					text="Generate Bill" 
	    					params="bean.agent_customer_id,bean.vessel_no,bean.report_type"
				     		task="billGenerate2" />	
	  	</div>
	  	<div style="width: 99%"  align="center" id="linkReport_Disabled" >
	    				<font size="3">Generate Bill</font>
	  	</div> --%>
	<div>  
			<table width="80%" align="center">
			  <tr>
			  <td align="center">
					<input type=button value="Remittance Slip Printing" class="button_example" 
					id="remittancePrintBtn" onclick="printReport()" ><!-- tabindex="3" -->
			 </td>
			 </tr> 
			</table>
	</div>
	</div>
	
	<!-- <div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:250px;background-color:#F0FFF0;"> C6D2EF -->
	<!-- <div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:150px; width:99%;background-color:#CFD7ED;">
	
		<h2>Bill Details</h2>
	
	</div> -->
		
   </s:form>
   <jsp:include page="/jsp/common/footer.jsp"  />
</body>
 	<script type="text/javascript">
 		/* onloadButtonDisable();
 		function onloadButtonDisable(){
 			document.getElementById("remittancePrintBtn").disabled = true;
 			document.getElementById("closeDayBtn").disabled = false;
 			
 		} */
 		/* function exitShow(){
 			location.href="AgentRemittanceSlipGenAction.action?task=show";
 			//document.getElementById("AgentRemittanceSlipGenForm").submit();
 			//
 		}
 		function confirmExit(val){ 
			
 			if(val==null || val.toString()=='null' )
 			    return false;
 			else
 				return confirm (val);
 				
 		} */
 		function valueReturn(){
 			var remDay = document.getElementsByName('bean.remittance_for_date_s')[0].value; 
 	    	var loc = document.getElementsByName('bean.location')[0].value;
 			//location.href = "RemittanceSlipGenAction.action?task=closeDayRemittance&close_day="+remDay+"&location="+loc;
 	    	var found=false;
			if(remDay=='')
			{
				document.getElementById('closeDt').style.display="block";
				found=true;
				if(loc=='S')
				{
					document.getElementById('locValue').style.display="block";
					found=true;
					//return false;
				}
				else
				{
					document.getElementById('locValue').style.display = 'none';
				}
				
				return false;
			}
			else
			{
				document.getElementById('closeDt').style.display = 'none';
				if(loc=='S')
				{
					document.getElementById('locValue').style.display="block";
					found=true;
					return false;
				}
				else
				{
					document.getElementById('locValue').style.display = 'none';
				}
				//found=false;
			}
 			
			//printReportOnGenerate(remDay,loc); report generate logic not required.
 			
 			document.forms[0].elements['task'].value = 'closeDayRemittance';
 	    	document.forms[0].submit();
 		}
 		
 		function printReport(){
 			var remDay = document.getElementsByName('bean.remittance_for_date_s')[0].value; 
 	    	var loc = document.getElementsByName('bean.location')[0].value;
 	    	
 	    	var found=false;
			if(remDay=='')
			{
				document.getElementById('closeDt').style.display="block";
				found=true;
				if(loc=='S')
				{
					document.getElementById('locValue').style.display="block";
					found=true;
					//return false;
				}
				else
				{
					document.getElementById('locValue').style.display = 'none';
				}
				
				return false;
			}
			else
			{
				document.getElementById('closeDt').style.display = 'none';
				if(loc=='S')
				{
					document.getElementById('locValue').style.display="block";
					found=true;
					return false;
				}
				else
				{
					document.getElementById('locValue').style.display = 'none';
					printBtnEnable();
				}
				//found=false;
			}
 			
			location.href = "AgentRemittanceSlipGenAction.action?task=reportGenerate&remittance_for_date="+remDay+"&location="+loc;
	 	    	
 		}
 		/* function printReportOnGenerate(remDay,loc){
 			//var remDay = document.getElementsByName('bean.remittance_for_date_s')[0].value; 
 	    	//var loc = document.getElementsByName('bean.location')[0].value;
 	    	
 	    	location.href = "RemittanceSlipGenAction.action?task=reportGenerate&remittance_for_date="+remDay+"&location="+loc;
 		} */
 		
 		function afterDateTimePicker(s)
 		{
 		  
 			if( s=='bean.remittance_for_date_s' )//s=='bean.schedule_date_to_s' ||
 			{
 				var remiDate=document.getElementsByName('bean.remittance_for_date_s')[0].value;
 				//var endTime=document.getElementsByName('bean.schedule_date_to_s')[0].value;
 				if(remiDate!='')//&& endTime!=''
 				{
 					/* document.forms[0].elements['task'].value='populateBerthPlanDtl';	
 					document.forms[0].submit(); */	
 					printBtnEnable();
 				}
 			}
 		}
 		function printBtnEnable(){
 			
 			var remDay = document.getElementsByName('bean.remittance_for_date_s')[0].value; 
 	    	var loc = document.getElementsByName('bean.location')[0].value;
 	    	if(remDay!=''){
 	    		if(loc!='S'){
 	    		
 	    		document.getElementById('locValue').style.display = 'none';
 	 	    	document.getElementById('closeDt').style.display = 'none';
	 			$.post("AgentRemittanceSlipGenAction.action", { task: "ajaxCall", remittance_date: remDay, location: loc },
						function(remRunId) {
	 				//alert('Run Id = '+remRunId);
			 				if(remRunId!=''){
		 						document.getElementById("remittancePrintBtn").disabled = false;
				 	 			document.getElementById("closeDayBtn").disabled = false;
				 	 			document.getElementById('closeDayBtn').focus();
			 				}
			 				else if(remRunId==''){
			 					document.getElementById("remittancePrintBtn").disabled = true;
				 	 			document.getElementById("closeDayBtn").disabled = false;
				 	 			document.getElementById('closeDayBtn').focus();
			 				}
					}
				);
 	    		}
 	    	}
 		}
 		 
 		load();
 		function load(){
 			document.getElementsByName('bean.remittance_for_date_s')[0].value = '';
 			document.getElementsByName('bean.location')[0].value = 'S';
 		} 
 		
 		function focusChange(){
 			//document.getElementById('remittancePrintBtn').focus();
 		}
 	</script>
</html>