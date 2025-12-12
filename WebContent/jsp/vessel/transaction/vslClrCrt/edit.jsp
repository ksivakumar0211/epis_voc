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
	<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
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
	<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
	<s:form action="VesselClearanceCertificateAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />			
		<s:hidden name="pageName" value="edit" />
		<s:hidden name="bean.zone_id" />
	<!--	<s:hidden name="bean.clr_certf_no" /> -->
		 <div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:50%;background-color: #F5FBFB;'>
		<table>	
		<tr>
		<td><g:Fieldlabel text="Certificate Number" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.clr_certf_no" /> 
							<s:textfield name="bean.clr_certf_no"  size="27" readonly="true" cssClass="readOnlyTextBox"/>
						</td> 
		   <td><g:Fieldlabel text="Revision Number" isRequired="false" /></td>
				<td>
				    
					<s:textfield name="bean.rev_no" size="5" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
		
		</tr>
		
		   <tr>
		<td><g:Fieldlabel text="Certificate Issue Date" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.clr_certf_dt_s" /> 
							<s:textfield name="bean.clr_certf_dt_s"  size="27" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
							 <input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.clr_certf_dt_s',true,'dd-mm-yyyy')">
						</td> 
				</tr>		
		
		<!-- R1 Start -->
		<tr>
		
		<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no"  readonly="true" size="24" cssClass="readOnlyTextBox" />
					
					</td>
					
					
				<s:hidden name="bean.calinv_vcn" />
<!-- 				</td> -->

		<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td width="350">
				<s:hidden name="bean.mv_mt_flag" />
				<s:fielderror fieldName="bean.vessel_name" />
				<s:select name="bean.mvMtFlagDesc" label="MV/MT"
						list="mtMvList" listKey="key" listValue="value" headerKey="V" disabled="true" />
					<s:textfield name="bean.vessel_name" size="22" maxlength="22"
						readonly="true" cssClass="readOnlyTextBox" 
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
		</tr>
		<!-- R1 End -->
		
		<tr>
			<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agentName" /> 
					<s:hidden name="bean.party_cd" /> 
					<s:textfield name="bean.agentName" size="22" maxlength="22" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
               <td><g:Fieldlabel text="Cargo/Ballast" isRequired="false" /></td>
				<td width="350"><s:fielderror fieldName="bean.cargo_ballast_flag" />
				
				<!-- Achintya Start - 23092013
				Type of Change: Block the following code for drop down and re-write it with an method(js method) call on onChange Event
				Reason for Change: To populate Cargo List field. (Refer to Issue ID: VS23SEP13_0030) -->
				
				<%-- <s:select name="bean.cargo_ballast_flag" label="Cargo/Ballast"
						list="cargoBallastDesc" listKey="key" listValue="value" headerKey="C"/> --%>
				<s:select name="bean.cargo_ballast_flag" label="Cargo/Ballast" 
				list="cargoBallastDesc" listKey="key" listValue="value" headerKey="C" onchange="makeBlank()" />				
				<!-- Achintya End - 23092013 -->
				 </td>
			
		</tr>
		
			<tr>
			<td width="150"><g:Fieldlabel text="Captain Name/Tindal" isRequired="false" /></td>
				<td width="350"><s:textfield name="bean.captain_name" size="30" maxlength="50"
						/></td>
				
			    <td><g:Fieldlabel text="GRT" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.grt" /> 
					<s:textfield name="bean.grt" size="30" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			
			<tr>
			
			
				<td><g:Fieldlabel text="NRT" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.nrt" /> 
					<s:textfield name="bean.nrt" size="22" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			<td><g:Fieldlabel text="LOA" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.loa" /> 
					<s:textfield name="bean.loa" size="30" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			<!-- R5 End -->
			
			<tr>
			<td><g:Fieldlabel text="Beam" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.beam" /> 
					<s:textfield name="bean.beam" size="22" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
			<td><g:Fieldlabel text="Anchorage Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.anchorage_dt_s" /> 
					<s:textfield name="bean.anchorage_dt_s" size="30" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
			  <td><g:Fieldlabel text="Berth Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.berth_dt_s" /> 
					<s:textfield name="bean.berth_dt_s" size="30" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				<td><g:Fieldlabel text=" Last Port of Call" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.lastportofcall" /> 
					<s:textfield name="bean.lastportofcall" size="30" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.bound_to"  />
				</td>
			
			</tr>
			
			<tr>
			
			
				<td><g:Fieldlabel text="Next Port of Call" isRequired="false" /></td>
				<td width="350"><s:fielderror fieldName="bean.nextportofcall" />
					<s:textfield name="bean.nextportofcall" size="30" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					<s:hidden name="manualPortCode"/>
					<s:hidden name="bean.port_clr_to" />
					
				  <!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 	  					<g:Lookup lookupID="lookupNextPortOfCall" --%>
