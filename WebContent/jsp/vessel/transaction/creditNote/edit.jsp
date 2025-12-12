<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String flag=(String)request.getSession().getAttribute("SHOW");
%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="CreditNoteAction" method="POST">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.credit_note_no" />
	<s:hidden name="bean.credit_note_date" />
	<s:hidden name="bean.credit_note_date_s" />
	<s:hidden name="bean.tds_applicable" />
	<s:hidden name="bean.st_applicable" />
	<s:hidden name="bean.zone_id" />
	
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%;background-color: #F5FBFB;'>
	<table>
		<tr>
		    <td width = "120"><g:Fieldlabel text="Marine/Traffic" isRequired="true" /></td>
			<td width = "300">
			    <s:fielderror fieldName="bean.marine_trafic_flag" /> 
				<s:select name="bean.marine_trafic_flag" label="marine_trafic_flag"
						list="marineTraficFlag" listKey="key" listValue="value" headerKey="Y" 
					/>
			</td>
			<td width = "120"><g:Fieldlabel text="Refund&nbsp;Order&nbsp;No" isRequired="true" /></td>
			<td width = "300">
			    <s:fielderror fieldName="bean.refund_order_no" /> 
				<s:textfield name="bean.refund_order_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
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
			<td width = "120"><div id="mandatoryId"><g:Fieldlabel text="Vessel No" isRequired="true"/></div>
					          <div id="nonMandatoryId"><g:Fieldlabel text="Vessel No" isRequired="false"/></div>
			</td>
			<td width = "300">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/>
				    
				
								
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
			<%-- <td><g:Fieldlabel text="ST Applicable" /></td> --%>
			<!-- GST Toggle -->
			<td> 
				<!-- GST Toggle -->
		        <div id='magicDiv_option_div_N1' style='display:none'>	
          			<g:Fieldlabel text="Service Tax Applicable" isRequired="false" />
		        </div>
		        <div id='magicDiv_option_div_Y1' style='display:none'>	
		         	<g:Fieldlabel text="GST Applicable" isRequired="false" />
		        </div>
	          <!-- GST Toggle -->
			</td>
			<td>
			    <s:fielderror fieldName="bean.st_applicable" /> 
				<s:select name="bean.st_applicable" label="st_applicable"
						list="stApplicable" listKey="key" listValue="value" headerKey="Y"  disabled="true"
					/>
			</td>
		<%--	<td><g:Fieldlabel text="TDS Applicable" /></td>
			<td>
			    <s:fielderror fieldName="bean.tds_applicable" /> 
				 		<s:select name="bean.tds_applicable" label="tds_applicable"
						list="tdsApplicable" listKey="key" listValue="value" headerKey="Y" onchange="enableDisableAmtDiv();"
					/> --%><s:hidden name="bean.tds_applicable"/>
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
			<td width = "300">
				<s:fielderror fieldName="bean.credit_note_amt" /> 
				<s:textfield name="bean.credit_note_amt" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
						     
			</td>
		</tr>
	 </table>
		<div id="stamt">
				<table>
				<tr>
					<%-- <td width = "150"><g:Fieldlabel text="Service Tax Amount"/></td> --%>
					<td> 
	 				<!-- GST Toggle -->
			         <div id='magicDiv_option_div_N2' style='display:none'>	
			          <g:Fieldlabel text="Service Tax Amount" isRequired="false"  />
			          </div>
			         <div id='magicDiv_option_div_Y2' style='display:none'>	
			          <g:Fieldlabel text="CGST Amount" isRequired="false" />
			          </div>
			          <!-- GST Toggle -->
				      </td>
					<td width = "300">
					    <s:fielderror fieldName="bean.st_amt" /> 
						<s:textfield name="bean.st_amt" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
						
					</td>
				</tr> 
				<tr>
					<%-- <td width = "150"><g:Fieldlabel text="Education Cess"/></td> --%>
					<td> 
					 <!-- GST Toggle -->
			         <div id='magicDiv_option_div_N3' style='display:none'>	
			          <g:Fieldlabel text="Education Cess" isRequired="false"  />
			          </div>
			         <div id='magicDiv_option_div_Y3' style='display:none'>	
			          <g:Fieldlabel text="SGST Amount" isRequired="false" />
			          </div>
			          <!-- GST Toggle -->
				    </td>
					<td width = "300">
					    <s:fielderror fieldName="bean.edu_cess" /> 
						<s:textfield name="bean.edu_cess" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
						
					</td>
				</tr>
				<tr>
					<%-- <td width = "150"><g:Fieldlabel text="H Education Cess"/></td> --%>
					<td>
					<!-- GST Toggle -->
				     <div id='magicDiv_option_div_N4' style='display:none'>	
				      <g:Fieldlabel text="H Education Cess" isRequired="false" />
				      </div></td>
					<td>
					<div id='magicDiv_option_div_N5' style='display:none'>	
						<s:fielderror fieldName="bean.h_edu_cess" /> 
						<s:textfield name="bean.h_edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						</div>
					<!-- GST Toggle -->
				    </td>
					<%-- <td width = "300">
					    <s:fielderror fieldName="bean.h_edu_cess" /> 
						<s:textfield name="bean.h_edu_cess" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
						
					</td> --%>
				</tr> 
				</table>
		</div>
	   <p>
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
	   <%
		if(flag.equals("approve"))
		{
		%>
	  	<tr>
			<td align=right><g:SubmitButton buttonId="vessel.transaction.CreditNote.edit.save" buttonLabel="Approve"/></td>
		</tr>
		<%
		}
		%>	
		
		 <%
		if(flag.equals("approve"))
		{
		%>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Credit Note Approval Show" 
			                 task="show" />	          
			</td>
		</tr>
		
		<%
		}else if(flag.equals("show"))
		{
		%>	
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Credit Note Show" 
			                 task="show" />	          
			</td>
		</tr>
		<%} %>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
	<script>
	 enableDisableAmtDiv();
	 enableVesselNoOnTrafficMarineFlag();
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
   	    	   document.forms[0].elements['bean.h_edu_cess'].value='';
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
 	    	   document.forms[0].elements['bean.h_edu_cess'].value='0.00';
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
   	    	   document.forms[0].elements['bean.h_edu_cess'].value='0.00';
   	    	  // document.forms[0].elements['bean.tot_st_amt'].value='';
       		}
    	
       	else if(val=='N' && val2=='N')
		{
		   divId1.style.display='none';
		   divId2.style.display='none';
	
		}
    	
    } 
	
