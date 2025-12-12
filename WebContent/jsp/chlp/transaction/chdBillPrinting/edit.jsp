<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Bill Generation</title>
</head>
<body>
   <jsp:include page="/jsp/common/header.jsp" />
   
   <s:form  id="BillGenActionForm" action="CHDBillPrintAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	
	<!-- <div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;"> -->
	<div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%">
	 <table width="100%">
	    	
<!-- 	    	 <tr> -->
<%-- 	    	     <td><g:Fieldlabel text="Report Type" isRequired="true" /></td> --%>
<!-- 		         <td> -->
<!-- 		            <ul class="errorMessage" id="rptTyp" style="display:none;"> -->
<%-- 	                   <li><span>Report Type is required.</span></li> --%>
<!-- 	       		    </ul> -->
	    	      
		            <s:hidden name="report_type_mandatory" />
		            
<%-- 		            <s:fielderror fieldName="bean.report_type" />  --%>
		            <s:hidden name="bean.report_type" value="CHD"/>
<%-- 		            <s:textfield name="bean.report_type_nm" size="25"  readonly="true" cssClass="readOnlyTextBox"/>  --%>
<%-- 			        <g:Lookup lookupID="lookUp_Report_Type" --%>
<!-- 								fieldNames="bill_type,type_cd" -->
<!-- 								columnNames="Report Type" -->
<!-- 								textFieldNames="bean.report_type_nm,bean.report_type" -->
<!-- 								actionName="CHDBillPrintAction.action" task="lookUpReportType" -->
<!-- 								lookupTitle="Report Type"  -->
<!-- 								height="300"  -->
<!-- 								width="300" /> -->
<!-- 			    </td> -->
<!-- 	    	</tr> -->
	    	
	    	<tr>
		        <td ><g:Fieldlabel text="Agent" isRequired="true" /></td>
		        <td>
		           <ul class="errorMessage" id="agentCd" style="display:none;">
	                    <li><span>Agent is required.</span></li>
	       		   </ul>
		           		           
		           <s:hidden name="bean.selected_endorsement_no" />
		           <s:hidden name="bean.agent_customer_id" id="agntCustId" />
		           <s:fielderror fieldName="bean.agent_customer_name" /> 
			       <s:textfield name="bean.agent_customer_name" size="40"  readonly="true" cssClass="readOnlyTextBox"/> 
			       <g:Lookup lookupID="lookUp_Agent"
								fieldNames="party_cd,agent_nm"
								columnNames="Agent Code,Agent Name"
								textFieldNames="bean.agent_customer_id,bean.agent_customer_name"
								actionName="CHDBillPrintAction.action" task="lookUpAgent"
								lookupTitle="Agent" 
								paramFieldNames="Report Type"
								paramLists="bean.report_type"
								height="300" 
								width="500" />
			     </td>
			     
			     <%-- <%	request.getSession().setAttribute("PARAM3", document.getElementsByName("bean.agent_customer_id")[0].value); %> --%>
		     </tr>
		     <tr>
			     <td  width="150">
			     	<div id='magicDiv_billReportType_div_P1' style='display:none'>			     	
			     	<g:Fieldlabel text="Vessel Number" />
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
		            <s:textfield name="bean.vessel_no" size="25"  readonly="true" cssClass="readOnlyTextBox"/> 
			        <g:Lookup lookupID="lookUpVessel"
								fieldNames="vessel_no,vessel_name"
								columnNames="Vessel Number,Vessel Name"
								textFieldNames="bean.vessel_no,bean.vessel_name"
								actionName="CHDBillPrintAction.action" task="lookUpVessel"
								lookupTitle="Vessel" 
								paramFieldNames="Report Type"
								paramLists="bean.report_type"
								height="300" 
								width="400" />
			    </td>
			    
			    <td  width="100"><g:Fieldlabel text="Vessel Name"  /></td>
		        <td  width="200">
		            <s:fielderror fieldName="bean.vessel_name" /> 
		            <s:textfield name="bean.vessel_name" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
			    </td>
	    	</tr>
	    	
	    	
	    	<tr>
	    	    <td  width="100"><g:Fieldlabel text="From Date" /></td>
	    	    <td>  
	    	    	<ul class="errorMessage" id="frmDtVal" style="display:none;">
	                   <li><span>From Date is required if To Date is present.</span></li>
	       		    </ul>
	       		    
	    	      <s:textfield 	name="from_date_s" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
	    	      <input type=button class=calB onclick="g_Calendar.show(event,'from_date_s',false,'dd-mm-yyyy')">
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
				  <input type=button class=calB onclick="g_Calendar.show(event,'to_date_s',false,'dd-mm-yyyy')">
				</td>
	    	</tr>	    	  	
			</table>
	</div>
	
		<div style="width: 99%"  align="center" id="linkReport" >
	    	<!-- <a title="Click to Generate Bill" onclick="return confirmChieldLink('Do you want to Generate Bill?')" href="CHDBillPrintAction.action?task=billGenerate2">Generate Bill</a> -->
	    	<font size="3"><a title="Click to Generate Bill" onclick="return confirmChieldLink('Do you want to Generate Bill?')" href="javascript:showDetailVsl()">Generate Bill</a></font>
	    	<%-- <g:QuickLink linkAccessId="portOperation.transaction.calinf.add" 
	    					text="Generate Bill" 
	    					params="bean.agent_customer_id,bean.vessel_no,bean.report_type"
				     		task="billGenerate2" /> --%>	
	  	</div>
	  	<div style="width: 99%"  align="center" id="linkReport_Disabled" >
	    				<font size="3">Generate Bill</font>
	  	</div>
	  
	<table width="99%">
	  <tr>
	  <td align="right">
			<input type=button value="Retrieve Bills" onclick="callAjax(this);">
	 </td>
	 </tr> 
	</table>
	
	<!-- <div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:250px;background-color:#F0FFF0;"> C6D2EF -->
	<div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:150px; width:99%;background-color:#CFD7ED;">
	
		<h2>Bill Details</h2>
	
	</div>
		
		
	<%-- <div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;">
	<table  width="90%">
	  <tr>
	     <td><s:hidden name="transaction_no" /> </td>
	     <td><s:hidden name="endorsement_no" /> </td>
	  </tr>
	  <tr>
	     <td><g:Fieldlabel text="Assessed Amount"/></td>
	     <td><s:textfield name="assess_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel text="Actual Amount"/></td>
	     <td><s:textfield name="endorsement_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <tr>
	     <td><g:Fieldlabel text="Assessed ST Amount"/></td>
	     <td><s:textfield name="assess_st_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel text="Actual ST Amount"/></td>
	     <td><s:textfield name="endorsement_st_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <tr>
	     <td><g:Fieldlabel text="Assessed Education Cess "/></td>
	     <td><s:textfield name="assess_ec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel text="Actual Education Cess"/></td>
	     <td><s:textfield name="endorsement_ec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <tr>
	     <td><g:Fieldlabel text="Assessed Higher education Cess "/></td>
	     <td><s:textfield name="assess_hec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel text="Actual Higher education Cess"/></td>
	     <td><s:textfield name="endorsement_hec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <tr>
	     <td><g:Fieldlabel text="Assessed TDS amount "/></td>
	     <td><s:textfield name="assess_tds_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel text="Actual TDS amount"/></td>
	     <td><s:textfield name="endorsement_tds_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <tr>
	     <td><g:Fieldlabel text="Assessed Total amount "/></td>
	     <td><s:textfield name="assess_total_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel text="Actual Total amount"/></td>
	     <td><s:textfield name="endorsement_total_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	</table>
	</div> --%>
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
 $(document).ready(function(){$('#show_tbl_1356507827522').fixedHeaderTable({ altClass: 'odd',footer: true });});

 function  callAjax(param){

	 var agentId = document.getElementsByName('bean.agent_customer_id')[0].value; 
	 var vesselNo = document.getElementsByName('bean.vessel_no')[0].value;
	 var reportType = document.getElementsByName('bean.report_type')[0].value;
	 var frmDate = document.getElementsByName('from_date_s')[0].value;
	 var toDate = document.getElementsByName('to_date_s')[0].value;
	 /* alert("Outside From - "+frmDate);
	 alert("Outside To - "+toDate);
	 var Date1 = new Date(frmDate);
	 var Date2 = new Date(toDate);
	 alert(Date1); */
	 //if(agentId ==''){ alert("Please select an Agent Name"); return;}
	// if(vesselNo ==''){ alert("Please select an Vessel Number"); return;}
	
	var found=false;
		if(agentId=='')
		{
			document.getElementById('agentCd').style.display="block";
			found=true;
			if(reportType=='')
			{
//				document.getElementById('rptTyp').style.display="block";
				found=true;
				//return false;
			}
			else
			{
//				document.getElementById('rptTyp').style.display = 'none';
				if(reportType=='VSL' && vesselNo==''){
					document.getElementById('vesNo').style.display="block";
					found=true;
					return false;
				}
				else
					document.getElementById('vesNo').style.display = 'none';
				//found=false;
			}
			
			return false;
		}
		else
		{
			document.getElementById('agentCd').style.display = 'none';
			if(reportType=='')
			{
//				document.getElementById('rptTyp').style.display="block";
				found=true;
				return false;
			}
			else
			{
//				document.getElementById('rptTyp').style.display = 'none';
				if(reportType=='VSL' && vesselNo==''){
					document.getElementById('vesNo').style.display="block";
					found=true;
					return false;
				}
				else
					document.getElementById('vesNo').style.display = 'none';
				//found=false;
			}
			//found=false;
		}
	
	
		/* if(found){
			return false;
		}else return true; */
	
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
	
	if(frmDate != "" ){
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
	}
	
	
	  var sendData = { task: "ajaxCall", agent_code: agentId,vessel_no: vesselNo,report_type: reportType,from_date_s: frmDate,to_date_s: toDate };			
	  $.post("CHDBillPrintAction.action", sendData,
				function(data) {
		        	var ary = jQuery.parseJSON(data);
		        	//var len = ary.length; alert("Array length= "+len);
					var html = "<input type=hidden name='endorse' value=''>" +
					"<table  width='100%' id='show_tbl' class='fancyTable' cellpadding='0' cellspacing='0'><thead><tr>"+
					//"<th class='tableheader'>&nbsp;</th>"+
					"<th class='tableheader'>Bill No.</th>"+				//ary[i][0]
					"<th class='tableheader'>Bill Date</th>"+				//ary[i][1]
					"<th class='tableheader'>Endorsement No.</th>"+			//ary[i][3]
					"<th class='tableheader'>Vessel No.</th>"+				//ary[i][4]
					"<th class='tableheader'>Vessel Name</th>"+				//ary[i][5]
					"<th class='tableheader'>Agent Code</th>"+				//ary[i][6]
					"<th class='tableheader'>Agent Name</th>"+				//ary[i][7]
					"<th class='tableheader'>Total Billing Amount</th>"+	//ary[i][8]
					"<th class='tableheader'>Service Amount</th>"+			//ary[i][9]
					//"<th class='tableheader'>DL Amount</th>"+				//ary[i][11]
					"<th class='tableheader'>Report Link</th>"+				
					"</tr></thead><tbody>";
				if(reportType != 'VSL'){
					document.getElementById("linkReport").style.display= 'none';
					document.getElementById("linkReport_Disabled").style.display= 'none';
					
					for(var i=0;i<ary.length;i++){
						html += "<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
						//"<td class='tabledataTD'><input type=checkbox name='endorse' value='"+ary[i][1]+"'></td>"+
						//"<td class='tabledataTD'></td>"+
						//"<td class='tabledataTD'><a href=\"javascript:showDetail('"+ary[i][1]+"')\">"+ary[i][1]+"</a></td>"+
						"<td class='tabledataTD'>"+ary[i][0]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][1]+"</td>"+
						//"<td class='tabledataTD'>"+(ary[i][2]==null?"":ary[i][2])+"</td>"+
						//"<td class='tabledataTD'>"+(ary[i][3]==null?"":ary[i][3])+"</td>"+
						"<td class='tabledataTD'>"+ary[i][3]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][4]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][5]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][6]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][7]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][8]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][9]+"</td>"+
						//"<td class='tabledataTD'>"+ary[i][11]+"</td>"+
						"<td class='tabledataTD'><a title=\"Click to Generate Bill\"  onclick=\"return confirmChieldLink('Do you want to Generate Bill?')\" href=\"javascript:showDetail('"+ary[i][0]+"','"+ary[i][2]+"')\">Generate Bill</a></td>"+
						"</tr>";
					  }
					}
				else{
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
							//"<td class='tabledataTD'><input type=checkbox name='endorse' value='"+ary[i][1]+"'></td>"+
							//"<td class='tabledataTD'></td>"+
							//"<td class='tabledataTD'><a href=\"javascript:showDetail('"+ary[i][1]+"')\">"+ary[i][1]+"</a></td>"+
							"<td class='tabledataTD'>"+ary[i][0]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][1]+"</td>"+
						//"<td class='tabledataTD'>"+(ary[i][2]==null?"":ary[i][2])+"</td>"+
						//"<td class='tabledataTD'>"+(ary[i][3]==null?"":ary[i][3])+"</td>"+
						"<td class='tabledataTD'>"+ary[i][3]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][4]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][5]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][6]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][7]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][8]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][9]+"</td>"+
						//"<td class='tabledataTD'>"+ary[i][11]+"</td>"+
							/* "<td class='tabledataTD'><a href=\"javascript:showDetail('"+ary[i][0]+"','"+ary[i][1]+"')\">Generate Bill</a></td>"+ */
							"<td class='tabledataTD'>Generate Bill</td>"+
							"</tr>";
						  }
						}
					html += "</tbody></table>";

					$('#endorseTable').html(html);

					$('#show_tbl').fixedHeaderTable({ altClass: 'odd',footer: true });
		        	
				}
	 	);
	 
	 }

     function showDetail(bill,sub_rpt){
		 
    	 /* alert("Bill ----> "+bill);
    	 alert("Sub Report ----> "+sub_rpt); */
    	 
    	 location.href = "CHDBillPrintAction.action?task=billGenerate&bill_no="+bill+"&sub_report_id="+sub_rpt;
    	 //return;
    	 /* alert(bill);
			alert(sub_rpt); */
			/* var paramNames = ["bill_no","sub_report_id"];	  
			var paramValues = [bill,sub_rpt];	 
			var returnMethodName="ajaxCallReturn";
			commonAjaxCall("ReportGenerationAction.action","duplicateEntryCheck",paramNames,paramValues,returnMethodName); */
    	 /* var sendData = { task: "duplicateEntryCheck", bill_no: bill,sub_report_id: sub_rpt};			
    	 $.post("ReportGenerationAction.action", sendData,
 				function(data) {
 		        	var ary = jQuery.parseJSON(data);

 					document.getElementsByName('assess_amount')[0].value=ary[0][0];
 					document.getElementsByName('endorsement_amount')[0].value=ary[0][6];
 					document.getElementsByName('assess_st_amount')[0].value=ary[0][1];
 					document.getElementsByName('endorsement_st_amount')[0].value=ary[0][7];
 					document.getElementsByName('assess_ec_amount')[0].value=ary[0][2];
 					document.getElementsByName('endorsement_ec_amount')[0].value=ary[0][8];
 					document.getElementsByName('assess_hec_amount')[0].value=ary[0][3];
 					document.getElementsByName('endorsement_hec_amount')[0].value=ary[0][9];
 					document.getElementsByName('assess_tds_amount')[0].value=ary[0][4];
 					document.getElementsByName('endorsement_tds_amount')[0].value=ary[0][10];
 					document.getElementsByName('assess_total_amount')[0].value=ary[0][5];
 					document.getElementsByName('endorsement_total_amount')[0].value=ary[0][11]; 

				}
 	 	); */
     }
		
     function showDetailVsl(){
    	 var agntCustId = document.getElementsByName('bean.agent_customer_id')[0].value; 
    	 var vslNumber = document.getElementsByName('bean.vessel_no')[0].value;
    	 var rptTyp = document.getElementsByName('bean.report_type')[0].value;
    	 
    	 location.href = "CHDBillPrintAction.action?task=billGenerateVsl&agent_customer_id="+agntCustId+"&vessel_no="+vslNumber+"&report_type="+rptTyp;
    	 
     }
     
     /* function ajaxCallReturn(data)
     {
     
     } */

     /* function selectedCheckBoxValue(){

		var data = "";
		var elems = document.forms[0].elements['endorse'];
		for(var i=0;i<elems.length;i++){
			if(elems[i].type=='checkbox' && elems[i].checked==true){
				data = data + "," + elems[i].value;
			}
		}
		if(data.length>0)data = data.substr(1);

     //	alert("Selected value :"+data);
     	document.forms[0].elements['bean.selected_endorsement_no'].value = data;
     //	alert(document.forms[0].elements['selected_endorsement_no'].value);
     	document.getElementById("BillGenActionForm").submit();
     } */
     
     divFunction();
     function divFunction(){
    	 document.getElementById("linkReport").style.display= 'none';
    	 document.getElementById("linkReport_Disabled").style.display= 'none';
    	 document.getElementsByName('report_type_mandatory')[0].value = "P";
     }
     
     afterLookup("lookUp_Report_Type");
 	function afterLookup(lookupID)
 	{
 		if(lookupID=="lookUp_Report_Type")
 		{
 			magicDiv("report_type_mandatory",false,"P","billReportType_div"); 			
 			
 			document.getElementsByName('bean.agent_customer_name')[0].value = '';
 			document.getElementsByName('bean.agent_customer_id')[0].value = '';
 			document.getElementsByName('bean.vessel_no')[0].value = '';
 			document.getElementsByName('bean.vessel_name')[0].value = '';
 			
 			var rpt =  document.getElementsByName('bean.report_type')[0].value;
 			if(rpt=="VSL") 
 				document.getElementsByName('report_type_mandatory')[0].value = "V";
 			else
 				document.getElementsByName('report_type_mandatory')[0].value = "P";
 			//var man = document.getElementsByName('report_type_mandatory')[0].value;
 			
 			if(rpt=="VSL")
 				magicDiv("report_type_mandatory",false,"V","billReportType_div");
 			else
 				magicDiv("report_type_mandatory",false,"P","billReportType_div");
 			
 		}
 	}
 
</script>
</html>