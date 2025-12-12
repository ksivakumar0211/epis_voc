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
	width: 39px;
	height: 39px;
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
	<s:form action="ContainerDemandNoteAction" method="POST">

		<s:hidden name="task" value="process" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.bill_date" />
		<s:hidden name="bean.year" />
		<s:hidden name="bean.month" />
		<s:hidden name="bean.process_for" />
		<s:hidden name="bean.availability_of_agent" />
		<s:hidden name="bean.totalNoOfCont" />
		
		<table>
		<tr>
		<td><g:Fieldlabel text="Bill Date" />
		</td>
		<td width="350">
		<s:fielderror fieldName="bean.bill_date_s" />
		<s:textfield name="bean.bill_date_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
<%-- 		<td><g:Fieldlabel text="Availability Of Agent" /> --%>
<%-- 		<td><s:select name="bean.availability_of_agent" label="Year"  --%>
<!-- 				list="availabilityOfAgentDesc" listKey="key" listValue="value" headerKey="N" disabled="true" /> -->
<!-- 		</td> -->
		</tr>
		</table>
		<table>
		<tr>
		<td colspan="3"><g:Fieldlabel text="Start Date:" /></td>
		
<%-- 		<td><g:Fieldlabel text="Year" isRequired="true" /> --%>
		<td><s:select name="bean.year" label="Year" 
				list="yearDesc" listKey="key" listValue="value" headerKey="N" disabled="true" />
		</td>
		
<%-- 		<td><g:Fieldlabel text="Month" /> --%>

		<td><s:select name="bean.month" label="Month" 
				list="monthDesc" listKey="key" listValue="value" headerKey="01" disabled="true" />
		</td>
		
<%-- 		<td><g:Fieldlabel text="Process For" /> </td> --%>

		<td><s:select name="bean.process_for" label="Process For" 
				list="processForDesc" listKey="key" listValue="value" headerKey="1" disabled="true" />
		</td>
		</tr>
		</table>
		<table width="100%">
			<tr>
				<td colspan="4" align="center">
				<g:SubmitButton classStyle="button_example" buttonId="containerOperations.transaction.demandNote.process" buttonLabel="Process" /></td>
			</tr>

		</table>
		<br>
	<div class="blanket" id="blanket_busyIcon"  style="display:none;overflow:none"></div>
	<div class="popUpDiv" id="popUpDiv_busyIcon" style="display:none;overflow:none"></div>
	</s:form>
	<g:Grid tableLabel="Container List for error in data"
		fieldNames="chit_no,container_no,agNm,in_date_s,out_date_s"
		columnNames="Chit No,Container No,Agent,In Date,Out Date"
		columnLengths="10,10,10,10,10"
		hyperLinkdField="NA" 
		primaryKeys="NA"
		actionName="NA" 
		task="NA"
		gridID="cont_grid"
		tableHeightInPx="300"
		/>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
<script type="text/javascript">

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
	
	 var pdiv=document.createElement("div");
	 pdiv.setAttribute("id", "progress");
	 pdiv.style.position = "absolute";



	 var n="<p align=\"center\"><font color=\"blue\" size=\"2\">Processing..<br>Please&nbspWait..</font>";
	 
	 var newdiv = document.getElementById('popUpDiv_busyIcon');
	 var ss="";
	 
	 
	 ss=ss+"<table  width=\"50\"><tr><td>";
	 ss="<div id=\"ajaxloader3\"></div>";
	 ss=ss+"<tr><td>";
	 //ss = ss + "Processing , " +"<br>";
	 //ss = ss+ "Please Wait" ;
	 //ss=ss+"</br></br></b></td></tr>";
	 ss=ss+"</td></tr></table>";
	 newdiv.innerHTML = ss;
	 
	 pdiv.innerHTML = n;
	 newdiv.appendChild(pdiv);
	 document.body.appendChild(newdiv);
	 
	 
 	 document.getElementById("ajaxloader3").style.display =  "block";


   
}

$( "#_submitButton" ).click(function() {
	showBusySymbol();
	
	
});

</script>
</html>