//    GST Toggle 
    
    toggleGST();
    
    function toggleGST() 
    {
        var assessDt = document.forms[0].elements['bean.credit_note_date_s'].value;
        var assessDate = assessDt.split('-');
        var yr = assessDate[2].split(' ');
        assessDt = new Date();
        assessDt.setFullYear(yr[0],assessDate[1]-1,assessDate[0]);
        var to_date ='30-06-2017';
        var toDate = to_date.split('-');
        to_date = new Date();
        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
        if (assessDt > to_date ) 
    	{
    		var elem = document.getElementById("magicDiv_option_div_N1");
    		elem.style.display = "none";
    		var elem = document.getElementById("magicDiv_option_div_Y1");
    		elem.style.display = "block";
    		
    		var elem = document.getElementById("magicDiv_option_div_N2");
    		elem.style.display = "none";
    		var elem = document.getElementById("magicDiv_option_div_Y2");
    		elem.style.display = "block";
    		
    		var elem = document.getElementById("magicDiv_option_div_N3");
    		elem.style.display = "none";
    		var elem = document.getElementById("magicDiv_option_div_Y3");
    		elem.style.display = "block";
    		
    		var elem = document.getElementById("magicDiv_option_div_N4");
    		elem.style.display = "none";
    		var elem = document.getElementById("magicDiv_option_div_N5");
    		elem.style.display = "none";
    		
    	}
    	else
    	{
    		
    		var elem = document.getElementById("magicDiv_option_div_Y1");
    		elem.style.display = "none";
    		var elem = document.getElementById("magicDiv_option_div_N1");
    		elem.style.display = "block";
    		
    		var elem = document.getElementById("magicDiv_option_div_Y2");
    		elem.style.display = "none";
    		var elem = document.getElementById("magicDiv_option_div_N2");
    		elem.style.display = "block";
    		
    		var elem = document.getElementById("magicDiv_option_div_Y3");
    		elem.style.display = "none";
    		var elem = document.getElementById("magicDiv_option_div_N3");
    		elem.style.display = "block";
    		
    		var elem = document.getElementById("magicDiv_option_div_N4");
    		elem.style.display = "block";
    		var elem = document.getElementById("magicDiv_option_div_N5");
    		elem.style.display = "block";
    	}
    }
	</script>
</body>
		
	

</html>
