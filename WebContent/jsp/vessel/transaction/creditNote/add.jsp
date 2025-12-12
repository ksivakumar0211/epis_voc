<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
String creditnote=(String)request.getSession().getAttribute("_CreditNoteADD");
System.out.println("creditnote : "+creditnote);
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="CreditNoteAction" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<input type="hidden" name="bean.credit_note_no" value="<%=creditnote %>" />
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%;background-color: #F5FBFB;'>
	<table>
		<tr>
		   <td width = "120"><g:Fieldlabel text="Marine/Traffic" isRequired="true" /></td>
			<td width = "300">
			    <s:fielderror fieldName="bean.marine_trafic_flag" /> 
				<s:select name="bean.marine_trafic_flag" label="marine_trafic_flag"
						list="marineTraficFlag" listKey="key" listValue="value" headerKey="Y" onchange="refresh();"
					/>
			</td>
		</tr>
	</table>
	</div>
 <p>
	<!--  <H2>Header</H2>-->
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%;'>
	<table>
		<!-- R1 Start -->
		<tr>
			<td width = "120">
					<div id="mandatoryId"><g:Fieldlabel text="Vessel No" isRequired="true"/></div>
					<div id="nonMandatoryId"><g:Fieldlabel text="Vessel No" isRequired="false"/></div>
			</td>
			<td width = "300">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/>
				<g:Lookup 
							  lookupID="lookUpVesselNumber"
					          fieldNames="vessel_no,vessel_name,mv_mt_flag,vcn,grt,nrt,loa,voyagestatus,agent,party_cd,agent_category,account_no"
							  columnNames="Vessel No,Vessel Name,MV/MT Flag,VCN"
						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.mv_mt_flag,bean.vcn,bean.grt,bean.nrt,bean.loa,bean.voyagestatus,bean.agent,bean.party_cd,bean.agent_category"
						      actionName="CreditNoteAction.action" 
						      task="lookUpVesselNumber" 
							  lookupTitle="Vessel No"
						      height="200"
						      width="700"
						      paramFieldNames="Marine/Traffic"
						      paramLists="bean.marine_trafic_flag"
				/>	         
				
								
			</td>
			
			<td width = "120"><g:Fieldlabel text="Vessel Name" /></td>
			<td width = "300">
				<s:textfield name="bean.mv_mt_flag" size="3" readonly="true" cssClass="readOnlyTextBox"/>
				<s:textfield name="bean.vessel_name" size="30" readonly="true" cssClass="readOnlyTextBox"/>
				
			</td>
			
			</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->		
		<tr>
		<td width = "120"><g:Fieldlabel text="VCN" isRequired="false"/></td>
		<td width = "300">
			<s:fielderror fieldName="bean.vcn" /> 
				<s:textfield name="bean.vcn" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/></td>
			
			
			<td width = "120"><g:Fieldlabel text="Voyage Status"/></td>
			<td width = "300">
			<s:fielderror fieldName="bean.voyagestatus" /> 
				<s:textfield name="bean.voyagestatus" size="30" readonly="true" cssClass="readOnlyTextBox"/> 			     
			</td>
			</tr>
		<!-- R2 End -->
		
		<!-- R3 Start -->		
		<tr>
		<td width = "120"><g:Fieldlabel text="NRT" isRequired="false"/></td>
		<td width = "300">
			<s:fielderror fieldName="bean.nrt" /> 
				<s:textfield name="bean.nrt" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/></td>
			
			
			<td width = "120"><g:Fieldlabel text="GRT"/></td>
			<td width = "300">
			<s:fielderror fieldName="bean.grt" /> 
				<s:textfield name="bean.grt" size="30" readonly="true" cssClass="readOnlyTextBox"/> 			     
			</td>
			</tr>
		<!-- R3 End -->
		
		<!-- R4 Start -->	
		<tr>
			<td width = "120"><g:Fieldlabel text="LOA"/></td>
			<td width = "300">
			<s:fielderror fieldName="bean.loa" /> 
			<s:textfield name="bean.loa" size="30" readonly="true" cssClass="readOnlyTextBox"/> 			     
			</td>
		
			<td width = "120"><g:Fieldlabel text="Agent" isRequired="true"/></td>
			<td width = "400">
			    <s:fielderror fieldName="bean.agent" /> 
			    <s:textfield name="bean.party_cd" size="10"readonly="true" cssClass="readOnlyTextBox"/> 
				<s:textfield name="bean.agent" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:textfield name="bean.agent_category" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
				<!--  account_no added by Sumoy -->
				<g:Lookup 
							  lookupID="lookUpAgentM"
					          fieldNames="party_cd,agent,agent_category,account_no"
							  columnNames="Agent Code,Agent,Agent Category"
						      textFieldNames="bean.party_cd,bean.agent,bean.agent_category"
						      actionName="CreditNoteAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
							  height="200"
						      width="700"
						      paramFieldNames="Marine/Traffic,Vessel No"
						      paramLists="bean.marine_trafic_flag,bean.vessel_no"
				/>	
				<br>
				<g:Lookup 
							  lookupID="lookUpAgentT"
					          fieldNames="party_cd,agent,agent_category,account_no"
							  columnNames="Agent Code,Agent,Agent Category"
						      textFieldNames="bean.party_cd,bean.agent,bean.agent_category"
						      actionName="CreditNoteAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
							  height="200"
						      width="700"
						      isParamListsNullable="Y,N"
						      paramFieldNames="Marine/Traffic,Vessel No"
						      paramLists="bean.marine_trafic_flag,bean.vessel_no"
				/>	
				 
				
			</td>
		</tr> 	
		<!-- R4 End -->
		
		<!-- R5 Start -->	
		<tr>
			<td><g:Fieldlabel text="Income Code" isRequired="true"/></td>
			<td>
			    <s:fielderror fieldName="bean.gl_description" /> 
				<s:textfield name="bean.gl_description" size="25" readonly="true" cssClass="readOnlyTextBox"/>
				<s:textfield name="bean.gl_code" size="8" readonly="true" cssClass="readOnlyTextBox"/>
				<g:Lookup 
							  lookupID="lookUpglcode"
					          fieldNames="gl_description,gl_code"
							  columnNames="Income Description,Income Code"
						      textFieldNames="bean.gl_description,bean.gl_code"
						      actionName="CreditNoteAction.action" 
						      task="lookUpglcode" 
							  lookupTitle="Income Code"
							  height="200"
						      width="700"
				/>	
				
				 
			</td>
			<td><g:Fieldlabel text="Reason" /></td>
			<td>
			    <s:fielderror fieldName="bean.remarks" /> 
				<s:textarea name="bean.remarks" cols="20" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 100);" />
			</td>

		</tr>
		<!-- R5 End -->	
		
		<!-- R6 Start -->	
		<tr>
			<td><g:Fieldlabel text="GST Applicable" /></td>
			<td>
			    <s:fielderror fieldName="bean.st_applicable" /> 
				<s:select name="bean.st_applicable" label="st_applicable"
						list="stApplicable" listKey="key" listValue="value" headerKey="Y" onchange="enableDisableAmtDiv();"
					/>
			</td>
		<%--	<td><g:Fieldlabel text="TDS Applicable" /></td>
			<td>
			    <s:fielderror fieldName="bean.tds_applicable" /> 
				 		<s:select name="bean.tds_applicable" label="tds_applicable"
						list="tdsApplicable" listKey="key" listValue="value" headerKey="Y" onchange="enableDisableAmtDiv();"
					/> --%><s:hidden name="bean.tds_applicable" value="Y" />
		<%--	</td> --%>
        </tr>
		<!-- R6 End -->	
	</table>	
	</div>
	<p>
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%;'>
	<table>
		<!-- R6 Start -->	
		<tr>
			<td width = "150"><g:Fieldlabel text="Amount"/></td>
			<td width = "500">
				<s:fielderror fieldName="bean.credit_note_amt" /> 
				<s:textfield name="bean.credit_note_amt" size="30" maxlength="15" onchange="pressCalculate();" cssClass="rightToLeft" OnFocus="focusTest(this); return false;" /> 
				<input type="button" class="button_example" size="30" value="Calculate"  onclick="calculate();"/>			     
			</td>
		</tr>
	 </table>
		<div id="stamt">
				<table>
				<tr>
					<td width = "150"><g:Fieldlabel text="SGST Amount"/></td>
					<td width = "300">
					    <s:fielderror fieldName="bean.st_amt" /> 
						<s:textfield name="bean.st_amt" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
						
					</td>
				</tr> 
				<tr>
					<td width = "150"><g:Fieldlabel text="CGST Amount"/></td>
					<td width = "300">
					    <s:fielderror fieldName="bean.edu_cess" /> 
						<s:textfield name="bean.edu_cess" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
						
					</td>
				</tr>
				<%-- <tr>
					<td width = "150"><g:Fieldlabel text="H Education Cess"/></td>
					<td width = "300">
					    <s:fielderror fieldName="bean.h_edu_cess" /> 
						<s:textfield name="bean.h_edu_cess" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
						
					</td>
				</tr>  --%>
				</table>
		</div>
	   <br>
		<div id="tdsamt">
				<table>
					<tr>
						<td width = "150"><g:Fieldlabel text="TDS"/></td>
						<td width = "300">
						    <s:fielderror fieldName="bean.tds_amt" /> 
							<s:textfield name="bean.tds_amt" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
							
						</td>
					</tr> 
				</table>
		</div>
		<table>
					<tr>
						<td width = "150"><g:Fieldlabel text="Total"/></td>
						<td width = "300">
						    <s:fielderror fieldName="bean.grand_tot_amt" /> 
							<s:textfield name="bean.grand_tot_amt" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
							
						</td>
					</tr>
				
			 </table>		
	</div>	
	
	<!-- *** Header Ends Here *** -->

	
	
	
	
	
	<table width=100% >
		<tr>
			<td align=right>
				  <table width="100%">
	               <tr>
	                  <td align="center">
	                    <%
	                    if(creditnote==null || creditnote.equals("null"))
	                    {
	                    %>
	                    <input id="_submitButton" name="_submitButton" type="submit"  class="button_example" value="Save" onclick="this.disabled=true;this.form.submit();">
	                    <%
	                    }else {
	                    	 request.setAttribute("_CreditNoteADD", creditnote);  
	                    %>
	                    <s:submit cssClass="button_example" value="Print Report" onclick="this.disabled=true;document.forms[0].elements['task'].value='printReport';document.forms[0].submit();"/>
	                    <%
	                    }
	                    %>
	                 </td>
	              </tr>
	            </table>
			</td>
			
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Credit Note Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
	<script>
	 enableDisableAmtDiv();
	 enableVesselNoOnTrafficMarineFlag();
	 changeStatus();
	// focusTest(el);
	 function focusTest(el)
	 {
	    el.select();
	 }
	    function changeStatus()
	    {
	    	var val =document.forms[0].elements['bean.marine_trafic_flag'].value;
	    	
	    	if(val=='M')
	    	{
	    		document.getElementById("b_lookUpAgentM").style.display='inline-block';
	    		document.getElementById("b_lookUpAgentT").style.display='none';
	    		
	    		/* document.getElementById("b_lookUpGlCdM").style.display='inline-block';
	    		document.getElementById("b_lookUpGlCdT").style.display='none'; */
	       	}

	    	else
	    	{
	    		document.getElementById("b_lookUpAgentT").style.display='inline-block';
	    		document.getElementById("b_lookUpAgentM").style.display='none';
	    		
	    		/* document.getElementById("b_lookUpGlCdT").style.display='inline-block';
	    		document.getElementById("b_lookUpGlCdM").style.display='none'; */
	       	}
	    	
	    }
	 function enableVesselNoOnTrafficMarineFlag()
	 {
		 var flag =document.forms[0].elements['bean.marine_trafic_flag'].value; 
		 var divId1 =document.getElementById("mandatoryId");
	     var divId2 =document.getElementById("nonMandatoryId");
	    	     
	     if(flag=="T")
	    	 {
	    	   	  divId1.style.display='none';
	    	   	  divId2.style.display='inline-block';
	    	   	
     		  	 
	    	 }
	     else
	    	 {
	    		 divId1.style.display='inline-block';
   		  		 divId2.style.display='none';
   		   		
   		  	     
	    	 }
	 }
	 function refresh()
	 {
		 document.forms[0].elements['task'].value='add';
		 document.forms[0].submit();
	 }
	 function pressCalculate()
	 {
		 calculate();
	 }
	function calculate()
	{
		 decallowed = 2;  
		 var credit_note_amt =document.forms[0].elements['bean.credit_note_amt'].value;
	     var st_applicable =document.forms[0].elements['bean.st_applicable'].value;
	     var tds_applicable =document.forms[0].elements['bean.tds_applicable'].value;
	     
	     if(st_applicable=='N')tds_applicable='N';
	    
	     if (isNaN(credit_note_amt) || credit_note_amt == "")
	     {
	       alert("Not a valid number.try again.");
	       document.forms[0].elements['bean.credit_note_amt'].value='0.00';
	    	  enableDisableAmtDiv();
	       return;
	     }
	     else
	     {
		      if (credit_note_amt.indexOf('.') == -1) credit_note_amt += ".";
		      dectext = credit_note_amt.substring(credit_note_amt.indexOf('.')+1, credit_note_amt.length);
	
		      if (dectext.length > decallowed)
		      {  
		         alert ("Enter a number with up to " + decallowed + "decimal places. try again.");
		         enableDisableAmtDiv();
		         return;
		      }
	     }
    	 
    	if(credit_note_amt==''|| credit_note_amt=='0.00')
		{
		   alert("Please enter Amount field First :");
		   return;
		}
		 if(st_applicable=='N' && tds_applicable=='N')
			 {
			   credit_note_amt=parseFloat(credit_note_amt);
			   document.forms[0].elements['bean.credit_note_amt'].value=credit_note_amt.toFixed(2); 
			   document.forms[0].elements['bean.grand_tot_amt'].value=credit_note_amt.toFixed(2);
			   return;
			 }
		  var sendData = { task: "calculation", credit_note_amt: credit_note_amt,st_applicable: st_applicable};			
			$.post("CreditNoteAction.action", sendData,
					   function(data) {
				        var obj = jQuery.parseJSON(data);
				       // alert(obj);
				        if(st_applicable=='Y')
				        	{
				        	  credit_note_amt=parseFloat(credit_note_amt);
				        	  document.forms[0].elements['bean.credit_note_amt'].value=credit_note_amt.toFixed(2); 
				        	  var servicetax =obj[0][0];
				        	  servicetax=parseFloat(servicetax);
				        	  document.forms[0].elements['bean.st_amt'].value=servicetax.toFixed(2);
				        	  var educess =obj[0][1];
				        	  educess=parseFloat(educess);
				        	  document.forms[0].elements['bean.edu_cess'].value=educess.toFixed(2);
				        	  if(tds_applicable=='Y')
				        		  {
					        		  var tds =obj[0][3];
						        	  tds=parseFloat(tds);
						        	  document.forms[0].elements['bean.tds_amt'].value=tds.toFixed(2);
				        		  }
				        	  
				        	  //var heducess =obj[0][2];
				        	  //heducess=parseFloat(heducess);
				        	 // document.forms[0].elements['bean.h_edu_cess'].value=heducess.toFixed(2);
				        	  var totamt =obj[0][4];
				        	  totamt=parseFloat(totamt);
				        	  document.forms[0].elements['bean.grand_tot_amt'].value=totamt.toFixed(2);
				        	 
				        	}
				        else {
				        	  credit_note_amt=parseFloat(credit_note_amt);
				        	  document.forms[0].elements['bean.credit_note_amt'].value=credit_note_amt.toFixed(2); 
				        	  var tds =obj[0][3];
				        	  tds=parseFloat(tds);
				        	  document.forms[0].elements['bean.tds_amt'].value=tds.toFixed(2);
				        	  var totamt =obj[0][4];
				        	  totamt=parseFloat(totamt);
				        	  document.forms[0].elements['bean.grand_tot_amt'].value=totamt.toFixed(2);
				        	 
				             }
			     return;						     
	});
	}
	
	 function enableDisableAmtDiv()
	    {
	    	var val =document.forms[0].elements['bean.st_applicable'].value;
	    	var val2 =document.forms[0].elements['bean.tds_applicable'].value;
	       	var divId1 =document.getElementById("stamt");
	    	var divId2 =document.getElementById("tdsamt");
	    	    	
	       	if(val=='N'&& val2=='Y')
	    		{
	       		   divId1.style.display='none';
	       		   divId2.style.display='inline-block';
	    		 //  item1.style.display='none';
	    		   document.forms[0].elements['bean.credit_note_amt'].value='0.00';
	   	    	   document.forms[0].elements['bean.tds_amt'].value='0.00';
	   	    	   document.forms[0].elements['bean.grand_tot_amt'].value='0.00';
	    		   document.forms[0].elements['bean.st_amt'].value='';
	   	    	   document.forms[0].elements['bean.edu_cess'].value='';
	   	    	   //document.forms[0].elements['bean.h_edu_cess'].value='';
	   	    	  // document.forms[0].elements['bean.tot_st_amt'].value='';
	   	          
	    		   
	    		}
	       	else if(val=='Y' && val2=='N')
	    		{
	    		   divId1.style.display='inline-block';
	    		   divId2.style.display='none';
	    		   
	  		     //  item1.style.display='inline-block';
	  		       document.forms[0].elements['bean.credit_note_amt'].value='0.00';
	   	    	  // document.forms[0].elements['bean.tds_amt'].value='0.00';
	   	    	   document.forms[0].elements['bean.grand_tot_amt'].value='0.00';
	  		       document.forms[0].elements['bean.st_amt'].value='0.00';
	 	    	   document.forms[0].elements['bean.edu_cess'].value='0.00';
	 	    	  // document.forms[0].elements['bean.h_edu_cess'].value='0.00';
	 	    	  // document.forms[0].elements['bean.tot_st_amt'].value='0.00';
	    		}
	    	
	       	else if(val=='Y' && val2=='Y')
	       		{
	       		   divId1.style.display='inline-block';
	       		   divId2.style.display='inline-block';
	    		 //  item1.style.display='none';
	    		   document.forms[0].elements['bean.credit_note_amt'].value='0.00';
	   	    	   document.forms[0].elements['bean.tds_amt'].value='0.00';
	   	    	   document.forms[0].elements['bean.grand_tot_amt'].value='0.00';
	    		   document.forms[0].elements['bean.st_amt'].value='0.00';
	   	    	   document.forms[0].elements['bean.edu_cess'].value='0.00';
	   	    	  // document.forms[0].elements['bean.h_edu_cess'].value='0.00';
	   	    	  // document.forms[0].elements['bean.tot_st_amt'].value='';
	       		}
	    	
	       	else if(val=='N' && val2=='N')
    		{
    		   divId1.style.display='none';
    		   divId2.style.display='none';
    	
    		}
	    	
	    } 
	 
	/* function enableDisable()
	 {
		 var val =document.forms[0].elements['bean.tds_applicable'].value;
		 var divId1 =document.getElementById("tdsamt");
		 
			if(val=='N')
    		{
       		   divId1.style.display='none';
    		   document.forms[0].elements['bean.credit_note_amt'].value='0.00';
   	    	   document.forms[0].elements['bean.tds_amt'].value='';
   	    	   document.forms[0].elements['bean.grand_tot_amt'].value='0.00';
    		  
    		}
    	if(val=='Y')
    		{
    		   divId1.style.display='inline-block';
  		       document.forms[0].elements['bean.credit_note_amt'].value='0.00';
   	    	   document.forms[0].elements['bean.tds_amt'].value='0.00';
   	    	   document.forms[0].elements['bean.grand_tot_amt'].value='0.00';
  		     }
		 
	 }*/
	
	</script>
</body>
		
	

</html>
