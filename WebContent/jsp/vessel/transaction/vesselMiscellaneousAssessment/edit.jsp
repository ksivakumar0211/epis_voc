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
	<s:form action="VesselMiscellaneousAssessmentAction"  method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="pageName" value="edit" />
		<s:hidden name="bean.misc_cfs_no" />
			
	
		<table>		
		<!-- R0 Start -->
			<tr>
			 <td><g:Fieldlabel text="Assessment No" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.misc_cfs_no" /> 
					<s:textfield name="bean.misc_cfs_no" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
		<!-- R0 End -->		
			<!-- R1 Start -->
			<tr>
			<td width="150"><g:Fieldlabel text="Marine/Traffic Flag" isRequired="true" /></td>
			<td width="350">
					<s:fielderror fieldName="bean.marine_trafic_flag" /> 
					<s:select name="bean.marine_trafic_flag" label="Billing Mode"
						list="marineTrafficFlagDesc" listKey="key" listValue="value" headerKey="M" onchange="changeStatus();makeBlank();enableDisable();" />
				</td>
				<td><g:Fieldlabel text="CFS Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.misc_cfs_dt_s" /> 
					<s:textfield name="bean.misc_cfs_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<%-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.misc_cfs_dt_s',true,'dd-mm-yyyy')">--%>
				</td>
	
 		</tr>
		<tr>
			
			    <td id="marine" width="150"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
			    <td id="trafic" width="150"><g:Fieldlabel text="Vessel No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
					<g:Lookup 
							  lookupID="lookUpVesselNumber"
					          fieldNames="vessel_no,vesselName,mvMtFlag,vcn,grt,nrt,loa,voyagestatus"
							  columnNames="Vessel No,Vessel Name,MV/MT Flag,VCN"
						      textFieldNames="bean.vessel_no,bean.vesselName,bean.mvMtFlag,bean.vcn,bean.grt,bean.nrt,bean.loa,bean.voyagestatus,bean.agent,bean.agent_cd,bean.agent_cat,bean.gl_code,bean.glDesc"
						      actionName="VesselMiscellaneousAssessmentAction.action" 
						      task="lookUpVesselNumber" 
							  lookupTitle="Vessel No"
						      height="200"
						      width="700"
						      paramFieldNames="Marine/Traffic Flag"
						      paramLists="bean.marine_trafic_flag"
						/>
				</td>
			    <td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vesselName" /> 
					<s:textfield name="bean.mvMtFlag" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:textfield name="bean.vesselName" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				</tr>
				<tr>
				 <td><g:Fieldlabel text="VCN" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
			    <td><g:Fieldlabel text="GRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.grt" /> 
					<s:textfield name="bean.grt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="NRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.nrt" /> 
					<s:textfield name="bean.nrt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					
				</td>
				<td><g:Fieldlabel text="LOA" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.loa" /> 
					<s:textfield name="bean.loa" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
			</tr>
			<tr>
			  
				<td><g:Fieldlabel text="Voyage Status" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.voyagestatus" /> 
				    <s:textfield name="bean.voyagestatus" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.agent" /> 
					<s:textfield name="bean.agent" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:textfield name="bean.agent_cd" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:textfield name="bean.agent_cat" size="3" readonly="true" cssClass="readOnlyTextBox" /> 
					<g:Lookup 
							  lookupID="lookUpAgentM"
					          fieldNames="agent,agent_cd,agent_cat"
							  columnNames="Agent,Agent Code,Agent Category"
						      textFieldNames="bean.agent,bean.agent_cd,bean.agent_cat"
						      actionName="VesselMiscellaneousAssessmentAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
							  height="200"
						      width="400"
						      paramFieldNames="Vessel No,Marine/Traffic Flag"
						      paramLists="bean.vessel_no,bean.marine_trafic_flag"
						/>
					<br>
					<g:Lookup 
							  lookupID="lookUpAgentT"
					          fieldNames="agent,agent_cd,agent_cat"
							  columnNames="Agent,Agent Code,Agent Category"
						      textFieldNames="bean.agent,bean.agent_cd,bean.agent_cat"
						      actionName="VesselMiscellaneousAssessmentAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
							  height="200"
						      width="400"
						      isParamListsNullable="Y,N"
						      paramFieldNames="Vessel No,Marine/Traffic Flag"
						      paramLists="bean.vessel_no,bean.marine_trafic_flag"
						/>
				</td>
