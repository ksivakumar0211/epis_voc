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
	<s:form action="IncentiveGenerationAction" method="POST">
		<s:hidden name="task" value="generateIncentive" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.fromDate1" />
		<s:hidden name="bean.toDate1" />
		<!-- table width=100%>		
			<tr>
				<td><g:Fieldlabel text="Month" /></td>
				<td>
					<s:select name="bean.month" label="Month" 
								list="monthDesc" listKey="key" listValue="value" headerKey="01" />
				</td>
				<td><g:Fieldlabel text="Year" isRequired="true" /></td>
				<td>
					<s:select name="bean.year" label="Year" 
								list="yearDesc" listKey="key" listValue="value" headerValue="2012"/>
				</td>
			</tr>
		</table>-->
		<table width="100%">
			<tr>
				<td width="100%">
				&nbsp;&nbsp;
				</td>
			</tr>
		</table>
		
		<table width=100%>		
				<tr>
					<td width="100"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="250">
					    <s:fielderror fieldName="bean.fromDate" /> 
						<input type="text" name="bean.fromDate"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.fromDate',false,'dd-mm-yyyy')">						
					</td>
					
					<td width="100"><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td width="250">
					    <s:fielderror fieldName="bean.toDate" /> 		
						<input type="text" name="bean.toDate"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" />
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.toDate',false,'dd-mm-yyyy')">
					</td>
				</tr>
		</table>	
		<table width="100%">
			<tr>
				<td align="right" width="100%">
					<g:SubmitButton buttonId="chlp.transaction.incentiveGeneration.generateIncentive" buttonLabel="Generate Incentive" />
				</td>
			</tr>
		</table>
			  </table>
				<table width="100%"> 
					<tr>
						<td align="left">
 							<a href="javascript:openStevedoreWagesReport();">Check List For Stevedore Wages</a>
						</td>
					</tr>
					<tr>
						<td align="left">
 							&nbsp;&nbsp;
						</td>
					</tr>				
					<tr>
						<td align="left">
 							<a href="javascript:openShoreWagesReport();">Check List For Shore Wages</a>
						</td>
					</tr>
					
				</table> 
		
     <table width="100%">
	  <tr>
	   <td align="center" width="100%">				
		 <g:Grid tableLabel="Incentive Details:"
				fieldNames="incentive_dt_s,vcn,cargo_name,stevedor_agent_name,emp_no,actual_desg_name,operatoin_desg_name,shift_name,tot_ton_handled,incentive_amt,dust_allow,crane_allow"
				columnNames="Incentive Date,VCN,Cargo,Stevedor Agent,Employee Roll,Actual Designation,Operation Designation,Shift,Tons handled,Incentive Amount,Dust Allow,Crance Allow"
				columnLengths="10,10,10,14,7,10,10,10,5,10,5,5"
				hyperLinkdField="NA" 
				primaryKeys="NA"
				actionName="NA" 
				task="NA" 
				tableHeightInPx="270"
				searchPageResultName="show"	
				isSearchRequied="Y"
				gridID="INCENTIVE_GRID"
		 />
         </td>
	   </tr>
	 </table>		
		<table width="50" align="center">
			<tr>
				<td align="center">
					<g:MultiEntryButton task="confirm" 
		 							    buttonId="chlp.transaction.incentiveGeneration.confirm" 
		 							    buttonLabel="Send To SAP"
		 							    gridID="INCENTIVE_GRID"
		 			/>
				</td>
				<td>&nbsp;&nbsp;</td>
				<td align="center">
					<g:MultiEntryButton task="reject" 
		 							    buttonId="chlp.transaction.incentiveGeneration.reject" 
		 							    buttonLabel="Reject" 
		 							    gridID="INCENTIVE_GRID"
		 			/>
				</td>
			</tr>
		</table>
		      <g:PopupMessage height="100" width="40" top="70" left="140"/>
		     <div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>		    
		     <div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
		
	</s:form>
