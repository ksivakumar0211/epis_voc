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
	<s:form action="MiscellaneousChargesAction"  method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
<!-- Priyanka commented :starts-->
<!-- 		<div align="center" > -->
<!-- 		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >  -->
<!-- 			<div class="tabbertab" style="height:250px;overflow:auto;"> -->

<!-- 				<H2>Miscellaneous Charges Header</H2> -->
<!-- Priyanka Commented:Ends -->
		<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Charge Date" isRequired="true" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.bill_misc_dt_s" /> 
					<s:textfield name="bean.bill_misc_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.bill_asst_dt_s',true,'dd-mm-yyyy')">
				</td>
	
		<!--     <td><g:Fieldlabel text="CFS No" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.cfs_no" /> 
					<s:textfield name="bean.cfs_no" size="20" maxlength="20"/> 
				</td> -->	
		
 		</tr>
		<tr>
			
			   <td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
				<td width="50">
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
					<g:Lookup 
							  lookupID="lookUpVesselNumber"
					          fieldNames="vessel_no,vessel_name,mv_mt_flag,vcn,agent,agent_cd,grt,nrt,loa,voyagestatus"
							  columnNames="Vessel No,Vessel Name,MV/MT Flag,VCN,Agent"
						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.mv_mt_flag,bean.vcn,bean.agent,bean.agent_cd,bean.grt,bean.nrt,bean.loa,bean.voyagestatus"
						      actionName="MiscellaneousChargesAction.action" 
						      task="lookUpVesselNumber" 
							  lookupTitle="Vessel No"
						      height="200"
						      width="700"
						/>
				</td>
			    <td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:textfield name="bean.mv_mt_flag" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:textfield name="bean.vessel_name" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				 <td><g:Fieldlabel text="VCN" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				</tr>
			<tr>
				<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.agent" /> 
					<s:textfield name="bean.agent" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.agent_cd" />
					<g:Lookup 
							  lookupID="lookUpAgent"
					          fieldNames="agent,agent_cd"
							  columnNames="Agent"
						      textFieldNames="bean.agent,bean.agent_cd"
						      actionName="MiscellaneousChargesAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
							  paramFieldNames="Vessel No"
							  paramLists="bean.vessel_no"
						      height="200"
						      width="400"
						/>
				</td>
	
			    <td><g:Fieldlabel text="GRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.grt" /> 
					<s:textfield name="bean.grt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="NRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.nrt" /> 
					<s:textfield name="bean.nrt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					
				</td>
			</tr>
			<tr>
			    <td><g:Fieldlabel text="LOA" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.loa" /> 
					<s:textfield name="bean.loa" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="Voyage Status" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.voyagestatus" /> 
				    <s:textfield name="bean.voyagestatus" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
 <!-- Commented by priyanka as per instruction of suvashis da  -->			
<%-- 	            <td><g:Fieldlabel text="Billing Mode" isRequired="true" /></td> --%>
				<!-- <td > -->
					<s:hidden name="bean.billing_mode_flag" value="P"/>
<%-- 					<s:fielderror fieldName="bean.billing_mode_flag" />  --%>
<%-- 					<s:select name="bean.billing_mode_flag" label="Billing Mode" --%>
<!-- 						list="billingmodeflaglist" listKey="key" listValue="value" headerKey="E" disabled="true" -->
<!-- 					/> -->
<!-- 				</td> -->
				</td>
				</tr>
			<tr>
			   <td><g:Fieldlabel text="Endorsed" isRequired="true" /></td>
				<td >
					<s:fielderror fieldName="bean.endor_appli_flag" /> 
					<s:select name="bean.endor_appli_flag" label="Billing Mode"
						list="endorFlagList" listKey="key" listValue="value" headerKey="P"
					/>
				</td>
			</tr>
    </table>
    </div>
    <p>
    <!-- commented by priyanka according to the instruction of Suvashis Da:starts -->
<!--     <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	 -->
<!-- 	<table>		 -->
<!-- 			<tr> -->
<%-- 			    <td width="80"><g:Fieldlabel text="Total" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.tot_amt" />  --%>
<%-- 					<s:textfield name="bean.tot_amt" size="20" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>  --%>
<!-- 				</td> -->
<!-- 			</tr> -->
<!--    </table> -->
  
