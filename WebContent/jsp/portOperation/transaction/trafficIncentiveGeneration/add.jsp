<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@ page import="java.sql.*,java.util.*,model.util.ModelUtil,java.lang.*"%>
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
<style>
#off
{
	position: absolute;
	width: 0;
	height: 0;
}

#ajaxloader1, #ajaxloader2, #ajaxloader3, #ajaxloader4
{
	display: none;
	position: absolute;
	width: 70px;
	height:70px;
	left: 10%;
	top: 15%;
	margin: 0 0 0 -15px;
	border: 8px solid #000099;
	border-right-color: transparent;
	border-radius: 50%;
	box-shadow: 0 0 25px 2px #3366FF;
	-webkit-animation: spin 1s linear infinite;
	-moz-animation: spin 1s linear infinite;
	-ms-animation: spin 1s linear infinite;
	-o-animation: spin 1s linear infinite;
	animation: spin 1s linear infinite;
/*  	background-color: #3366FF;  */
	
}

#ajaxloader2
{
	border-right: 0 none;
}

#ajaxloader3
{
	border-left-color: transparent;
}

#ajaxloader4
{
	border-bottom-color: transparent;
}

#ajaxloader3::after, #ajaxloader4::after
{
/* 	display: block; */
	content: " ";
	width: 9px;
	height: 9px;
/* 	border: 6px solid #fff; */
	margin: 4px;
	border-radius: 50%;
}

#ajaxloader3::after
{
	border-left-color: transparent;
	border-right-color: transparent;
}

#ajaxloader4::after
{
	width: 13px;
	height: 13px;
	margin: 1px;
	border-width: 8px;
	border-top-color: transparent;
	border-left-color: transparent;
}

@-webkit-keyframes spin
{
	from { -webkit-transform: rotate(0deg); opacity: 0.4; }
	50%  { -webkit-transform: rotate(180deg); opacity: 1; }
	to   { -webkit-transform: rotate(360deg); opacity: 0.4; }
}

@-moz-keyframes spin
{
	from { -moz-transform: rotate(0deg); opacity: 0.4; }
	50%  { -moz-transform: rotate(180deg); opacity: 1; }
	to   { -moz-transform: rotate(360deg); opacity: 0.4; }
}

@-ms-keyframes spin
{
	from { -ms-transform: rotate(0deg); opacity: 0.4; }
	50%  { -ms-transform: rotate(180deg); opacity: 1; }
	to   { -ms-transform: rotate(360deg); opacity: 0.4; }
}

@-o-keyframes spin
{
	from { -o-transform: rotate(0deg); opacity: 0.4; }
	50%  { -o-transform: rotate(180deg); opacity: 1; }
	to   { -o-transform: rotate(360deg); opacity: 0.4; }
}

@keyframes spin
{
	from { transform: rotate(0deg); opacity: 0.2; }
	50%  { transform: rotate(180deg); opacity: 1; }
	to   { transform: rotate(360deg); opacity: 0.2; }
}
</style>
	<s:form action="TrafficIncentiveGenerationAction" method="POST">
		<s:hidden name="task" value="generateIncentive" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<table width=100%>		
		
		<!-- Commented by Ananya on 25.11.2015 as per Solman ticket number is 8000001418 starts  -->
			<%-- <tr>
				<td><g:Fieldlabel text="Month" /></td>
				<td>
					<s:select name="bean.month" label="Month" 
								list="monthDesc" listKey="key" listValue="value" headerKey="01" />
				</td>
				<td><g:Fieldlabel text="Year" isRequired="true" /></td>
				<td>
					<s:select name="bean.year" label="Year" 
								list="yearDesc" listKey="key" listValue="value" headerKey="N" />
				</td>
			</tr> --%>
			<!-- Commented by Ananya on 25.11.2015 as per Solman ticket number is 8000001418 ends -->
			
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
		<table width="10%" align="center">
			<tr>
				<td>
					<g:SubmitButton buttonId="portOperation.transaction.trafficIncentiveGeneration.generateIncentive" buttonLabel="Generate Incentive" />
				</td>
			
				<td>
					<input type="button" onclick="generateReport();" value="Download Report"/>
				</td>
			</tr>
		</table>
		
		
		<g:Grid tableLabel="Incentive Details:"
				fieldNames="transaction_date_s,process_date_s,shift_desc,location_desc,emp_no,designation_desc,cargo_desc,qty,operation_type_desc,gang_no,datum,slab1,slab2,slab3,incentive_amount,total_amount"
				columnNames="Transaction Date,Process Date,Shift,Location,Employee,Designation,Cargo,Quantity,Operation,Gang No,Datum,Slab&nbsp;1&nbsp;,Slab&nbsp;2&nbsp;,Slab&nbsp;3&nbsp;,Incentive Amount,Total Amount"
				columnLengths="10,10,10,10,10,10,10,10,6,6,6,10,10,10,10,10"
				hyperLinkdField="NA" 
				primaryKeys="NA"
				actionName="NA" 
				task="NA" 
				tableHeightInPx="270"
				gridID="INCENTIVE_GRID"
		/>
		
		<table width="50" align="center">
			<tr>
				<td align="center">
					<g:MultiEntryButton task="confirm" 
		 							    buttonId="portOperation.transaction.trafficIncentiveGeneration.confirm" 
		 							    buttonLabel="Send To SAP" 
		 							    gridID="INCENTIVE_GRID"
		 			/>
				</td>
				<td>&nbsp;&nbsp;</td>
				<td align="center">
					<g:MultiEntryButton task="reject" 
		 							    buttonId="portOperation.transaction.trafficIncentiveGeneration.reject" 
		 							    buttonLabel="Reject" 
		 							    gridID="INCENTIVE_GRID"
		 			/>
				</td>
			</tr>
		</table>
		<div class="blanket" id="blanket_busyIcon"  style="display:none;overflow:none"></div>
		<div class="popUpDiv" id="popUpDiv_busyIcon" style="display:none;overflow:none"></div>
		<div class="progressDiv" id="popUpDiv_progressDiv" style="display:none;overflow:none"></div>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
