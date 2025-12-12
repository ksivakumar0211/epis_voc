<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
	model.util.SessionInfo sessInfo = 
	(model.util.SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Bill Generation</title>
</head>
<body>
   <jsp:include page="/jsp/common/header.jsp" />
   
   <s:form id="BillGenActionForm" action="BillGenerationAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="bean.charges_type" value="CHD" />
	
	<div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%">
	 <table width="100%">
<!-- 	     <tr> -->
<%-- 	       <td width="150"><g:Fieldlabel text="Charges Type to Process" --%>
<!-- 						isRequired="true" /> -->
<!-- 				</td> -->
<!-- 				<td width="250"> -->
<!-- 					<ul class="errorMessage" id="chargesTypeMessage" style="display: none;"> -->
<%-- 						<li><span>Charges Type is required.</span></li> --%>
<!-- 					</ul>  -->
<%-- 					<s:select name="bean.charges_type" --%>
<!-- 						label="Charges Type" list="serviceListDesc" listKey="key" -->
<!-- 						listValue="value" headerKey="P" /> -->
<!-- 					</td> -->
<!-- 	     </tr> -->
	 
	    <tr>
	        <td ><g:Fieldlabel text="Agent" /></td>
	        <td>
	           <s:hidden name="bean.selected_endorsement_no" />
	           <s:hidden name="bean.agent_code" />
	           <s:fielderror fieldName="bean.agent_customer_name" /> 
		       <s:textfield name="bean.agent_customer_name" size="40"  readonly="true" cssClass="readOnlyTextBox"/> 
		       <g:Lookup lookupID="lookUpAgent"
							fieldNames="party_cd,agent_nm"
							columnNames="Agent Code,Agent Name"
							textFieldNames="bean.agent_code,bean.agent_customer_name"
							actionName="BillGenerationAction.action" task="lookUpAgent"
							lookupTitle="Agent" 
							height="300" 
							width="500" />
		     </td>
		     </tr>
		     <tr>
		     <td  width="150"><g:Fieldlabel text="Vessel Number" /></td>
	         <td  width="300">
	            <s:fielderror fieldName="bean.vessel_no" /> 
	            <s:textfield name="bean.vessel_no" size="15"  readonly="true" cssClass="readOnlyTextBox"/> 
		        <g:Lookup lookupID="lookUpVessel"
							fieldNames="vessel_no,vessel_name"
							columnNames="Vessel Number,Vessel Name"
							textFieldNames="bean.vessel_no,bean.vessel_name"
							actionName="BillGenerationAction.action" task="lookUpVessel"
							lookupTitle="Vessel" 
							height="300" 
							width="500" />
		    </td>
		    
		    <td  width="100"><g:Fieldlabel text="Vessel Name" /></td>
	        <td  width="200">
	            <s:fielderror fieldName="bean.vessel_name" /> 
	            <s:textfield name="bean.vessel_name" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
		     
		    </td>
	    </tr>
	   
	    <tr>
		           <s:hidden name="bean.transaction_no" />
		           <s:hidden name="bean.bill_no" />
		           <s:hidden name="bean.end_no" />
		           <s:hidden name="bean.service_amt" />
		           <s:hidden name="bean.dl_amt" />
		           <s:hidden name="bean.crane_amt" />
		           <s:hidden name="bean.st_amt" />
		           <s:hidden name="bean.edu_cess" />
		           <s:hidden name="bean.h_edu_cess" />
		           <s:hidden name="bean.tot_st_amt" />
		           <s:hidden name="bean.tds" />
		           <s:hidden name="bean.tot_service_amt" />
		           <s:hidden name="bean.foreign_coastal_flag" />
		           <s:hidden name="bean.cancel_flag" />
		           <s:hidden name="bean.cancel_date_s" />
		           <s:hidden name="bean.canceled_by" />
		           <s:hidden name="bean.cancel_remarks" />
		           <s:hidden name="bean.crane_flag" />
		           <s:hidden name="bean.berth_code" />
		           <s:hidden name="bean.d_from_s" />
		           <s:hidden name="bean.d_to_s" />
		           <s:hidden name="bean.no_of_shift" />
		           <s:hidden name="bean.addition_flg" />
		           <s:hidden name="bean.dr_levy" />
		           <s:hidden name="bean.mvt_no" />
				   <s:hidden name="bean.tot_units" />
				   <s:hidden name="bean.craft_code" />
				   <s:hidden name="bean.sl_no" />
				   <s:hidden name="bean.icd_yn" />
		</tr>
	 </table>
	</div>
	<table width="99%">
	  <tr>
	  	<td align="right">
	  	<%
			boolean tf = sessInfo.haveAccess("chd.transaction.billgen.edit.save");
			System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>"+tf);
			if(tf)
			{
		%>
			<input type=button value="Retrieve Endorsements" onclick="callAjax(this);">
		<%
			}
			else
			{
		%>
			<input type=button value="Retrieve Endorsements" onclick="callAjax(this);" disabled="disabled" class="disabledButton">
		<%  } %>
	 	</td>
	 </tr> 
	</table>
	
	<div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:150px; width:99%;background-color:#CFD7ED;">
	<h2>Endorsement Details</h2>
	</div>
	<br><br>
	<div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%">
	<table  width="90%">
	  <tr>
	     <td><s:hidden name="transaction_no" /> </td>
	     <td><s:hidden name="endorsement_no" /> </td>
	     <td><s:hidden name="gl_code" /> </td>
	     <td><s:hidden name="selected_endorsement_no" /> </td>
	  </tr>
	  <tr>
	     <!--<td><g:Fieldlabel text="Assessed Amount"/></td>
	     <td><s:textfield name="assess_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>-->
	     
	     <td><g:Fieldlabel text="Actual Amount"/></td>
	     <td><s:textfield name="endorsement_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	       <td><g:Fieldlabel text="Refund Amount"/></td>
	     <td><s:textfield name="ref_refund_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <tr>
	     <!--<td><g:Fieldlabel text="Assessed ST Amount"/></td>
	     <td><s:textfield name="assess_st_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>-->
	     
	     <td>
	     	<%-- <g:Fieldlabel id="actST" text="Actual ST Amount"/> --%>
	     	<g:Fieldlabel id="actSGST" text="Actual SGST Amount"/>
	     </td>
	     <td><s:textfield name="endorsement_st_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	      <td>
	      	<%-- <g:Fieldlabel id="refST" text="Refund ST Amount"/> --%>
	      	<g:Fieldlabel id="refSGST" text="Refund SGST Amount"/>
	      </td>
	     <td><s:textfield name="ref_refund_st" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <tr>
	     <!--<td><g:Fieldlabel text="Assessed Education Cess "/></td>
	     <td><s:textfield name="assess_ec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>-->
	     
	     <td>
	     	<%-- <g:Fieldlabel id="acteducess" text="Actual Education Cess"/> --%>
	     	<g:Fieldlabel id="actCGST" text="Actual CGST Amount"/>
	     </td>
	     <td><s:textfield name="endorsement_ec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td>
	     	<%-- <g:Fieldlabel id="refeducess" text="Refund Education Cess"/> --%>
	     	<g:Fieldlabel id="refCGST" text="Refund Education Cess"/>
	     </td>
	     <td><s:textfield name="ref_refund_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <%-- <tr>
	     <!--<td><g:Fieldlabel text="Assessed Higher education Cess "/></td>
	     <td><s:textfield name="assess_hec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>-->
	     
	     <td>
	     	<g:Fieldlabel id="actheducess" text="Actual Higher education Cess"/>
	     </td>
	     <td><s:textfield id="actheduamt" name="endorsement_hec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel id="refheducess" text="Refund Higher education Cess"/></td>
	     <td><s:textfield id="refheduamt" name="ref_refund_h_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr> --%>
	   <tr>
	     <!--<td><g:Fieldlabel text="Assessed TDS amount "/></td>
	     <td><s:textfield name="assess_tds_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>-->
	     
	     <td><g:Fieldlabel text="Actual TDS amount"/></td>
	     <td><s:textfield name="endorsement_tds_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel text="Refund TDS amount"/></td>
	     <td><s:textfield name="ref_refund_tds" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	   <tr>
	     <!--<td><g:Fieldlabel text="Assessed Total amount "/></td>
	     <td><s:textfield name="assess_total_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>-->
	     
	     <td><g:Fieldlabel text="Actual Total amount"/></td>
	     <td><s:textfield name="endorsement_total_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	     
	     <td><g:Fieldlabel text="Refund Total amount"/></td>
	     <td><s:textfield name="ref_refund_tot_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
	  </tr>
	</table>
	</div>
   <table width=99%>
		<tr>
			<td align=right>
			<%
			tf = sessInfo.haveAccess("chd.transaction.billgen.edit.save");
			
			if(tf)
			{
			%>
				<input type=button value="Process Bill" onclick="selectedCheckBoxValue()">
			<%
			}
			else
			{
			%>
				<input type=button value="Process Bill" onclick="selectedCheckBoxValue()" disabled="disabled" class="disabledButton">
			<% } %>
			</td>
		</tr>
	</table>
   </s:form>
   <jsp:include page="/jsp/common/footer.jsp"  />
</body>
 <script type="text/javascript" language="javascript">
 $(document).ready(function(){$('#show_tbl_1356507827522').fixedHeaderTable({ altClass: 'odd',footer: true });});

 function  callAjax(param){

	 var agentId = document.getElementsByName('bean.agent_code')[0].value; 
	 var vesselNo = document.getElementsByName('bean.vessel_no')[0].value;
 	 var charges_type = document.getElementsByName('bean.charges_type')[0].value;

// 	 if(charges_type =='' || charges_type=='P')
// 	 { 
// 		 document.getElementById('chargesTypeMessage').style.display = "block";
// 		 return;
// 	 }
	 
	 
	  var sendData = { task: "ajaxCall", agent_code: agentId,vessel_no: vesselNo,charges_type:charges_type};			
	  $.post("BillGenerationAction.action", sendData,
				function(data) {
		        	var ary = jQuery.parseJSON(data);
					var html = "<input type=hidden name='endorse' value=''>" +
					"<table  width='100%' id='show_tbl' class='fancyTable' cellpadding='0' cellspacing='0'><thead><tr>"+
					"<th class='tableheader'>&nbsp;</th>"+
					"<th class='tableheader'>Endorsement No.</th>"+
					"<th class='tableheader'>Vessel No.</th>"+
					"<th class='tableheader'>Vessel Name</th>"+
					"<th class='tableheader'>Agent Code</th>"+
					"<th class='tableheader'>Agent Name</th>"+
					"<th class='tableheader'>Billing Amount</th>"+
					"<th class='tableheader'>Refund Amount</th>"+
					"<th class='tableheader'>GL Code</th>"+
					"</tr></thead><tbody>";
					for(var i=0;i<ary.length;i++){
						html += "<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
						"<td class='tabledataTD'><input type=checkbox name='endorse' value='"+ary[i][1]+"|"+ary[i][4]+"|"+ary[i][15]+"'></td>"+
						"<td class='tabledataTD'><a href=\"javascript:showDetail('"+ary[i][1]+"|"+ary[i][15]+"')\">"+ary[i][1]+"</a></td>"+
						"<td class='tabledataTD'>"+(ary[i][2]==null?"":ary[i][2])+"</td>"+
						"<td class='tabledataTD'>"+(ary[i][3]==null?"":ary[i][3])+"</td>"+
						"<td class='tabledataTD'>"+ary[i][4]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][5]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][6]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][14]+"</td>"+
						"<td class='tabledataTD'>"+ary[i][15]+"</td>"+
						"</tr>";
						
					}
					html += "</tbody></table>";

					$('#endorseTable').html(html);

					$('#show_tbl').fixedHeaderTable({ altClass: 'odd',footer: true });
		        	
				}
	 	);
	 
	 }

 	
 
     function showDetail(id){
    	 var param = id.split("|");
    	
    	 var endNo = param[0];
    	 var glNo = param[1];
    	 var sendData = { task: "ajaxCall2", endorsement_no: endNo,gl_code:glNo};			
    	 $.post("BillGenerationAction.action", sendData,
 				function(data) {
 		        	var ary = jQuery.parseJSON(data);

 					//document.getElementsByName('assess_amount')[0].value=ary[0][0];
 					document.getElementsByName('endorsement_amount')[0].value=ary[0][6];
 					document.getElementsByName('ref_refund_amt')[0].value=ary[0][12];
 					
 					//document.getElementsByName('assess_st_amount')[0].value=ary[0][1];
 					document.getElementsByName('endorsement_st_amount')[0].value=ary[0][7];
 					document.getElementsByName('ref_refund_st')[0].value=ary[0][13];
 					
 					//document.getElementsByName('assess_ec_amount')[0].value=ary[0][2];
 					document.getElementsByName('endorsement_ec_amount')[0].value=ary[0][8];
 					document.getElementsByName('ref_refund_edu_cess')[0].value=ary[0][14];
 					
 					//document.getElementsByName('assess_hec_amount')[0].value=ary[0][3];
 					document.getElementsByName('endorsement_hec_amount')[0].value=ary[0][9];
 					document.getElementsByName('ref_refund_h_edu_cess')[0].value=ary[0][15];
 					
 					//document.getElementsByName('assess_tds_amount')[0].value=ary[0][4];
 					document.getElementsByName('endorsement_tds_amount')[0].value=ary[0][10];
 					document.getElementsByName('ref_refund_tds')[0].value=ary[0][16];
 					
 					//document.getElementsByName('assess_total_amount')[0].value=ary[0][5];
 					document.getElementsByName('endorsement_total_amount')[0].value=ary[0][11];
 					document.getElementsByName('ref_refund_tot_amt')[0].value=ary[0][17];

				}
 	 	);
     }


     function selectedCheckBoxValue(){

		var data = "";
		var elems = document.forms[0].elements['endorse'];
		if(elems==undefined)
		{
				document.forms[0].elements['bean.selected_endorsement_no'].value = "";
		       	document.getElementById("BillGenActionForm").submit();
		       	return;
		}
		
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
     }
     
     function clearAllDetailFields()
     {
    	 	//document.getElementsByName('assess_amount')[0].value="";
			document.getElementsByName('endorsement_amount')[0].value="";
			document.getElementsByName('ref_refund_amt')[0].value="";
			//document.getElementsByName('assess_st_amount')[0].value="";
			document.getElementsByName('endorsement_st_amount')[0].value="";
			document.getElementsByName('ref_refund_st')[0].value="";
			//document.getElementsByName('assess_ec_amount')[0].value="";
			document.getElementsByName('endorsement_ec_amount')[0].value="";
			document.getElementsByName('ref_refund_edu_cess')[0].value="";
			//document.getElementsByName('assess_hec_amount')[0].value="";
			document.getElementsByName('endorsement_hec_amount')[0].value="";
			document.getElementsByName('ref_refund_h_edu_cess')[0].value="";
			//document.getElementsByName('assess_tds_amount')[0].value="";
			document.getElementsByName('endorsement_tds_amount')[0].value="";
			document.getElementsByName('ref_refund_tds')[0].value="";
			//document.getElementsByName('assess_total_amount')[0].value="";
			document.getElementsByName('endorsement_total_amount')[0].value=""; 
			document.getElementsByName('ref_refund_tot_amt')[0].value="";
			return;
     }

  
</script>
</html>