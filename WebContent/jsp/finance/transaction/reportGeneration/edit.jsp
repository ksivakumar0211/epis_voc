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
   
   
   <s:form  id="BillGenActionForm" action="ReportGenerationAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="bill_dt" id="bill_dt" value=""/>
	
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
		            
		            <s:fielderror fieldName="bean.report_type" /> 
		            <s:hidden name="bean.report_type" id="rptId"/>
		            <s:textfield name="bean.report_type_nm" size="35" tabindex="1"
		            	onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
			        
			        <g:Lookup lookupID="lookUp_Report_Type"
								fieldNames="bill_type,type_cd"
								columnNames="Charges Type to Report"
								textFieldNames="bean.report_type_nm,bean.report_type"
								actionName="ReportGenerationAction.action" task="lookUpReportType"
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
									actionName="ReportGenerationAction.action" 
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
								actionName="ReportGenerationAction.action" task="lookUpVessel"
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
		           <s:hidden name="bean.selected_endorsement_no" />
		           <s:hidden name="bean.agent_customer_id" id="agntCustId" />
		           
			       <s:textfield name="bean.agent_customer_name" size="40" tabindex="3" 
			       		onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
			       
			       <g:Lookup lookupID="lookUp_Agent"
								fieldNames="party_cd,agent_nm"
								columnNames="Agent Code,Agent Name"
								textFieldNames="bean.agent_customer_id,bean.agent_customer_name"
								actionName="ReportGenerationAction.action" 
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
	  
	<table width="99%">
	
	<tr>
	 <td align="center">
		<input type=button value="Retrieve Bills" tabindex="6" class="button_example" onclick="callAjax(this);">
	 </td>
	</tr>
	 
	</table>
	
	<!-- <div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:250px;background-color:#F0FFF0;"> C6D2EF -->
	<div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:250px; width:99%;background-color:#CFD7ED;">
	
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
		 //alert("for vsl= "+document.getElementsByName("bean.vessel_no_x")[0].value);
		 vesselNo = document.getElementsByName("bean.vessel_no_x")[0].value;
	 }
	 else {//if(document.getElementsByName('bean.vessel_no_y')[0].value!=null)
		 //alert("for other= "+document.getElementsByName("bean.vessel_no_y")[0].value);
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
	/////below block is commented on 08-10-2013 by prosenjit.
	/* if(frmDate != "" ){
		if(toDate != ""){
			if(frmDate > toDate){
				document.getElementById('frmDateValue').style.display = "block";
				found=true;
				return false;
			}
			else
			{
				document.getElementById('frmDateValue').style.display = 'none';
				//found=false;
			}
		}
	} */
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
	  $.post("ReportGenerationAction.action", sendData,
			  
			function(data) {
	        	var ary = jQuery.parseJSON(data);
	        	//var len = ary.length; alert("Array length= "+len);
				var html = "<input type=hidden name='endorse' value=''>" +
				"<table  width='100%' height='5' id='show_tbl' class='fancyTable' cellpadding='0' cellspacing='0'><thead><tr>"+
				"<th class='tableheader'>Bill No.</th>"+
				"<th class='tableheader'>Bill Date</th>"+	
				"<th class='tableheader'>Vessel No.</th>"+	
				"<th class='tableheader'>Vessel Name</th>"+
				"<th class='tableheader'>Agent Name</th>"+	
				"<th class='tableheader'>Total Billing Amount</th>"+
				"<th class='tableheader'>Refund Amount</th>"+
				"<th class='tableheader'>Report Link</th>"+				
				"</tr></thead><tbody>";
			if(reportType != 'VSL'){
				document.getElementById("linkReport").style.display= 'none';
				document.getElementById("linkReport_Disabled").style.display= 'none';
				
				for(var i=0;i<ary.length;i++){
					html += "<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
					"<td class='tabledataTD'>"+ary[i][0]+"</td>"+
					"<td class='tabledataTD'>"+ary[i][1]+"</td>"+
					"<td class='tabledataTD'>"+(ary[i][3]==null?"":ary[i][3])+"</td>"+
					"<td class='tabledataTD'>"+(ary[i][4]==null?"":ary[i][4])+"</td>"+
					"<td class='tabledataTD'>"+ary[i][6]+"</td>"+
					"<td class='tabledataTD'>"+ary[i][7]+"</td>"+
					"<td class='tabledataTD'>"+ary[i][8]+"</td>"+
					"<td class='tabledataTD'><a title=\"Click to Print Bill\"  onclick=\"return confirmChieldLink('Do you want to Print Bill?')\" href=\"javascript:showDetail('"+ary[i][0]+"','"+ary[i][1]+"','"+ary[i][2]+"','"+ary[i][3]+"','"+ary[i][5]+"')\">Print Bill</a></td>"+
					"</tr>";
				  }
				}
			else{
				document.getElementById("bill_dt").value= ary[0][1];
				if(ary.length>0){
					document.getElementById("linkReport").style.display= "block";
					document.getElementById("linkReport_Disabled").style.display= 'none';
				}
				else if(ary.length<=0){
					document.getElementById("linkReport_Disabled").style.display= "block";
					document.getElementById("linkReport").style.display= 'none';
				}
					for(var i=0;i<ary.length;i++){
						html += "<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
						"<td class='tabledataTD'>"+ary[i][0]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][1]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][4]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][5]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][7]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][8]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][9]+"</td>"+
						"<td class='tabledataTD'>Print Bill</td>"+
						"</tr>";
					  }
					}
				html += "</tbody></table>";

				$('#endorseTable').html(html);

				$('#show_tbl').fixedHeaderTable({ altClass: 'odd',footer: true });
				
			}
	 	);
	 
	 }

     function showDetail(bill,billDt,sub_rpt,vesNo,agentCd){
		 
    	 /* alert("Bill ----> "+bill);*/
    	 //18.07.2013
    	location.href = "ReportGenerationAction.action?task=billGenerate&bill_no="+bill+"&bill_date="+billDt+"&sub_report_id="+sub_rpt+"&ves_no="+vesNo+"&agent_cd="+agentCd;
    	
     }
		
     function showDetailVsl(){
    	 var agntCustId = document.getElementsByName('bean.agent_customer_id')[0].value; 
    	 var vslNumber = document.getElementsByName('bean.vessel_no')[0].value;
    	 var rptTyp = document.getElementsByName('bean.report_type')[0].value;
    	 var bill_dt = document.getElementById("bill_dt").value;
    	 alert(bill_dt);
    	 location.href = "ReportGenerationAction.action?task=billGenerateVsl&agent_customer_id="+agntCustId+"&vessel_no="+vslNumber+"&report_type="+rptTyp+"&bill_dt="+bill_dt;
    	 
     }
     
     divFunction();
     function divFunction(){
    	 document.getElementById("linkReport").style.display= 'none';
    	 document.getElementById("linkReport_Disabled").style.display= 'none';
    	 document.getElementsByName('report_type_mandatory')[0].value = "P"; 		//initially vessel no is non-mandatory.
    	 
    	 //document.getElementById("lookUp_Vessel_1").style.display= 'none';
    	 //document.getElementById("lookUp_Vessel_2").style.display= 'inline-block';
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
 				/////document.getElementById("bean.vessel_no_y").style.display= 'none';
 				/////document.getElementById("bean.vessel_no_x").style.display= "inline-block";
 					
 			}
 			else{
 				document.getElementsByName('report_type_mandatory')[0].value = "P";
 				magicDiv("report_type_mandatory",false,"P","billReportType_div");
 				document.getElementById('vesNo').style.display = 'none';		//vessel no validation display none.
				
 				document.getElementById("b_lookUp_Vessel_VSL").style.display= 'none';
 				document.getElementById("b_lookUp_Vessel_Other").style.display= "inline-block";
 				/////document.getElementById("bean.vessel_no_x").style.display= 'none';
 				/////document.getElementById("bean.vessel_no_y").style.display= "inline-block";
 				//document.getElementById('vesNm').style.display = 'none';
 				//var man = document.getElementsByName('report_type_mandatory')[0].value;
 				
 			}
 			
 			/* if(rpt=="VSL")
 				magicDiv("report_type_mandatory",false,"V","billReportType_div"); //if vessel chrges then mandatory.
 			else
 				magicDiv("report_type_mandatory",false,"P","billReportType_div"); */
 			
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
 	/*function vesNum(){
		if(document.getElementById("bean.vessel_no_y").value!=null){
			alert(1);
			document.getElementsByName("bean.vessel_no")[0].value=document.getElementById("bean.vessel_no_y").value;
		}else if(document.getElementById("bean.vessel_no_x").value!=null){
			alert(2);
			document.getElementsByName("bean.vessel_no")[0].value=document.getElementById("bean.vessel_no_x").value;
		} 
		alert(1);
		alert(document.getElementsByName("bean.vessel_no_x")[0].value);
 	}*/