<!--   <table>			 -->
<!-- 		    <tr> -->
<%-- 			    <td width="80"><g:Fieldlabel text="Grand Total" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.grant_tot_amt" />  --%>
<%-- 					<s:textfield name="bean.grant_tot_amt" size="20" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>  --%>
					
<!-- 				</td> -->
<!-- 			</tr> -->
			
<!-- 		</table> -->
<!-- 		</div> -->
<!-- commented by priyanka according to the instruction of Suvashis Da :ends-->
<!-- Priyanka Commented : starts -->
<!-- 		</div> -->
<!-- 			<div class="tabbertab" style="height:400px;overflow:auto;" > -->
<!-- Priyanka Commented : ends -->
<!-- Priyanka Added : starts -->
	<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:230px;overflow:auto;">
<!-- Priyanka Added : ends -->
			<H2>Miscellaneous Charges Detail</H2>
		<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
			<table>
			
			   <tr>
			   <!-- commented by priyanka according to the instruction of Suvashis Da :Starts-->
<%-- 			      <td width="90"> <g:Fieldlabel text="Ref No." isRequired="false" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="detailBean.ref_no" />  --%>
<%-- 						<s:textfield name="detailBean.ref_no" size="20" maxlength="20" />  --%>
<!-- 				    </td> -->
				<!-- commented by priyanka according to the instruction of Suvashis Da :ends-->
				    
				  </tr> 
			  
			
		         <tr>
								    