function generateReport()
{
	<%
		if(request.getAttribute("INCENTIVE_GENERATED") != null && request.getAttribute("INCENTIVE_GENERATED").toString().equals("false"))
		{
	%>
			alert("Please Generate Incentive First");
	<%
		}else{
	%>
	
	
		var report_action_path = "/birtweb/frameset"; 
		action = report_action_path;
		param = "__format,pdf,__asattachment,true,__report,epis_voc/reports/portOperation/PO133_TrafficIncentive/PO133_TrafficIncentive.rptdesign";
		var params = new Array();
		if(param!=null)params =  param.split(",");
		
		
		var f = document.createElement("form");
		 f.setAttribute('method',"get");
		 f.setAttribute('action',action);
		 for(var i=0;i<params.length;i+=2){
			 inp = document.createElement("input");
			 inp.setAttribute('type',"hidden");
			 inp.setAttribute('name',params[i]);
			 inp.setAttribute('value',params[i+1]);
			 f.appendChild(inp);
		 }
		 document.getElementsByTagName('body')[0].appendChild(f);
		 f.submit();
		 document.getElementsByTagName('body')[0].removeChild(f);	
	 
	<%	} %>
}



function showBusySymbol()
{
	
	 var vwid=950;	
	 var vhth=500;
	 var frame = parent.document.getElementById('bodyFrm');
	//alert(frame.scrollHeight);
	 var v_width=1000;
	 var v_height=1000;
	 var v_left=480;
	 var v_top=170;
	 g_widht=vwid;
	 g_height=vhth;
	 g_lookupID='busyIcon';
	
	 popupMessage('popUpDiv_busyIcon',v_width,v_height,v_left,v_top);
	 var statusPercent = "0";
	 
		
	 
// 	 $.ajax(
// 			{
//          	type:'POST',
//           	url: 'epis_voc/TrafficIncentiveGenerationAction.action?task=returnPercentage',
//       		success: function(data){

//     	  $("#popUpDiv_busyIcon").html(data);
//      } 
//        });       
	 var pdiv=document.createElement("div");
	 pdiv.setAttribute("id", "progress");
	 pdiv.style.position = "absolute";
	
	 
	
	 
	 var newdiv = document.getElementById('popUpDiv_busyIcon');
	 var ss="";
	 
	 
	 ss=ss+"<table  width=\"50\"><tr><td>";
	 ss="<div style=\"display:block;\" id=\"ajaxloader3\"></div>";
	 ss=ss+"<tr><td>";
	 
	 ss=ss+"</td></tr>";
	 ss=ss+"</td></tr></table>";
	 newdiv.innerHTML = ss;
	 
	 newdiv.appendChild(pdiv);
	 document.body.appendChild(newdiv);
	 
	 
 //	 document.getElementById("ajaxloader3").style.display =  "block";


   
}

// function ajaxCallReturn(data)
// {
// 	 var newdiv = document.getElementById('popUpDiv_busyIcon');
	 	
// 	 var ss="";
	 
// 	 alert();
	 
	
// 	 newdiv.innerHTML = ss;
	 
// 	 document.body.appendChild(newdiv);
// }



function getProgressData()
{
	$.ajax
	(
		{
	         type:'POST',
	         url: 'epis_voc/TrafficIncentiveGenerationAction.action?task=returnPercentage',
	         crossDomain: true,
	         success: function(data)
	      	 {
	         	$("#progress").html(data);
	         },
	         error: function () 
	         {
	         	console.log(path, arguments);
	         }
	    }
	); 
	
}
$( "#_submitButton" ).click(function() {
	
	showBusySymbol();
	//setInterval(function(){getProgressData();},1000);
	
});
</script>

</html>