<!-- 						fieldNames="port_nm,port_clr_to" -->
<!-- 						columnNames="Next Port of Call" -->
<!-- 						textFieldNames="bean.nextportofcall,bean.port_clr_to" -->
<!-- 						actionName="VesselClearanceCertificateAction.action"  -->
<!-- 						task="lookupNextPortOfCall" -->
<!-- 						lookupTitle="Port Name" height="250" width="300"  -->
<!-- 						paramFieldNames="Vessel No" -->
<!-- 						paramLists="bean.vessel_no" -->
									
<!-- 									/> -->
<!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
			
<!-- 			<input type="button"  -->
<!-- 	         onclick="loadLookup('VoyageRegApprAction.action?task=lookupPort','X,bean.nextportofcall,X,bean.port_clr_to,X')" value="...">	 -->
						
				<input type="button" 
			     onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.nextportofcall,X,bean.port_clr_to,X',null,this)" value="...">
							 
						
				</td>
			
			<td><g:Fieldlabel text="No of Crew" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.no_of_crew" /> 
					<s:textfield name="bean.no_of_crew" size="30" maxlength="3"/> 
				</td>	
			</tr>
			<!-- R6 Start -->
	<%-- 		<tr>
			
			
							
		<td><g:Fieldlabel text="Clearance Date" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.clearance_dt_s" /> 
							<s:textfield name="bean.clearance_dt_s" size="19" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.clearance_dt_s',true,'dd-mm-yyyy')">
						</td>
				
			</tr>--%>
		<s:hidden name="bean.marin_dues_flag" />	
			<tr>
<%-- 			     <td><g:Fieldlabel text="Marine Dues" isRequired="false" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 				    <s:fielderror fieldName="bean.marin_dues_flag" />  --%>
<%-- 					<s:select name="bean.marin_dues_flag" label="Active"
<%-- 						list="marineDueList" listKey="key" listValue="value" headerKey="N" disabled="true" /> --%>
<%-- 						 <s:hidden name="bean.marin_dues_flag" id="marin_dues_flag_id"/> --%>
<%-- 				   		 <s:textfield name="bean.marin_dues_flagDesc" size="30" readonly="true" cssClass="readOnlyTextBox"  id="marin_dues_flagDesc_id"/>  --%>
<!-- 				</td> -->
			<!-- Priyanka Starts -->
			<td><g:Fieldlabel text="Berth Hire Dues" isRequired="false" /></td>
			<td width="350">
			<s:textfield name="bean.berth_hire_dues" size="30" readonly="true" cssClass="readOnlyTextBox" />
			</td>	
				
			</tr>

			<tr>
			<td><g:Fieldlabel text="Validity Date" isRequired="false" /></td>
			<td width="350">
			<s:textfield name="bean.validity_dt_s" readonly="true" cssClass="readOnlyTextBox" cols="30" />
			</td>
			
			<td><g:Fieldlabel text="Cargo List" isRequired="false" /></td>
			<td width="350">
			<s:textarea name="bean.exp_cargo_list" readonly="true" cssClass="readOnlyTextBox" cols="30" />
			</td>
			</tr>