<%-- 	            <td><g:Fieldlabel text="Billing Mode" isRequired="true" /></td> --%>
				<td >
					<s:hidden name="bean.payment_mode_flag" value="P"/>
<%-- 					<s:fielderror fieldName="bean.billing_mode_flag" />  --%>
<%-- 					<s:select name="bean.billing_mode_flag" label="Billing Mode" --%>
<!-- 						list="billingModeFlagDesc" listKey="key" listValue="value" headerKey="E" disabled="true" -->
<!-- 					/> -->
				</td>
				</tr>
				<tr>
				 <td width="100"> <g:Fieldlabel text="Endorsement Applicable" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.endor_appli_flag" /> 
						<s:hidden name="bean.endor_appli_flag" /> 
						<s:checkbox name="bean.endor_appli_flag" disabled="true" />
						
				    </td>
				</tr>
			
    </table>
  
    <p>
    
	<table>
			
			   <tr>
			    </tr> 
		         <tr>
					
					<td width="150"> <g:Fieldlabel text="GL Code" isRequired="true" /></td>
						<td width="350">
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="8" readonly="true" cssClass="readOnlyTextBox" />
							<s:textfield name="bean.glDesc" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
							<g:Lookup 
								  lookupID="lookUpGlCdM"
						          fieldNames="gl_code,glDesc"
								  columnNames="GL Code,Description"
							      textFieldNames="bean.gl_code,bean.glDesc"
							      actionName="VesselMiscellaneousAssessmentAction.action" 
							      task="lookUpGlCd" 
								  lookupTitle="GL Code"
								  paramFieldNames="Vessel No"
								  paramLists="bean.vessel_no"
							      height="200"
							      width="700"
							/>
							<br>
							<g:Lookup 
								  lookupID="lookUpGlCdT"
						          fieldNames="gl_code,glDesc"
								  columnNames="GL Code,Description"
							      textFieldNames="bean.gl_code,bean.glDesc"
							      actionName="VesselMiscellaneousAssessmentAction.action" 
							      task="lookUpGlCd" 
								  lookupTitle="GL Code"
								  isParamListsNullable="Y"
								  paramFieldNames="Vessel No"
								  paramLists="bean.vessel_no"
								  height="200"
							      width="700"
							/>
						</td>
					
					<td width="90"> <g:Fieldlabel text="Service Date." isRequired="false" /></td>
					<td>
						<s:textfield name="bean.service_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					    <input type=button class=calB onclick="g_Calendar.show(event,'bean.service_dt_s',true,'dd-mm-yyyy')">
				    </td>
				    </tr>
				    <tr>
			        <%-- <td width="100"> <g:Fieldlabel text="Service Tax Applicable" isRequired="false" /></td> --%>
			        <td width="100"> <g:Fieldlabel id="stapp" text="Service Tax Applicable" isRequired="false" />
			  				 <g:Fieldlabel id="gstapp" text="GST Applicable" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.st_appli_flag" /> 
						<s:hidden name="bean.st_appli_flag" /> 
						<s:checkbox name="bean.st_appli_flag" disabled="true" />
<!-- 						onclick="callprocessForChkBox();calculateTotalAmt()" /> -->
						<s:hidden name="bean.tds_appli_flag" />
				    </td>
				    
<%-- 				    <td width="100"> <g:Fieldlabel text="TDS Applicable" isRequired="false" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="bean.tds_appli_flag" />  --%>
<%-- 							<s:checkbox name="bean.tds_appli_flag" onclick="callprocessForChkBox();" /> --%>
						
