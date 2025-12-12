<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="model.util.ModelUtil"%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="TransDemandNtGenAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<s:hidden name="bean.demand_note_type" />
<%-- 		<s:hidden name="bean.demand_note_id" />		 --%>
		<s:hidden name="bean.party_code" />	
		<s:hidden name="bean.created_on" />		
		<s:hidden name="detailBean.schedule_id" />
		<s:hidden name="bean.allotment_order_no"></s:hidden>
		<s:hidden name="bean.process_id" />
<%-- 		<s:hidden name="bean.demand_note_type" /> --%>
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber" >
		
		<!-- *** License Rent Demand Note Generation Header Tab Starts Here ***  -->
		<div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2>
		<table>
		<tr>
			<td width="200"><g:Fieldlabel text="Demand Note ID" isRequired="false" /></td>
			<td width="250">
				<s:fielderror fieldName="bean.demand_note_id" />
				<s:textfield name="bean.demand_note_id" size="20" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>

		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="Upto Date" isRequired="false"/></td>
			<td width="300">
				<s:fielderror fieldName="bean.assess_date" />
				<s:textfield name="bean.assess_date_s" size="15" maxlength="35" readonly="true" cssClass="readOnlyTextBox" />			 			
			</td>		 			
		
			<td width="200"><g:Fieldlabel text="IA/EA No" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.allotment_order_no" />
				<s:textfield name="bean.ia_ea_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Transit fee" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.rent_amount" />
				<s:textfield name="bean.rent_amount" size="20" maxlength="35" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>			 			
			</td>		 			
<!-- 		</tr> -->
		<!-- R2 Ends -->
		<!-- R3 Starts -->
<!-- 		 <tr> -->
<%-- 		 	<td><g:Fieldlabel text="Demand Note Type" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.demand_note_type" />  --%>
<%-- 					<s:select name="bean.demand_note_type" label="Active" list="demandNoteTypeDesc" listKey="key" listValue="value" headerKey="R"  id="dType" /> --%>
<!-- 				</td> -->
				
		 		<td>
		  		<g:Fieldlabel text="Income Code" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.gl_code" /> 
					<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
				</td>
		 </tr>
		 
		 <tr>
		 	<%-- <td><g:Fieldlabel text="Total Service Tax" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.total_service_tax" /> 
				<s:textfield name="bean.total_service_tax" size="20" maxlength="5" cssClass="rightToLeftReadOnlyTextBox"/>		
			</td> --%>
			
			 <td>
			 	<g:Fieldlabel id="st" text="Total Service Tax" isRequired="false" />
			 	<g:Fieldlabel id="gst" text="Total GST" isRequired="false" />
			 </td>
			<td width="350">
				<s:fielderror fieldName="bean.service_tax" /> 
				<s:textfield name="bean.service_tax" size="20" maxlength="5" cssClass="rightToLeftReadOnlyTextBox"/>		
			</td>
			
			<td><g:Fieldlabel text="Gross Total" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.gross_total" /> 
				<s:textfield name="bean.gross_total" size="20" maxlength="5" cssClass="rightToLeftReadOnlyTextBox"/>		
			</td>
		 </tr>
		 
		  <tr>
		 	<td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.cargo_desc" /> 
				<s:textfield name="bean.cargo_desc" size="20" maxlength="5" cssClass="readOnlyTextBox"/>		
			</td>
			
			<td><g:Fieldlabel text="Filed Quantity" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.filed_quantity" /> 
				<s:textfield name="bean.filed_quantity" size="20" maxlength="5" cssClass="rightToLeftReadOnlyTextBox"/>
				<s:textfield name="bean.quantity_uom" size="10" maxlength="20" cssClass="readOnlyTextBox"/>		
			</td>
		 </tr>
		 
		 <tr>
		 	<td><g:Fieldlabel text="Free Period" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.free_period" /> 
				<s:textfield name="bean.free_period" size="20" maxlength="5" cssClass="readOnlyTextBox"/>		
			</td>
		</tr>
<!-- Comment Opened  by Prosenjit,on 27.03.2013 -->
<!-- Commented by Soumita on 07-03-2013 -->
		 <!--  <tr>
		  	<td><g:Fieldlabel text="Status" isRequired="false" /></td> 
			<td width="350"> 
	    		<s:select name="bean.status_flag" label="Active" 
				list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" 
					/>
 			</td>
		 </tr> -->
<!-- Comment Opened  by Prosenjit,on 27.03.2013 -->

<!-- Added By Soumita on 07-03-2013 -->

		<s:hidden name="bean.status_flag" />
		