</script>

<script>
	$(document).ready(function(){
		
		//var rpt =  document.getElementById('rptId').value;//28.06.2013
		//alert("tttt"+rpt);
		setAutoComplete('ReportGenerationAction.action','lookUpAutoReportType','bean.report_type_nm,bean.report_type',0, 'Charges Type to Report,300', null);
		
		//setAutoComplete('ReportGenerationAction.action','lookUpAutoVesselForVSL','bean.vessel_no_x,bean.vessel_name',0, 'Vessel Number,130,Vessel Name,200', 'bean.report_type');
		setAutoComplete('ReportGenerationAction.action','lookUpAutoVessel','bean.vessel_no_x,bean.vessel_name',0, 'Vessel Number,130,Vessel Name,200', 'bean.report_type');
		setAutoComplete('ReportGenerationAction.action','lookUpAutoVessel','bean.vessel_no_y,bean.vessel_name,bean.bill_no,bean.bill_date_s,bean.agent_customer_name_desc',0, 'Vessel Number,130,Vessel Name,180,Bill No,120,Bill Date,200,Agent,200', 'bean.report_type');

		setAutoComplete('ReportGenerationAction.action','lookUpAutoAgent','bean.agent_customer_name,bean.agent_customer_id',0, 'Agent Name,275,Agent Code,150', null);
		
		if(!focusRequiredField())document.forms[0].elements['bean.report_type_nm'].focus();
	});
		
</script>
</html>