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
	<s:form action="VesselSailOutAction" method="POST">
		<s:hidden name="task" value="vesselSailOutSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<!-- Priyanka added as per instruction of suvashish da @ 03.04.2013 -->
		<s:hidden name="bean.zone_id" />
	<div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:175px;background-color: #F5FBFB;'>
	<table>
		<!-- 1 -->
		<tr>
			<td><g:Fieldlabel text="Vessel No." isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="12" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
				<%
		 String pagename= (String)request.getSession().getAttribute("PAGE");
		if(pagename==null || pagename.equals("add"))
		{
	   %>
<!-- Priyanka commented for removing bug -->
<%-- 				<g:Lookup  --%>
<!-- 							  lookupID="lookUpVesselNumber" -->
<!-- 					          fieldNames="vessel_no,vessel_name,calinv_vcn,mv_mt_flagDesc,agent_name,bound_to,port_clr_to,grt,nrt,no_of_crew,captain_name,clearanceDate_s,party_cd,mv_mt_flag" -->
<!-- 							  columnNames="Vessel No.,Vessel Name,VCN,MV/MT,Agent,GRT,NRT" -->
<!-- 						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.calinv_vcn,bean.mv_mt_flagDesc,bean.agent_name,bean.bound_to,bean.port_clr_to,bean.grt,bean.nrt,bean.no_of_crew,bean.captain_name,bean.clearanceDate_s,bean.party_cd,bean.mv_mt_flag" -->
<!-- 						      actionName="VesselSailOutAction.action"  -->
<!-- 						      task="lookUpVesselNumber"  -->
<!-- 							  lookupTitle="Vessel No." -->
<!-- 						      height="200" -->
<!-- 						      width="900" -->
<!-- 						/> -->
<!-- Priyanka added for removing bug -->

<%-- 					<g:Lookup --%>
<!-- 							  lookupID="lookUpVesselNumber" -->
<!-- 					          fieldNames="vessel_no,vessel_name,calinv_vcn,mv_mt_flag,agent_name,grt,nrt,port_clr_to,no_of_crew,captain_name,clearanceDate_s,party_cd,mv_mt_flag" -->
<!-- 							  columnNames="Vessel No.,Vessel Name,VCN,MV/MT,Agent,GRT,NRT" -->
<!-- 						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.calinv_vcn,bean.mv_mt_flag,bean.agent_name,bean.grt,bean.nrt,bean.port_clr_to,bean.no_of_crew,bean.captain_name,bean.clearanceDate_s,bean.party_cd,bean.mv_mt_flagDesc" -->
<!-- 						      actionName="VesselSailOutAction.action"  -->
<!-- 						      task="lookUpVesselNumber"  -->
<!-- 							  lookupTitle="Vessel No." -->
<!-- 						      height="200" -->
<!-- 						      width="900" -->
<!-- 						/> -->

<!-- Priyanka added as per instruction of suvashis da @ 02.07.2013 -->
<g:Lookup
		  lookupID="lookUpVesselNumber"
          fieldNames="vessel_no,vessel_name,calinv_vcn,mv_mt_flag,agent_name,grt,nrt,port_clr_to,no_of_crew,captain_name,clearanceDate_s,party_cd,mv_mt_flag"
		  columnNames="Vessel No.,Vessel Name"
	      textFieldNames="bean.vessel_no,bean.vessel_name,bean.calinv_vcn,bean.mv_mt_flag,bean.agent_name,bean.grt,bean.nrt,bean.port_clr_to,bean.no_of_crew,bean.captain_name,bean.clearanceDate_s,bean.party_cd,bean.mv_mt_flagDesc"
	      actionName="VesselSailOutAction.action" 
	      task="lookUpVesselNumber" 
		  lookupTitle="Vessel No."
	      height="400"
	      width="600"
/>


			<%
			}
		    %>
			</td>
			
			<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.vessel_name" /> 
			    <s:textfield name="bean.mv_mt_flag" size="5" readonly="true" cssClass="readOnlyTextBox"/>
			    <s:textfield name="bean.vessel_name" size="20" readonly="true" cssClass="readOnlyTextBox"/>
			    <s:hidden name="bean.mv_mt_flagDesc" />
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="VCN" isRequired="false" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.calinv_vcn" /> 
			    <s:textfield name="bean.calinv_vcn" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			   
			</td>
			<!-- Achintya Start - 04032013 
			 Type of Change: This field should be before Vessel Name, as per mail from Suvasis Da. -->
			<!-- 
			<td><g:Fieldlabel text="MT/MV" isRequired="false" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.mv_mt_flagDesc" /> 
			    <s:textfield name="bean.mv_mt_flagDesc" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
			    <s:hidden name="bean.mv_mt_flag"  />
			</td>	
			-->		
			<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
			<td >
				<s:fielderror fieldName="bean.agent_name" />
				<s:textfield name="bean.agent_name" size="20" readonly="true" cssClass="readOnlyTextBox" />	
                <s:hidden name="bean.party_cd"  /> 
			</td>			
		</tr>
		<tr>					
			<!-- Achintya Start - 04032013 
			 Type of Change: Hide the field, as per mail from Suvasis Da. -->
			<!-- 
			<td><g:Fieldlabel text="Bound To" isRequired="false" /></td>
			<td >
				<s:fielderror fieldName="bean.bound_to" />
				<s:textfield name="bean.bound_to" size="20" readonly="true" cssClass="readOnlyTextBox" />					 
			</td>
			 -->
			 
			 <!-- Achintya End - 04032013 -->
	    </tr>
	    <tr>	
	    	<!-- Achintya Start - 04032013 
			 Type of Change: Hide the field, as per mail from Suvasis Da. -->
			<!-- 	
			<td><g:Fieldlabel text="Port Cleared To" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.port_clr_to" />
				<s:textfield name="bean.port_clr_to" size="20" readonly="true" 
					         cssClass="readOnlyTextBox"  />					 
			</td>
			-->
			<s:hidden name="bean.port_clr_to" />
			<!-- Achintya End - 04032013 -->
			
			<td><g:Fieldlabel text="GRT" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.grt" />
				<s:textfield name="bean.grt" size="5" readonly="true" 
					         cssClass="readOnlyTextBox" />					 
			</td>	
			<td><g:Fieldlabel text="NRT" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.nrt" />
				<s:textfield name="bean.nrt" size="5" readonly="true" 
					         cssClass="readOnlyTextBox"  />					 
			</td>	
		</tr>
		<tr>	
			<!-- Achintya Start - 04032013 
			 Type of Change: Hide the field, as per mail from Suvasis Da. -->
			<!-- 
			<td><g:Fieldlabel text="No Of Crew" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.no_of_crew" />
				<s:textfield name="bean.no_of_crew" size="5" readonly="true" 
					         cssClass="readOnlyTextBox" />					 
			</td>
			-->
			<s:hidden name="bean.no_of_crew" />
			<!-- Achintya End - 04032013 -->
	   </tr>
	   <tr>	
	   		<!-- Achintya Start - 04032013 
			 Type of Change: Hide the field, as per mail from Suvasis Da. -->
			<!-- 
	     	<td><g:Fieldlabel text="Captain Name" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.captain_name" />
				<s:textfield name="bean.captain_name" size="20" readonly="true" 
					         cssClass="readOnlyTextBox" />					 
			</td>
			-->
			<s:hidden name="bean.captain_name" />
			<!-- Achintya End - 04032013 --> 
			
			<td><g:Fieldlabel text="Clearance Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.clearanceDate_s" />
				<s:textfield name="bean.clearanceDate_s" size="20" readonly="true" 
					         cssClass="readOnlyTextBox" />					 
			</td>
			
			<td><g:Fieldlabel text="Sailed Out Date" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sailed_date_s" />
				<s:textfield name="bean.sailed_date_s" size="17" onblur='check_date(this,16)' />
				<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<!-- 				readonly="true" cssClass="readOnlyTextBox" />					  -->