<!-- 				    </td> -->
				    
					
				</tr>
				<tr>
				
				 <td width="150"> <g:Fieldlabel text="Service Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.service_amt" /> 
						<s:textfield name="bean.service_amt" size="20" maxlength="11" cssClass="rightToLeft" />
<!-- 						onblur="callprocessForChkBox();calculateTotalAmt()" />  -->
<!-- 						<input type="button" name="button" value="Calculate" /> -->
<!-- 						onclick="callprocessForChkBox();calculateTotalAmt()" /> -->
				    </td>
				  </tr> 
		
				 <tr>   
				      <%-- <td width="150"> <g:Fieldlabel text="Service Tax Amount" isRequired="false" /></td> --%>
				    <td width="150"> 
				      		 <g:Fieldlabel id="st" text="Service Tax Amount" isRequired="false" />
			  				 <g:Fieldlabel id="sgst" text="SGST Amount" isRequired="false" />
			  		</td>
					<td>
						<s:fielderror fieldName="bean.st_amt" /> 
						<s:textfield name="bean.st_amt" size="20" maxlength="9" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					<!--  	<g:Fieldlabel text="(12%)" isRequired="false" /> -->
				    </td>
				    
				 </tr> 
				
		         <tr>
				    <%-- <td width="150"> <g:Fieldlabel text="Education Cess" isRequired="false" /></td> --%>
				    <td width="150"> 
				      		 <g:Fieldlabel id="educess" text="Education Cess" isRequired="false" />
			  				 <g:Fieldlabel id="cgst" text="CGST Amount" isRequired="false" />
			  		</td>
					<td>
						<s:fielderror fieldName="bean.edu_cess" /> 
						<s:textfield name="bean.edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				<tr>
				    <td width="150"> <g:Fieldlabel id="heducess" text="H Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.h_edu_cess" /> 
						<s:textfield id="hEduCess" name="bean.h_edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
				<tr>
				    <td width="150"> <g:Fieldlabel text="TDS" isRequired="false" /></td>
					<td>
						 <s:fielderror fieldName="bean.tds" /> 
						<s:textfield name="bean.tds" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
				
				 <tr>
				    <td width="150"> <g:Fieldlabel text="Penalty Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.penalty_amount" /> 
						<s:textfield name="bean.penalty_amount" size="20" maxlength="11" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						
				    </td>
					</tr>
					
			     <tr>   
				      <td width="150"> <g:Fieldlabel text="Total" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.tot_amt" /> 
						<s:textfield name="bean.tot_amt" size="20" maxlength="11" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						
				    </td>
				    
								
				</tr>
				
				 <tr>
				    <td width="150"> <g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.remarks" /> 
						<s:textarea name="bean.remarks" cols="20" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 100);" /> 
				    </td>
				 </tr>
			 </table>
		    
	
	<table width="100%">
	    	<tr align="right">
				<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.miscellaneouscharges.edit.save" buttonLabel="Save" />
				</td>
			</tr>
	</table>
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Miscellaneous Assessment Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	</s:form>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 	
	<jsp:include page="/jsp/common/footer.jsp" />
	<script>
	
	//calculateTotalAmt();
	changeStatus();
    enableDisable();
	
    
    function afterDateTimePicker(s)
	{
		if(s=='bean.service_dt_s')
		{
			var amt = document.getElementsByName('bean.service_amt')[0].value;
			if(amt!="")
			{
				callprocess();
			}
			
		}
		
		if(s=='bean.misc_cfs_dt_s')
		{
			var amt = document.getElementsByName('bean.service_amt')[0].value;
			var servDt = document.getElementsByName('bean.service_dt_s')[0].value;
			if(amt!="" && servDt!="")
				{
				calculateThroughAjax();
				}
		}
	}
    
    function calculateTotalAmt()
    {
    	var totAmtWitOutPenalty=document.forms[0].elements['bean.tot_amt'].value;
    	var penaltyAmt=document.forms[0].elements['bean.penalty_amount'].value;
    	var totAmt=parseFloat(totAmtWitOutPenalty)+parseFloat(penaltyAmt);
    	document.forms[0].elements['bean.tot_amt'].value=totAmt;
    }
    
    
	function enableDisable()
	{
		var flag=document.forms[0].elements['bean.marine_trafic_flag'].value;
		var marineId=document.getElementById('marine');
		var traficId=document.getElementById('trafic');
		
		if(flag=='M')
			{
			  marineId.style.display='inline-block';
			  traficId.style.display='none';
			  
			}
		else if(flag=='T')
			{
			    marineId.style.display='none';
			    traficId.style.display='inline-block';
			}
	}
	
    function callprocess()
    {
    	document.forms[0].elements['task'].value='populateCalculateDtl';
    	document.forms[0].submit();
    }
    
    function callprocessForChkBox()
    {
    	document.forms[0].elements['task'].value='populateCalculateDtlForChkBox';
    	document.forms[0].submit();
    }
    
    function changeStatus()
    {
    	var val =document.forms[0].elements['bean.marine_trafic_flag'].value;
    	
    	if(val=='M')
    	{
    		document.getElementById("b_lookUpAgentM").style.display='inline-block';
    		document.getElementById("b_lookUpAgentT").style.display='none';
    		
    		document.getElementById("b_lookUpGlCdM").style.display='inline-block';
    		document.getElementById("b_lookUpGlCdT").style.display='none';
       	}

    	else
    	{
    		document.getElementById("b_lookUpAgentT").style.display='inline-block';
    		document.getElementById("b_lookUpAgentM").style.display='none';
    		
    		document.getElementById("b_lookUpGlCdT").style.display='inline-block';
    		document.getElementById("b_lookUpGlCdM").style.display='none';
       	}
    }
    function makeBlank()
    {
    	document.forms[0].elements['bean.vessel_no'].value='';
    	document.forms[0].elements['bean.vesselName'].value='';
    	document.forms[0].elements['bean.mvMtFlag'].value='';
    	document.forms[0].elements['bean.vcn'].value='';
    	document.forms[0].elements['bean.grt'].value='';
    	document.forms[0].elements['bean.nrt'].value='';
    	document.forms[0].elements['bean.loa'].value='';
    	document.forms[0].elements['bean.voyagestatus'].value='';
    	document.forms[0].elements['bean.agent'].value='';
    	document.forms[0].elements['bean.agent_cd'].value='';
    	document.forms[0].elements['bean.agent_cat'].value='';
    	document.forms[0].elements['bean.gl_code'].value='';
    	document.forms[0].elements['bean.glDesc'].value='';
    	
    }
    
  //Added for GST Implementation 	
    stGstToggle();
        
        function stGstToggle()
        {
            var assessDt = document.forms[0].elements['bean.misc_cfs_dt_s'].value;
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
            	document.getElementById('gstapp').style.display="inline-block";
            	document.getElementById('stapp').style.display="none";
            	document.getElementById('sgst').style.display="inline-block";
            	document.getElementById('st').style.display="none";
            	document.getElementById('cgst').style.display="inline-block";
            	document.getElementById('educess').style.display="none";
            	document.getElementById('heducess').style.display="none";
            	document.getElementById('hEduCess').style.display="none";
            }
            else
            	{
            	document.getElementById('gstapp').style.display="none";
            	document.getElementById('stapp').style.display="inline-block";
            	document.getElementById('sgst').style.display="none";
            	document.getElementById('st').style.display="inline-block";
            	document.getElementById('cgst').style.display="none";
            	document.getElementById('educess').style.display="inline-block";
            	document.getElementById('heducess').style.display="inline-block";
            	document.getElementById('hEduCess').style.display="inline-block";
            	}
    	}   
    
	</script>
</body>
</html>