<%-- 				    <td width="150"> <g:Fieldlabel text="Service" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="detailBean.servicedesc" />  --%>
<%-- 						<s:textfield name="detailBean.servicedesc" size="20" readonly="true" cssClass="readOnlyTextBox" />  --%>
<%-- 						<s:hidden name="detailBean.service_cd"/> --%>
<%-- 						<s:hidden name="detailBean.service_type_cd"/> --%>
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpService" -->
<!-- 					          fieldNames="servicedesc,service_cd,service_type_cd" -->
<!-- 							  columnNames="Service" -->
<!-- 						      textFieldNames="detailBean.servicedesc,detailBean.service_cd,detailBean.service_type_cd" -->
<!-- 						      actionName="MiscellaneousChargesAction.action"  -->
<!-- 						      task="lookUpService"  -->
<!-- 							  lookupTitle="Service" -->
<!-- 							  paramFieldNames="Vessel No" -->
<!-- 							  paramLists="bean.vessel_no" -->
<!-- 						      height="200" -->
<!-- 						      width="700" -->
<!-- 						/> -->
<!-- 					</td> -->

						<td width="150"> <g:Fieldlabel text="GL Code" isRequired="true" /></td>
						<td width="350">
							<s:fielderror fieldName="detailBean.incomeDesc" /> 
							<s:textfield name="detailBean.gl_code" size="8" readonly="true" cssClass="readOnlyTextBox" />
							<s:textfield name="detailBean.incomeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
							<g:Lookup 
								  lookupID="lookUpIncomeCd"
						          fieldNames="gl_code,incomeDesc"
								  columnNames="GL Code,Description"
							      textFieldNames="detailBean.gl_code,detailBean.incomeDesc"
							      actionName="MiscellaneousChargesAction.action" 
							      task="lookUpIncomeCd" 
								  lookupTitle="GL Code"
								  paramFieldNames="Vessel No"
								  paramLists="bean.vessel_no"
							      height="200"
							      width="700"
							/>
						</td>
					
					<td width="90"> <g:Fieldlabel text="Service Date." isRequired="false" /></td>
					<td>
						<s:textfield name="detailBean.service_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					    <input type=button class=calB onclick="g_Calendar.show(event,'detailBean.service_dt_s',true,'dd-mm-yyyy')">
				    </td>
				    </tr>
				    <tr>
			        <td width="100"> <g:Fieldlabel text="Service Tax Applicable" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.st_appli_flag" /> 
							<s:select name="detailBean.st_appli_flag" label="ServiceTax"
						    list="serviceTaxflaglist" listKey="key" listValue="value" headerKey="N" onclick="enableDisableAmtDiv();" />
						
				    </td>
				    
				    <td width="100"> <g:Fieldlabel text="TDS Applicable" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.tds_appli_flag" /> 
							<s:select name="detailBean.tds_appli_flag" label="TDS"
						    list="tdsSppliFlagDesc" listKey="key" listValue="value" headerKey="N" onclick="enableDisableTDSDiv();" />
						
				    </td>
				    
					
				</tr>
		</table>
		</div>
		<p>
		<div id="amt" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		<table>		
				<tr>
				
				 <td width="150"> <g:Fieldlabel text="Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.amt" /> 
						<s:textfield name="detailBean.amt" size="20" maxlength="11" cssClass="rightToLeft" /> 
						<input type="button" name="button" value="Calculate" onclick="callprocess();" />
				    </td>
				  </tr> 
		</table>
		<div id="stamt">
		<table>		  
				 <tr>   
				      <td width="150"> <g:Fieldlabel text="Service Tax Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.st_amt" /> 
						<s:textfield name="detailBean.st_amt" size="20" maxlength="9" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					<!--  	<g:Fieldlabel text="(12%)" isRequired="false" /> -->
				    </td>
				    
				 </tr> 
				
		         <tr>
				    <td width="150"> <g:Fieldlabel text="Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.edu_cess" /> 
						<s:textfield name="detailBean.edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				<tr>
				    <td width="150"> <g:Fieldlabel text="H Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.h_edu_cess" /> 
						<s:textfield name="detailBean.h_edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
		</table>
		</div>	
		<div id="tds">
		<table>		
			
				<tr>
				    <td width="150"> <g:Fieldlabel text="TDS" isRequired="false" /></td>
					<td>
						 <s:fielderror fieldName="detailBean.tds" /> 
						<s:textfield name="detailBean.tds" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
		</table>
		</div>
		<table>
			     <tr>   
				      <td width="150"> <g:Fieldlabel text="Total" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.tot_amt" /> 
						<s:textfield name="detailBean.tot_amt" size="20" maxlength="11" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						
				    </td>
				    
								
				</tr>
		 </table>	
		 </div>
		 <p>
		 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
			 <table>
				 <tr>
				    <td width="150"> <g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.remarks" /> 
						<s:textarea name="detailBean.remarks" cols="20" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 100);" /> 
				    </td>
				 </tr>
			 </table>
		 </div>
		 
		<table width="100%">
							 <tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForMiscellaneousChargesDetailOnAddPage" buttonId="vessel.transaction.miscellaneouscharges.add.miscellaneouschargesdetailTab.ok" buttonLabel="OK" gridID="MiscellaneousChargesDetail_grid_id" />
								</td>
							 </tr>
							 
				
			</table>
			
	              <% 
				    Boolean flag= controller.util.ControllerUtil.multiEntryIsGridSpecificFieldEntryFound(request,"MiscellaneousChargesDetail_grid_id","st_amt");
				 	if(flag){
				  %> 
				  <g:Grid tableLabel="Miscellaneous Charges Details:"
					detailLinkAccessID="vessel.transaction.miscellaneouscharges.show.miscellaneouschargesdetailTab.grid.hyperlink"
			        fieldNames="gl_code,amt,st_amt,edu_cess,h_edu_cess,tds,tot_amt"
					columnNames="GL Code,Amount,ST Amount,Education Cess,H Education Cess,TDS,Total"
					columnLengths="10,10,10,10,10,10,10,10,10"
					hyperLinkdField="gl_code" 
					primaryKeys="bill_misc_no,srl_no"
					actionName="MiscellaneousChargesAction.action" 
					task="onGridClickForMiscellaneousChargesDetails" 
					tableHeightInPx="200"
					gridID="MiscellaneousChargesDetail_grid_id"
			    	tableHeightInPx="160"
			
				/>
				  
				  
				  <%
				 	}
				 	else
				 	{
				  %>
	  			
			<g:Grid tableLabel="Miscellaneous Charges Details:"
					detailLinkAccessID="vessel.transaction.miscellaneouscharges.show.miscellaneouschargesdetailTab.grid.hyperlink"
			        fieldNames="gl_code,amt,tds,tot_amt"
					columnNames="GL Code,Amount,TDS,Total"
					columnLengths="10,10,10,10,10"
					hyperLinkdField="gl_code" 
					primaryKeys="bill_misc_no,srl_no"
					actionName="MiscellaneousChargesAction.action" 
					task="onGridClickForMiscellaneousChargesDetails" 
					tableHeightInPx="200"
					gridID="MiscellaneousChargesDetail_grid_id"
			    	tableHeightInPx="160"
			
				/>
			
			<%
				 	}
			%>
			
			</div>
	
		</div>
	</div>
		
	
	
	<table width="100%">
	    	<tr align="right">
				<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.miscellaneouscharges.add.save" buttonLabel="Save" />
				</td>
			</tr>
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to Miscellaneous Charges Show Page" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	</s:form>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 	
	<jsp:include page="/jsp/common/footer.jsp" />
	<script>
    enableDisableAmtDiv();
    enableDisableTDSDiv(); //Priyanka added
 /*   function calljason()
    {
    	var bill_amount =document.forms[0].elements['detailBean.amt'].value;
       	var st_appli_flag =document.forms[0].elements['detailBean.st_appli_flag'].value;
    	var voyagestatus =document.forms[0].elements['bean.voyagestatus'].value;
    	var service_cd =document.forms[0].elements['detailBean.service_cd'].value;  
    	var sendData = { task: "process", bill_amount: bill_amount,st_appli_flag: st_appli_flag,voyagestatus: voyagestatus,service_cd: service_cd};			
			$.post("MiscellaneousChargesAction.action", sendData,
					   function(data) {
						var obj = jQuery.parseJSON(data);
						alert(obj[0][5]);
					    return;						     
	        });
			
    }
    function minuscheck()
    {
    	var bill_amount =document.forms[0].elements['detailBean.amt'].value;
    	
    	alert(bill_amount);
    	if(bill_amount=='-')
    		{
    		  alert("Negetive amount should not be entered or 'Minus Sign' in front|middle|end");
   		      return ;
    		}
    }*/
    function callprocess()
    {
    	//alert("Hi");
    	var bill_amount =document.forms[0].elements['detailBean.amt'].value;
       	var st_appli_flag =document.forms[0].elements['detailBean.st_appli_flag'].value;
    	var voyagestatus =document.forms[0].elements['bean.voyagestatus'].value;
    //	var service_cd =document.forms[0].elements['detailBean.service_cd'].value;  // comment by priyanka as per instruction of suvashis da //
    	//alert(bill_amount+" : "+st_appli_flag+" : "+voyagestatus+" : "+service_cd);
    	
    	    	
    	/* if(!isNaN(parseFloat(bill_amount)) && isFinite(bill_amount)) 
    		{
    		 alert("Amount entry should be numeric :");
    		 return ;
    		}*/
    	
    	 if (bill_amount.match(/^-\d+$/)) {
    		 alert(" Please enter Positive number :");
             return true;
         } 
    	 
    	if(bill_amount==''|| bill_amount=='0.00')
		{
		   alert("Please enter Amount field First :");
		   return;
		}
    	
		if(voyagestatus =='')
			{
			  alert("Please enter Voyage Status field First :");
			      return;
			}
// comment by priyanka as per instruction of suvashis da //
// 		if(service_cd =='')
// 		{
// 		  alert("Please enter Service field First :");
// 		      return;
// 		}
    	    		  
// 			    	   var sendData = { task: "process", bill_amount: bill_amount,st_appli_flag: st_appli_flag,voyagestatus: voyagestatus,service_cd: service_cd};	// comment by priyanka as per instruction of suvashis da //
						var sendData = { task: "process", bill_amount: bill_amount,st_appli_flag: st_appli_flag,voyagestatus: voyagestatus}
								$.post("MiscellaneousChargesAction.action", sendData,
										   function(data) {
									        var obj = jQuery.parseJSON(data);
									        if(st_appli_flag=='Y')
									        	{
									        	  bill_amount=parseFloat(bill_amount);
									        	  document.forms[0].elements['detailBean.amt'].value=bill_amount.toFixed(2); 
									        	  var servicetax =obj[0][0];
									        	  servicetax=parseFloat(servicetax);
									        	  document.forms[0].elements['detailBean.st_amt'].value=servicetax.toFixed(2);
									        	  var educess =obj[0][1];
									        	  educess=parseFloat(educess);
									        	  document.forms[0].elements['detailBean.edu_cess'].value=educess.toFixed(2);
									        	  var heducess =obj[0][2];
									        	  heducess=parseFloat(heducess);
									        	  document.forms[0].elements['detailBean.h_edu_cess'].value=heducess.toFixed(2);
									        	  var tds =obj[0][3];
									        	  tds=parseFloat(tds);
									        	  document.forms[0].elements['detailBean.tds'].value=tds.toFixed(2);
									        	  var totamt =obj[0][4];
									        	  totamt=parseFloat(totamt);
									        	  document.forms[0].elements['detailBean.tot_amt'].value=totamt.toFixed(2);;
// 									        	  var glcode=obj[0][5];
// 									        	  document.forms[0].elements['detailBean.gl_code'].value=glcode; // comment by priyanka as per instruction of suvashis da //
									        	}
									        else {
									        	  bill_amount=parseFloat(bill_amount);
									        	  document.forms[0].elements['detailBean.amt'].value=bill_amount.toFixed(2); 
									        	  var tds =obj[0][3];
									        	  tds=parseFloat(tds);
									        	  document.forms[0].elements['detailBean.tds'].value=tds.toFixed(2);
									        	  var totamt =obj[0][4];
									        	  totamt=parseFloat(totamt);
									        	  document.forms[0].elements['detailBean.tot_amt'].value=totamt.toFixed(2);;
// 									        	  var glcode=obj[0][5];
// 									        	  document.forms[0].elements['detailBean.gl_code'].value=glcode; // comment by priyanka as per instruction of suvashis da //
									             }
								     return;						     
						});
									
    }
    
    function enableDisableAmtDiv()
    {
    	var val =document.forms[0].elements['detailBean.st_appli_flag'].value;
     //	var divId =document.getElementById("amt");
    	var divId1 =document.getElementById("stamt");
    	//var item1 = document.getElementById("totstamt");
    	//alert(val);
    	
       	if(val=='N')
    		{
       		   divId1.style.display='none';
    		 //  item1.style.display='none';
    		   document.forms[0].elements['detailBean.amt'].value='0.00';
   	    	   //document.forms[0].elements['detailBean.tds'].value='0.00'; //commented as per instruction of Suvashis Da
   	    	   document.forms[0].elements['detailBean.tot_amt'].value='0.00';
    		   document.forms[0].elements['detailBean.st_amt'].value='';
   	    	   document.forms[0].elements['detailBean.edu_cess'].value='';
   	    	   document.forms[0].elements['detailBean.h_edu_cess'].value='';
   	    	  // document.forms[0].elements['bean.tot_st_amt'].value='';
   	          
    		   
    		}
    	if(val=='Y')
    		{
    		   divId1.style.display='inline-block';
  		     //  item1.style.display='inline-block';
  		       document.forms[0].elements['detailBean.amt'].value='0.00';
  		   //document.forms[0].elements['detailBean.tds'].value='0.00'; //commented as per instruction of Suvashis Da
   	    	   document.forms[0].elements['detailBean.tot_amt'].value='0.00';
  		       document.forms[0].elements['detailBean.st_amt'].value='0.00';
 	    	   document.forms[0].elements['detailBean.edu_cess'].value='0.00';
 	    	   document.forms[0].elements['detailBean.h_edu_cess'].value='0.00';
 	    	  // document.forms[0].elements['bean.tot_st_amt'].value='0.00';
    		}
    	
    	
    	
    } 	
    function enableDisableTDSDiv()
    {
    	var val =document.forms[0].elements['detailBean.tds_appli_flag'].value;
     	var divId1 =document.getElementById("tds");
    	
       	if(val=='N')
    		{
       		  	divId1.style.display='none';
    		   	document.forms[0].elements['detailBean.tds'].value='0.00';
   	    	}
    	if(val=='Y')
    		{
    		   	divId1.style.display='inline-block';
				document.forms[0].elements['detailBean.tds'].value='0.00';
    		}
    } 	
	</script>
</body>
</html>