</body>
<script>

	function openStevedoreWagesReport()
 	{ 
 	<%
		if(request.getAttribute("GANG_INCENTIVE_GENERATED") != null && request.getAttribute("GANG_INCENTIVE_GENERATED").toString().equals("false"))
		{
	%>
		
	   alert("Please Generate Incentive First");
	
	<%
		}else{
	%>
	
		var fromDt = document.getElementsByName('bean.fromDate1')[0].value;
 		var toDt = document.getElementsByName('bean.toDate1')[0].value;

 		var reportFile ='';

		reportFile="reports\\chlp\\CH038_WAGES_CHECK_LIST\\WAGES_CHECK_LIST.rptdesign";
 	
 	    	 var vwid=950;	
 	    	 var vhth=500;
 	    	
 	    	
 	    	 var v_width=1000;
 	    	 var v_height=1000;
 	    	 var v_left=20;
 	    	 var v_top=50;
 	    	 g_widht=vwid;
 	    	 g_height=vhth;
 	    	 g_lookupID='popupID';
 	    	 popupMessage('popUpDiv_popupID',v_width,v_height,v_left,v_top);
 	    	  
 	    	 if(document.getElementById('lookupfrm')!=null)
 	    	 {
 	    	   return;
 	    	 }
 	    	
 	    	var newdiv = document.getElementById('popUpDiv_popupID');
 		
 		    var ss="";
 		
 		    ss=ss+"<table>";
 		    ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
 			ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
 			
 			ss=ss+"<span align='right'>";
 			ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
 			ss=ss+"</span>";
 			ss=ss+"</div>";// new add
 			ss=ss+"</td></tr>";
 			ss=ss+"<tr><td>";
 		    
 		    ss=ss+"<div style='overflow:auto'>";
 			ss=ss+"<iframe src=\""+contextPath+"/jsp/chlp/transaction/incentiveGeneration/stevedoreWagesCheckList.jsp?fromDt="+fromDt+"&toDt="+toDt+"&reportFile="+reportFile+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
 			ss=ss+"</div>";
 			ss=ss+"</td></tr>";
 		    ss=ss+"</table>";
 		    
 			newdiv.innerHTML = ss;
 		    document.body.appendChild(newdiv);
	
	<% } %>
 		
 	}
	
	function openShoreWagesReport(){

	 	<%
		if(request.getAttribute("GANG_INCENTIVE_GENERATED") != null && request.getAttribute("GANG_INCENTIVE_GENERATED").toString().equals("false"))
		{
	%>
		
	   alert("Please Generate Incentive First");
	
	<%
		}else{
	%>
	
		var fromDt = document.getElementsByName('bean.fromDate1')[0].value;
 		var toDt = document.getElementsByName('bean.toDate1')[0].value;

 		var reportFile ='';

		reportFile="reports\\chlp\\CH038_WAGES_CHECK_LIST\\WAGES_CHECK_LIST.rptdesign";
 	
 	    	 var vwid=950;	
 	    	 var vhth=500;
 	    	
 	    	
 	    	 var v_width=1000;
 	    	 var v_height=1000;
 	    	 var v_left=20;
 	    	 var v_top=50;
 	    	 g_widht=vwid;
 	    	 g_height=vhth;
 	    	 g_lookupID='popupID';
 	    	 popupMessage('popUpDiv_popupID',v_width,v_height,v_left,v_top);
 	    	  
 	    	 if(document.getElementById('lookupfrm')!=null)
 	    	 {
 	    	   return;
 	    	 }
 	    	
 	    	var newdiv = document.getElementById('popUpDiv_popupID');
 		
 		    var ss="";
 		
 		    ss=ss+"<table>";
 		    ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
 			ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
 			
 			ss=ss+"<span align='right'>";
 			ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
 			ss=ss+"</span>";
 			ss=ss+"</div>";// new add
 			ss=ss+"</td></tr>";
 			ss=ss+"<tr><td>";
 		    
 		    ss=ss+"<div style='overflow:auto'>";
 			ss=ss+"<iframe src=\""+contextPath+"/jsp/chlp/transaction/incentiveGeneration/shoreWagesCheckList.jsp?fromDt="+fromDt+"&toDt="+toDt+"&reportFile="+reportFile+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
 			ss=ss+"</div>";
 			ss=ss+"</td></tr>";
 		    ss=ss+"</table>";
 		    
 			newdiv.innerHTML = ss;
 		    document.body.appendChild(newdiv);
	
	<% } %>		
		
	}


</script>
</html>