<!-- Added By Soumita on 07-03-2013 -->
		<!-- R3 Ends -->
		</table>
		</div>
		<!-- *** License Rent Demand Note Generation Header Tab Ends Here *** -->
	
		<!-- *** License Rent Demand Note Generation Detail Tab Starts Here *** -->
		<div class="tabbertab" style="height: 360px; overflow: auto;">
		<H2>Transit Demand Note Generation Detail</H2>				
		
		 <!-- Added for GST Implementation -->   			
		 <%
		 SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		   String  assessDt=(String)request.getSession().getAttribute("ASSESS_DT");
		 	//Date gstDt = ModelUtil.stringToDateYYYY("30-06-2017");
		 if (sdf.parse(assessDt).compareTo(sdf.parse("30-06-2017")) > 0)
		    {
		  %>  
			<g:Grid tableLabel="Transit Demand Note Generation Detail List :"
		    	fieldNames="allotment_order_no,partyDesc,schedule_id,interval_start_date_s,interval_end_date_s,cargo_desc,cargo_qty,rent_rate,rent_amount,service_tax,total_rent_amount"
				columnNames="IA/EA Number,Party Name,Slab,From Date,To Date,Cargo,Cargo Qty,Effective Rate,Transit fee,GST,Total Amount"
				columnLengths="10,15,5,10,10,10,10,10,10,10,10,10"
				hyperLinkdField="" primaryKeys="process_id,party_code,schedule_id,allotment_order_no"
				actionName="TransDemandNtGenAction.action" task="" 
				gridID="licenseDemandNoteGenDtl_grid_id"
	        	tableHeightInPx="350"
	        	
	        	/>
        <%}
	 		else{ %>	
			<g:Grid tableLabel="Transit Demand Note Generation Detail List :"
		    	fieldNames="allotment_order_no,partyDesc,schedule_id,interval_start_date_s,interval_end_date_s,cargo_desc,cargo_qty,rent_rate,rent_amount,service_tax,total_rent_amount"
				columnNames="IA/EA Number,Party Name,Slab,From Date,To Date,Cargo,Cargo Qty,Effective Rate,Transit fee,Service Tax,Total Amount"
				columnLengths="10,15,5,10,10,10,10,10,10,10,10,10"
				hyperLinkdField="" primaryKeys="process_id,party_code,schedule_id,allotment_order_no"
				actionName="TransDemandNtGenAction.action" task="" 
				gridID="licenseDemandNoteGenDtl_grid_id"
	        	tableHeightInPx="350"
	        	
	        	/>
	      <%} %>
		</div>
		<!-- *** Demand Note Generation Detail Tab Ends Here *** -->
		</div></div>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		 <table width="100%">
		 <!-- Added By Soumita on 07-03-2013 -->
		<tr>
		</tr>
		<tr>
		</tr>
			<tr>
					<td align="center">
			 		<!--<g:SubmitButton buttonId="portOperation.transaction.demurrageEndorsement.assessmentDetail.tab2.ok" 
			 		 buttonLabel="Confirm" />-->
			 		
			 		<!--   <input id="confirmStatus" type="submit" value="Confirm" onclick="return confirm();">-->
			 		<div id='confirmStatus'>
			 		 <g:MultiEntryButton task="confirm" buttonId="confirmButton"
	 		 			buttonId="cargoOperation.transaction.transDemandNtGen.confirm" buttonLabel="Save" gridID="xxxx" classStyle = "button_example"/>
				
					<g:MultiEntryButton task="delete" buttonId="confirmButton"
	 		 			buttonId="cargoOperation.transaction.transDemandNtGen.reject" buttonLabel="Cancel" gridID="xxxx" classStyle = "button_example"/>
					</div>
					<td>
			</tr>
		</table>
		<!-- Added By Soumita on 07-03-2013 -->
			<!-- Save Button -->
			<table width=100% >
			<!-- Commented By Soumita on 07-03-2013 -->
				<!-- <tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="cargoOperation.transaction.transDemandNtGen.edit.save" buttonLabel="Save" />
					</td>
				</tr> -->
			<!-- Commented By Soumita on 07-03-2013 -->
				<tr> 
					<td align="left">	          
						<g:QuickLink text="Back to Transit Demand Note Generation Show" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript"  language="javascript">
			
		    /* function disableDate() */   	
//		    	var elem1 = document.getElementById("dType");
//		    	elem1.disabled = true;
/* Added By Soumita on 07-03-2013 */
  	load();
  	function load()
  	{
  		if(document.forms[0].elements['bean.status_flag'].value=="S")	
  			{
  				document.getElementById("confirmStatus").style.visibility='hidden';
  			}
  		else
  			{		
  				document.getElementById("confirmStatus").style.visibility='visible';
  			}
  		

  	}	
  	
  	/* calculateQty();
  	function calculateQty()
  	{
  		var rentAmt = document.forms[0].elements['detailBean.rent_amount'].value;
  		var rentRate = document.forms[0].elements['detailBean.rent_rate'].value;
  		
  		alert(rentAmt);
  		alert(rentRate);
  		
  		//float qty = (parseFloat(rentAmt)/parseFloat(rentRate)).toFixed(3);
  		
  		//alert(qty);
  		
  		//document.forms[0].elements['bean.cargo_qty'].value = qty;
  	} */
/* Added By Soumita on 07-03-2013 */

//Added for GST Implementation 	
stGstToggle();
    
    function stGstToggle()
    {
        var tranDt = document.forms[0].elements['bean.assess_date_s'].value;
        if(tranDt!=null){
        	if(tranDt!=''){
		        var tranDate = tranDt.split('-');
		        var yr = tranDate[2].split(' ');
		        tranDt = new Date();
		        tranDt.setFullYear(yr[0],tranDate[1]-1,tranDate[0]);
		        var to_date ='30-06-2017';
		        var toDate = to_date.split('-');
		        to_date = new Date();
		        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
		        if (tranDt > to_date ) 
		        {
		        	document.getElementById('gst').style.display="inline-block";
		        	document.getElementById('st').style.display="none";
		        }
		        else
		        	{
		        	document.getElementById('gst').style.display="none";
		        	document.getElementById('st').style.display="inline-block";
		        	}
        	}
        	else
        		{
        		document.getElementById('gst').style.display="inline-block";
	        	document.getElementById('st').style.display="none";
        		}
        }
	}
</script>	

</html>