<!-- 				<input type=button class=calB  -->
<!-- 				onclick="g_Calendar.show(event,'bean.sailed_date_s',true,'dd-mm-yyyy')"> -->
			</td>	
		</tr>
		<tr>
		   
	       <td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
			<td >
				<s:fielderror fieldName="bean.bound_to" />
				<s:textarea name="bean.bound_to" cols="20" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
			</td>
		
		</tr>
		
	</table>
	</div>
	<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.vesselSailOut.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		
		</table>	
		<%
		 pagename= (String)request.getSession().getAttribute("PAGE");
		if(pagename==null || pagename.equals("add"))
		{
	   %>
		<g:Grid tableLabel="Vessel Sail Out added by this user after his/her last login :"
					
			        fieldNames="vessel_no,calinv_vcn,sailed_date_s"
					columnNames="Vessel No.,VCN,Sailed Out Date"
					columnLengths="10,10,10"
					hyperLinkdField="vessel_no" 
					primaryKeys="vessel_no"
					actionName="VesselSailOutAction.action" 
					task="edit" 
								
											
			/>
			
			<%
		    }
			%>
			
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Vessel Sail Out Show Page" 
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="120" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>
</body>
<script type="text/javascript">

 $(document).ready(function(){

	//setAutoComplete('ContainerGateInAction.action','lookupFromLocation','',0, ',170', null);
	setAutoComplete('VesselSailOutAction.action','lookUpAutoVslNo','bean.vessel_no,bean.vessel_name,bean.calinv_vcn,bean.mv_mt_flag,bean.agent_name,bean.grt,bean.nrt,bean.port_clr_to,bean.no_of_crew,bean.captain_name,bean.clearanceDate_s,bean.party_cd,bean.mv_mt_flagDesc',1, 'Vessel No,170,Vessel Name,170', null);
	
}); 

	/* Achintya Start - 23082013 
	Type of Change: Add the following method.
	Reason for Change: Validation Added on Vessel No. as per instruction of Suvasis Da 
	Issue ID : VS01AUG13_0013 */	
	function afterLookup(lookupID)
	{		
		if(lookupID != null && (lookupID == 'lookUpVesselNumber' || lookupID == 'lookup_bean.vessel_no'))
		{
			document.forms[0].elements['task'].value='isVslHaveValidClearanceCertificate';
			document.forms[0].submit();
		}			
	} 	
	/* Achintya End - 23082013 */
</script>
</html>
