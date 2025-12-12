<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Bill Printing</title>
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
   
   
   <s:form  id="BillGenActionForm" action="BillPrintBatchModeAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	
	<!-- <div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;"> -->
	<div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%">
	 <table width="100%">
	 <!-- Page Modification done by Prosenjit on 01.03.2013,as instructed by Subhabrata da. -->
	    	 <tr>
	    	     <td><g:Fieldlabel text="Charges Type to Report" isRequired="true" /></td>
		         <td>
		            <ul class="errorMessage" id="rptTyp" style="display:none;">
	                   <li><span>Charges Type to Report is required.</span></li>
	       		    </ul>
	    	      
		            <s:hidden name="report_type_mandatory" />
		            
		            <!-- below hidden fields are added on 29.05.2014, for batch mode Submission -->
		            <%-- <s:hidden name="bill_no_ary" />
		            <s:hidden name="bill_date_ary" />
		            <s:hidden name="sub_report_id_ary" />
		            <s:hidden name="ves_no_ary" />
		            <s:hidden name="agent_cd_ary" />
		            <s:hidden name="record_cnt" /> --%>
		            
		            
		            <s:fielderror fieldName="bean.report_type" /> 
		            <s:hidden name="bean.report_type" id="rptId"/>
		            <s:textfield name="bean.report_type_nm" size="35" tabindex="1"
		            	onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
			        
			        <g:Lookup lookupID="lookUp_Report_Type"
								fieldNames="bill_type,type_cd"
								columnNames="Charges Type to Report"
								textFieldNames="bean.report_type_nm,bean.report_type"
								actionName="BillPrintBatchModeAction.action" task="lookUpReportType"
								lookupTitle="Charges Type to Report" 
								height="300" 
								width="350" />
			    </td>
			    
			    <%-- <td  width="100"><g:Fieldlabel text="Type Code"  /></td>
		        <td  width="200">
		            <s:fielderror fieldName="bean.report_type" /> 
		            <s:textfield name="bean.report_type" size="10"  readonly="true" cssClass="readOnlyTextBox"/> 
			    </td> --%>
	    	</tr>
	    	
	    	<tr>
			     <td  width="150">
			     	<div id='magicDiv_billReportType_div_P1' style='display:none'>			     	
			     	<g:Fieldlabel text="Vessel Number"  isRequired="false" />
			     	</div>
			     	
			     	<div id='magicDiv_billReportType_div_V1' style='display:none'>			     	
			     	<g:Fieldlabel text="Vessel Number"  isRequired="true" />
			     	</div>
			     </td>
			     
		         <td  width="300">
		         	<ul class="errorMessage" id="vesNo" style="display:none;">
	                    <li><span>Vessel Number is required.</span></li>
	       		    </ul>
		         	<s:fielderror fieldName="bean.vessel_no" />
		         	
		         	<div id='magicDiv_billReportType_div_P2' style='display:none'>
		            <s:textfield name="bean.vessel_no_y" id="bean.vessel_no_y" size="25" tabindex="2" />	<!-- onblur="vesNum()"-->
		            </div>
		            
		            <div id='magicDiv_billReportType_div_V2' style='display:none'> 
		            <s:textfield name="bean.vessel_no_x" id="bean.vessel_no_x" size="25" tabindex="2" /> <!-- onblur="vesNum()"-->            
		            </div>		            
		            
		            <s:hidden name="bean.vessel_no" />
		            <s:hidden name="bean.bill_no" />
		            <s:hidden name="bean.bill_date_s" />
			        <s:hidden name="bean.agent_customer_name_desc" />
			           
				        <g:Lookup lookupID="lookUp_Vessel_Other"
									fieldNames="vessel_no,vessel_name,bill_no,bill_date_s,agent_customer_name"
									columnNames="Vessel Number,Vessel Name,Bill No,Bill Date,Agent Name"
									textFieldNames="bean.vessel_no_y,bean.vessel_name,bean.bill_no,bean.bill_date_s,bean.agent_customer_name_desc"
									actionName="BillPrintBatchModeAction.action" 
									task="lookUpVessel"
									lookupTitle="Vessel" 
									paramFieldNames="Charges Type to Report"
									paramLists="bean.report_type"
									height="400" 
									width="775" />
						<br>
		              
		              <g:Lookup lookupID="lookUp_Vessel_VSL"
								fieldNames="vessel_no,vessel_name"
								columnNames="Vessel Number,Vessel Name"
								textFieldNames="bean.vessel_no_x,bean.vessel_name"
								actionName="BillPrintBatchModeAction.action" task="lookUpVessel"
								lookupTitle="Vessel" 
								paramFieldNames="Charges Type to Report"
								paramLists="bean.report_type"
								height="300" 
								width="400" />
					  
			    </td>
			    
			    <td  width="100">
			    	<div id='magicDiv_billReportType_div_P3' style='display:none'>			     	
			     	<g:Fieldlabel text="Vessel Name"  isRequired="false" />
			     	</div>
			     	
			     	<div id='magicDiv_billReportType_div_V3' style='display:none'>			     	
			     	<g:Fieldlabel text="Vessel Name"  isRequired="false" />
			     	</div>
			    </td>
			    
		        <td  width="200">
		        	<%-- <ul class="errorMessage" id="vesNm" style="display:none;">
	                    <li><span>Vessel Name is required.</span></li>
	       		    </ul> --%>
		        	
		            <s:fielderror fieldName="bean.vessel_name" /> 
		            <s:textfield name="bean.vessel_name" size="30"  readonly="true" cssClass="readOnlyTextBox"
		            	onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
			    </td>
	    	</tr>
	    	
	    	
	    	<tr>
		        <td ><g:Fieldlabel text="Agent" isRequired="false" /></td>
		        <td>
		           <%-- <ul class="errorMessage" id="agentCd" style="display:none;">
	                    <li><span>Agent is required.</span></li>
	       		   </ul> --%>
		           
		           <s:fielderror fieldName="bean.agent_customer_name" /> 
		           <%-- <s:hidden name="bean.selected_endorsement_no" /> --%>
		           <s:hidden name="bean.agent_customer_id" id="agntCustId" />
		           
			       <s:textfield name="bean.agent_customer_name" size="40" tabindex="3" 
			       		onMouseover="showTextToolTip(this.value, 150)" onMouseout="hideTextToolTip()" /> 
			       
			       <g:Lookup lookupID="lookUp_Agent"
								fieldNames="party_cd,agent_nm"
								columnNames="Agent Code,Agent Name"
								textFieldNames="bean.agent_customer_id,bean.agent_customer_name"
								actionName="BillPrintBatchModeAction.action" 
								task="lookUpAgent"
								lookupTitle="Agent" 
								paramFieldNames="Charges Type to Report"
								paramLists="bean.report_type"
								height="300" 
								width="500" />
			     </td>
			     
			     <%-- <%	request.getSession().setAttribute("PARAM3", document.getElementsByName("bean.agent_customer_id")[0].value); %> --%>
		     </tr>
		     
	    	
	    	<tr>
	    	    <td  width="100"><g:Fieldlabel text="From Date" /></td>
	    	    <td>  
	    	    	<ul class="errorMessage" id="frmDtVal" style="display:none;">
	                   <li><span>From Date is required if To Date is present.</span></li>
	       		    </ul>
	       		    
	    	      <s:textfield 	name="from_date_s" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
	    	      <input type=button class=calB tabindex="4"
	    	      	onclick="g_Calendar.show(event,'from_date_s',false,'dd-mm-yyyy')">
				</td>
				
				
	    	    <td  width="100"><g:Fieldlabel text="To Date" /></td>
	    	    <td> 
	    	    	<ul class="errorMessage" id="toDtVal" style="display:none;">
	                   <li><span>To Date is required if From Date is present.</span></li>
	       		   </ul> 
	    	      <ul class="errorMessage" id="frmDateValue" style="display:none;">
	                   <li><span>To Date should be greater than From Date.</span></li>
	       		  </ul>
	    	      
	    	      <s:textfield name="to_date_s" size="15" readonly="true" 	cssClass="readOnlyTextBox" />
				  <input type=button class=calB tabindex="5"
				    onclick="g_Calendar.show(event,'to_date_s',false,'dd-mm-yyyy')">
				</td>
	    	</tr>	 
	    	
	    	<tr>
				<td  width="100"><g:Fieldlabel text="Record Count" /></td>
				<td>
					<%-- <s:textfield name="record_count" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> --%>
					<input type="text" name="record_count"  size="9"  readonly="readonly" 
							style="background-color:lightgrey;color: red;font-weight:bold;text-align: right;" >
				</td>
			</tr>   	 
			 	
			</table>
	</div>
	
		<div style="width: 99%"  align="center" id="linkReport" >
	    	<!-- <a title="Click to Generate Bill" onclick="return confirmChieldLink('Do you want to Generate Bill?')" href="ReportGenerationAction.action?task=billGenerate2">Generate Bill</a> -->
	    	<font size="3"><a title="Click to Print Bill" onclick="return confirmChieldLink('Do you want to Print Bill?')" href="javascript:showDetailVsl()">Print Bill</a></font>
	    	<%-- <g:QuickLink linkAccessId="portOperation.transaction.calinf.add" 
	    					text="Generate Bill" 
	    					params="bean.agent_customer_id,bean.vessel_no,bean.report_type"
				     		task="billGenerate2" /> --%>	
	  	</div>
	  	<div style="width: 99%"  align="center" id="linkReport_Disabled" >
	    				<font size="3">Print Bill</font>
	  	</div>
	  	<!-- below div has been added on 22.07.2013 for Batch-mode Printing,as per logic of Madam in Tuticorin -->
	  	<div style="width: 99%"  align="center" id="linkReportForOthers" >
	  		<font size="3">
	  		<a title="Click to Print Bill in Batch Mode" onclick="return confirmChieldLink('Do you want to Print Bill in Batch Mode?')" href="javascript:showDetail()">Print Bill</a>
	  		</font>
	  	</div>
	  	<!-- End of addition div on 22.07.2013 -->
	<table width="99%">
	
	<tr>
	 <td align="center">
		<input type=button value="Retrieve Bills" tabindex="6" class="button_example" onclick="callAjax(this);">
	 </td>
	</tr>
	 
	</table>
	
	<!-- <div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:250px;background-color:#F0FFF0;"> C6D2EF -->
	<div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:270px; width:99%;background-color:#CFD7ED;">
	
		<h2>Bill Details</h2>
	
	</div>
		
   		<!-- <table width=100%>
			<tr>
				<td align=right>
					<input type=button value="Process Bill" onclick="selectedCheckBoxValue()">
				</td>
			</tr>
		</table> -->
   </s:form>
   <jsp:include page="/jsp/common/footer.jsp"  />