<!-- Priyanka Ends -->
<!-- 			R7 Start -->
<!-- 			<tr> -->
				<tr>	
				<td><g:Fieldlabel text="Remarks" /></td>
				<td colspan=3>
					    <s:hidden name="bean.del_flag"/>
					    <s:fielderror fieldName="bean.remarks" /> 
					    <s:textarea name="bean.remarks" cols="30" rows="2" onkeypress="imposeTextAreaMaxLength(event, this, 250);" />
				</td>
		   </tr>
		   
		   </table>
		   </div>
			<!-- R7 Start -->
			<table width="100%">
		   <tr>		
				<td align="center">
					<g:SubmitButton buttonId="vessel.transaction.vslClrCrt.edit.save" classStyle="button_example" buttonLabel="Save" />
				</td>
			</tr>
			<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Vessel Clearance Certificate Show" 
			                 task="show" />	          
			</td>
		</tr>
			<!-- R7 End -->
			
		</table>
		<br>
	</s:form>
	
	
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<!-- Priyanka Starts -->
<script>
afterDateTimePicker('bean.clr_certf_dt_s');	
function afterDateTimePicker(s)
	{
	 
		if( s=='bean.clr_certf_dt_s')
		{
			//04-02-2013 16:43:39
			var clrDt=document.getElementsByName('bean.clr_certf_dt_s')[0].value;
			if(clrDt!='')
			{
				var da1 = clrDt.split("-");
				var db1 = da1[2].split(" ");
				var dc1 = db1[1].split(":");
				var clrDate = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);
				
				var validityDt=clrDate.addDays(3);
				var valDt=validityDt.getDate();
		 		if(parseInt(valDt)<3)
		 			//valDt="0"+validityDt; // Priyanka commented for resolving bug @ 29.04.2013
		 		
		 			valDt="0"+valDt; // Priyanka added for resolving bug @ 29.04.2013
				
				var valMonth=parseInt(validityDt.getMonth())+1;
		 		if(parseInt(valMonth)<10)
		 			valMonth="0"+valMonth;
				
		 		var hours = clrDate.getHours();
				var minutes = clrDate.getMinutes();
				if (hours < 10){
					hours = "0" + hours;
				}
				if (minutes < 10){
					minutes = "0" + minutes;
				}
				
				var validityDt=valDt+"-"+valMonth+"-"+validityDt.getFullYear()+" "+hours+ ":" + minutes;
				document.getElementsByName('bean.validity_dt_s')[0].value = validityDt;
			}
		}
	}

function makeBlank()
{
	var cargoBallastFlag = document.forms[0].elements['bean.cargo_ballast_flag'].value;

	/* Achintya Start - 23092013
	Type of Change: Block the following if block and re-write it with newer one as per current B'logic.
	Also append else block to populate Cargo List in case Cargo is Selected from Cargo/Balast Drop Down. 
	Reason for change: As per request (refer to Issue ID: VS23SEP13_0030) */
	
	/* if(cargoBallastFlag=='B')
		{
		document.forms[0].elements['bean.exp_cargo_list'].value='';
		} */
		
	if(cargoBallastFlag == 'B' || cargoBallastFlag == 'S') document.forms[0].elements['bean.exp_cargo_list'].value='';		
	else{$('input[name=task]').val("populateBerthHireAndCargoList");$('form').submit();}
	/* Achintya End - 23092013 */		
}

	function afterLookup(lookupID) {
		if (lookupID == 'lookup_VesselNumber') 
		document.forms[0].elements['task'].value='populateBerthHireAndCargoList';
		var vslNo = document.forms[0].elements['bean.vessel_no'].value;
		
		var mvMt=document.forms[0].elements['bean.mv_mt_flag'].value;
		if(mvMt=="T")
			{
			document.forms[0].elements['bean.mvMtFlagDesc'].value='T';
			}
		else
			{
			document.forms[0].elements['bean.mvMtFlagDesc'].value='V';
			}
		
		document.forms[0].submit();
		}
	
	displayMvMt();
	function displayMvMt()
	{
		var mvMt=document.forms[0].elements['bean.mv_mt_flag'].value;
//		alert(mvMt);
		if(mvMt=="T")
			{
			document.forms[0].elements['bean.mvMtFlagDesc'].value='T';
			}
		else
			{
			document.forms[0].elements['bean.mvMtFlagDesc'].value='V';
			}
	}
	
	//<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	
	$(document).ready(function(){

		setAutoComplete('VesselClearanceCertificateAction.action','lookupAutoNextPortOfCall','bean.nextportofcall,manualPortCode,bean.port_clr_to',2, 'Next Port Of Call,170,Port Code,100', null);
	});
	
	//<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	
</script>
</html>