</body>
 <script type="text/javascript" language="javascript">
 
 function getDateStr(date_s){
		if(date_s!=''){
			var ary = date_s.split('-');
			var dt = new Date(ary[2]*1,(ary[1]*1)-1,ary[0]*1);
			return dt;
		}else return '';
	}
 
 
 $(document).ready(function(){$('#show_tbl_1356507827522').fixedHeaderTable({ altClass: 'odd',footer: true });});

 function  callAjax(param){
	
	 var agentId = document.getElementsByName('bean.agent_customer_id')[0].value; 
	 var vesselNo = '';
	 
	 var vesselNoX = document.getElementsByName("bean.vessel_no_x")[0].value;
	 
	 if(vesselNoX!='' ){
		 vesselNo = document.getElementsByName("bean.vessel_no_x")[0].value;
	 }
	 else {//if(document.getElementsByName('bean.vessel_no_y')[0].value!=null)
		 vesselNo = document.getElementsByName("bean.vessel_no_y")[0].value;
	 }
	
	 var reportType = document.getElementsByName('bean.report_type')[0].value;
	 var frmDate = document.getElementsByName('from_date_s')[0].value;
	 var toDate = document.getElementsByName('to_date_s')[0].value;
	
	var found=false;
	
	/*	if vessel charges select the Vessel No is mandatory 
	[below validation added on 19.03.2013,as instructed by Nirmalendu da].	*/
	
	if(reportType=='VSL' && vesselNo==''){
		document.getElementById('vesNo').style.display="block";
		//document.getElementById('vesNm').style.display="block";
		found=true;
		return false;
	}
	else{
		document.getElementById('vesNo').style.display = 'none';
		//document.getElementById('vesNm').style.display = 'none';
		//found=false;
	}
	
		if(reportType=='')
		{
			document.getElementById('rptTyp').style.display="block";
			found=true;
			return false;
		}else
		{
			document.getElementById('rptTyp').style.display = 'none';
		}
	
		/*//if(found){
			//return false;
		//}else return true; */
	
	if(frmDate != null && frmDate!=""){			
		if(toDate==""){
			document.getElementById('toDtVal').style.display = "block";
			document.getElementById('frmDtVal').style.display = 'none';
			document.getElementById('frmDateValue').style.display = 'none';
			found=true;
			return false;
		}
		else{
			document.getElementById('toDtVal').style.display = 'none';			
			//found=false;
		}
	}
	
	
	if(toDate != null && toDate != ""){
		if(frmDate==""){
			document.getElementById('frmDtVal').style.display = "block";
			document.getElementById('toDtVal').style.display = 'none';
			found=true;
			return false;
		}
		else{
			document.getElementById('frmDtVal').style.display = 'none';
			//found=false;
		}
	}
	if(frmDate ==""){
		if(toDate ==""){
			document.getElementById('frmDtVal').style.display = 'none';
			document.getElementById('toDtVal').style.display = 'none';
			document.getElementById('frmDateValue').style.display = 'none';
		}
	}
	
	var dfr = getDateStr(document.getElementsByName('from_date_s')[0].value);
	var dto = getDateStr(document.getElementsByName('to_date_s')[0].value);
	
	if(dfr>dto){
		document.getElementById('frmDateValue').style.display = "block";
		found=true;
		return false;
	}else{
		document.getElementById('frmDateValue').style.display = 'none';
	}
	
	
	  var sendData = { task: "ajaxCall", agent_code: agentId,vessel_no: vesselNo,report_type: reportType,from_date_s: frmDate,to_date_s: toDate };			
	  $.post("BillPrintBatchModeAction.action", sendData,
				function(data) {
		        	var ary = jQuery.parseJSON(data);
		        	
		        	document.getElementsByName('record_count')[0].value=ary[ary.length-1];//added 30.12.2013
		        	
					var html = "<input type=hidden name='endorse' value=''>" +
					"<table  width='100%' height='5' id='show_tbl' class='fancyTable' cellpadding='0' cellspacing='0'><thead><tr>"+
					"<th class='tableheader'>Bill No.</th>"+				//ary[i][0]
					"<th class='tableheader'>Bill Date</th>"+				//ary[i][1]
					"<th class='tableheader'>Vessel No.</th>"+				//ary[i][4]
					"<th class='tableheader'>Vessel Name</th>"+				//ary[i][5]
					"<th class='tableheader'>Agent Name</th>"+				//ary[i][7]
					"<th class='tableheader'>Total Billing Amount</th>"+	//ary[i][8]
					"<th class='tableheader'>Refund Amount</th>"+			//ary[i][9]
					"</tr></thead><tbody>";
				if(reportType != 'VSL'){
					
					document.getElementById("linkReport").style.display= 'none';
					document.getElementById("linkReport_Disabled").style.display= 'none';
					
					if(ary.length>1||ary[ary.length-1]!="0"){
						document.getElementById("linkReportForOthers").style.display= "block";
						document.getElementById("linkReport_Disabled").style.display= 'none';
					}
					else if(ary.length<=1||ary[ary.length-1]=="0"){
						document.getElementById("linkReport_Disabled").style.display= "block";
						document.getElementById("linkReportForOthers").style.display= 'none';
					}
					
					for(var i=0;i<ary.length-1;i++){
						html += "<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
						"<td class='tabledataTD'>"+ary[i][0]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][1]+"</td>"+
						"<td class='tabledataTD'>"+(ary[i][3]==null?"":ary[i][3])+"</td>"+
						"<td class='tabledataTD'>"+(ary[i][4]==null?"":ary[i][4])+"</td>"+
						"<td class='tabledataTD'>"+ary[i][6]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][7]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][8]+"</td>"+
						"</tr>";
					  }
					}
				else{
					document.getElementById("linkReportForOthers").style.display= 'none';
					
					if(ary.length>1){
						document.getElementById("linkReport").style.display= "block";
						document.getElementById("linkReport_Disabled").style.display= 'none';
					}
					else if(ary.length<=1){
						document.getElementById("linkReport_Disabled").style.display= "block";
						document.getElementById("linkReport").style.display= 'none';
					}
						for(var i=0;i<ary.length-1;i++){
							html += "<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
							"<td class='tabledataTD'>"+ary[i][0]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][1]+"</td>"+
						"<td class='tabledataTD'>"+(ary[i][3]==null?"":ary[i][3])+"</td>"+
						"<td class='tabledataTD'>"+(ary[i][4]==null?"":ary[i][4])+"</td>"+
						"<td class='tabledataTD'>"+ary[i][6]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][7]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][8]+"</td>"+
							"</tr>";
						  }
						}
					html += "</tbody></table>";

					$('#endorseTable').html(html);

					$('#show_tbl').fixedHeaderTable({ altClass: 'odd',footer: true });
		        	
				}
	 	);
	 
	 }

    function showDetail(){
    	 
    	 var agentId = document.getElementsByName('bean.agent_customer_id')[0].value; 
    	 var vesselNo = '';
    	 
    	 var vesselNoX = document.getElementsByName("bean.vessel_no_x")[0].value;
    	 
    	 if(vesselNoX!='' ){
    		 vesselNo = document.getElementsByName("bean.vessel_no_x")[0].value;
    	 }
    	 else {//if(document.getElementsByName('bean.vessel_no_y')[0].value!=null)
    		 vesselNo = document.getElementsByName("bean.vessel_no_y")[0].value;
    	 }
    	
    	 var reportType = document.getElementsByName('bean.report_type')[0].value;
    	 var frmDate = document.getElementsByName('from_date_s')[0].value;
    	 var toDate = document.getElementsByName('to_date_s')[0].value;
    	 
    	 var record = document.getElementsByName('record_count')[0].value;
    	
    	 
    	 var sendData = { task: "ajaxCall", agent_code: agentId,vessel_no: vesselNo,report_type: reportType,from_date_s: frmDate,to_date_s: toDate };			
   	  $.post("BillPrintBatchModeAction.action", sendData,
				function(data) {
		        	var ary = jQuery.parseJSON(data);
		        	
		        	var bill_ary = [];
		        	var billDt_ary = [];
		        	var subrpt_ary = [];
		        	var vesno_ary = [];
		        	var agntcd_ary = [];
		        	
		        	for(var i=0;i<ary.length-1;i++){
		        		bill_ary.push(ary[i][0]);
		        		billDt_ary.push(ary[i][1]);
		        		subrpt_ary.push(ary[i][2]);
		        		vesno_ary.push(ary[i][3]==null?' ':ary[i][3]);	//added on 13.11.2013.
		        		agntcd_ary.push(ary[i][5]);
		        		
		        		//location.href = "ReportGenerationAction.action?task=billGenerate&bill_no="+ary[i][0]+"&bill_date="+ary[i][1]+"&sub_report_id="+ary[i][2]+"&ves_no="+ary[i][3]+"&agent_cd="+ary[i][5];
		        	}
   		        	
   		  location.href = "BillPrintBatchModeAction.action?task=billGenerate&bill_no="+bill_ary+"&bill_date="+billDt_ary+"&sub_report_id="+subrpt_ary+"&ves_no="+vesno_ary+"&agent_cd="+agntcd_ary+"&record_cnt="+record;
			
   		  //kb
   		  //window.location.href="<%=request.getContextPath()%>/CH001Action.action?task=download&date="+ document.forms[0].elements['p_date'].value +"&shift="+ document.forms[0].elements['p_shift'].value;		
   		  // submit code added on 29.05.2014
   		  /* document.getElementsByName("bill_no_ary")[0].value = bill_ary;
   		  document.getElementsByName("bill_date_ary")[0].value = billDt_ary;
   		  document.getElementsByName("sub_report_id_ary")[0].value = subrpt_ary;
   		  document.getElementsByName("ves_no_ary")[0].value = vesno_ary;
   		  document.getElementsByName("agent_cd_ary")[0].value = agntcd_ary;
   		  document.getElementsByName("record_cnt")[0].value = bill_ary;
   		  
   		  document.forms[0].elements['task'].value = "billGenerate";
   		  document.forms[0].submit(); */
				}
	 	);
	 
	 }
     
		
     function showDetailVsl(){
    	 var agntCustId = document.getElementsByName('bean.agent_customer_id')[0].value; 
    	 var vslNumber = document.getElementsByName('bean.vessel_no')[0].value;
    	 var rptTyp = document.getElementsByName('bean.report_type')[0].value;
    	 
    	 location.href = "BillPrintBatchModeAction.action?task=billGenerateVsl&agent_customer_id="+agntCustId+"&vessel_no="+vslNumber+"&report_type="+rptTyp;
    	 
     }
     
     divFunction();
     function divFunction(){
    	 document.getElementById("linkReport").style.display= 'none';
    	 document.getElementById("linkReport_Disabled").style.display= 'none';
    	 document.getElementById("linkReportForOthers").style.display= 'none';
    	 
    	 document.getElementsByName('report_type_mandatory')[0].value = "P"; 		//initially vessel no is non-mandatory.
    	 
     }
     
     afterLookup("lookUp_Report_Type");
 	function afterLookup(lookupID)
 	{

 		if(lookupID=="lookUp_Report_Type" || lookupID=="lookup_bean.report_type_nm")
 		{
 			magicDiv("report_type_mandatory",false,"P","billReportType_div"); 		//initially vessel no is non-mandatory.	
 			
 			document.getElementsByName('bean.agent_customer_name')[0].value = '';
 			document.getElementsByName('bean.agent_customer_id')[0].value = '';
 			document.getElementsByName('bean.vessel_no')[0].value = '';
 			document.getElementsByName('bean.vessel_name')[0].value = '';
 			
 			var rpt =  document.getElementsByName('bean.report_type')[0].value;
 			
 			if(rpt=="VSL") {
 				document.getElementsByName('report_type_mandatory')[0].value = "V"; //if vessel chrges then mandatory.
 				magicDiv("report_type_mandatory",false,"V","billReportType_div"); //if vessel chrges then mandatory.

 				document.getElementById("b_lookUp_Vessel_Other").style.display= 'none';
 				document.getElementById("b_lookUp_Vessel_VSL").style.display= "inline-block";
 					
 			}
 			else{
 				document.getElementsByName('report_type_mandatory')[0].value = "P";
 				magicDiv("report_type_mandatory",false,"P","billReportType_div");
 				document.getElementById('vesNo').style.display = 'none';		//vessel no validation display none.
				
 				document.getElementById("b_lookUp_Vessel_VSL").style.display= 'none';
 				document.getElementById("b_lookUp_Vessel_Other").style.display= "inline-block";
 				
 			}
 			
 		}

 		if(lookupID=="lookUp_Vessel_Other" || lookupID=="lookup_bean.vessel_no_y")
 		{
 			document.getElementsByName("bean.vessel_no")[0].value=document.getElementsByName("bean.vessel_no_y")[0].value;
 		}
 		if(lookupID=="lookUp_Vessel_VSL" || lookupID=="lookup_bean.vessel_no_x")
 		{
 			document.getElementsByName("bean.vessel_no")[0].value=document.getElementsByName("bean.vessel_no_x")[0].value;
 		}
 		
 	}
 	
</script>

<script>
	$(document).ready(function(){
		
		setAutoComplete('BillPrintBatchModeAction.action','lookUpAutoReportType','bean.report_type_nm,bean.report_type',0, 'Charges Type to Report,300', null);
		setAutoComplete('BillPrintBatchModeAction.action','lookUpAutoVessel','bean.vessel_no_x,bean.vessel_name',0, 'Vessel Number,130,Vessel Name,200', 'bean.report_type');
		setAutoComplete('BillPrintBatchModeAction.action','lookUpAutoVessel','bean.vessel_no_y,bean.vessel_name,bean.bill_no,bean.bill_date_s,bean.agent_customer_name_desc',0, 'Vessel Number,130,Vessel Name,180,Bill No,120,Bill Date,200,Agent,200', 'bean.report_type');
		setAutoComplete('BillPrintBatchModeAction.action','lookUpAutoAgent','bean.agent_customer_name,bean.agent_customer_id',0, 'Agent Name,300,Agent Code,150', null);
		
		if(!focusRequiredField())document.forms[0].elements['bean.report_type_nm'].focus();
	});
		
</script>
</html>