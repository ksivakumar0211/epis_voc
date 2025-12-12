<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="GatePassRequisitionAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.available_wagon_no"  />
	<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<!--Header starts-->
	<div class="tabbertab" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;">
	<H2>Request For Rail Assessment Charges</H2>
	<table>
	<tr>
	<td width="190"><g:Fieldlabel text="RRQ NO" isRequired="true"/></td>
	<td width="280">
	<s:fielderror fieldName="bean.agent" /> 
	<s:textfield name="bean.agent" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
	<s:hidden name="bean.agent_cd"/>
	</td>
	<td width="180"><g:Fieldlabel text="RRQ Date" isRequired="true"/></td>
	<td width="280">
		<s:fielderror fieldName="bean.ia_ea_no"/>
		<s:textfield name="bean.gate_pass_sub_date_s" size="18" readonly="true" cssClass="readOnlyTextBox"/>					 
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.gate_pass_sub_date_s',true,'dd-mm-yyyy')">			 
	</td>
	</tr>
	<tr>
		<td><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
		<td width="300">
			<s:fielderror fieldName="bean.ia_ea_no" /> 
			<s:textfield name="bean.ia_ea_no" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox" />
			<s:hidden name="bean.ia_ea_no" />
			<g:Lookup 
				  lookupID="lookUpVesselNumber"
		          fieldNames="calinv_vcn,vessel_no,vessel_name"
				  columnNames="VCN,Vessel Number,Vessel Name"
			      textFieldNames="bean.vcn,bean.vessel_no,bean.vessel_name"
			      actionName="GatePassRequisitionAction.action" 
			      task="lookUpVesselNumber" 
				  lookupTitle="VesselNumber"
			      height="200"
			      width="500"
			/>
		</td>
		<td width="150"><g:Fieldlabel text="Agency" isRequired="true"/></td>
		<td width="250">
		<s:fielderror fieldName="bean.ia_ea_no" /> 
		<s:textfield name="bean.ia_ea_no" size="25" readonly="true" cssClass="readOnlyTextBox"/>
		<s:hidden name="bean.ia_ea_no" />
		<g:Lookup 
			lookupID="lookUpAgency"
			fieldNames="agent_nm,pcs_party_cd,party_cd"
			columnNames="Agency,PCS Agency Code"
			textFieldNames="bean.agent_nm,bean.pcs_agent_nm,bean.agency_code"
			actionName="CargoChargeAssesmentAction.action" 
			task="lookUpAgency" 
			lookupTitle="Agency"
			height="200"
			width="350"
		/>
		</td>
	</tr>
	
	<tr>
		<td width="150"><g:Fieldlabel text="Operation Type" /></td>
		<td width="280">
		<s:textfield name="bean.no_of_wagon" size="5" maxlength="3" cssClass="rightToLeft"/>
		</td>
	 <td width="150"><g:Fieldlabel text="Operation Type" /></td>
	   <td width="280">
		  <s:fielderror fieldName="bean.gate_in_gate_out_pass_flag" /> 
		  <s:select name="bean.gate_in_gate_out_pass_flag" label="Gate Pass Type (IN/Out)"
		  list="gateInOutFlagDesc" listKey="key" listValue="value" headerKey="I"/>
	  </td>
	</tr>
	<tr>
	    <td width="150"><g:Fieldlabel text="With Loco / Without Loco" /></td>
		<td width="280"><s:textfield name="bean.remarks" size="20" maxlength="20"/></td>
		<td width="150"><g:Fieldlabel text="Cargo / Container" /></td>
		<td width="280"><s:textfield name="bean.remarks" size="20" maxlength="20"/></td>
	</tr>
	<tr>
	    <td width="150"><g:Fieldlabel text="Cargo" /></td>
		<td width="280"><s:textfield name="bean.remarks" size="20" maxlength="20"/></td>
		<td width="150"><g:Fieldlabel text="No Vag" /></td>
		<td width="280"><s:textfield name="bean.remarks" size="20" maxlength="20"/></td>
	</tr>
	<tr>
	    <td>
			<g:Fieldlabel text="Railway Document Upload" isRequired="false" />
		</td>
		<td>
			<s:file size="50" label="File"/>
		</td>
		<td width="280"><g:Fieldlabel text="Format Support : pdf" isRequired="false" /></td>
	</tr>
	</table>
	</div>
	</div>
	<!-- Detail ends -->
	<table width=100% >
		<tr>
			<td align="center"><g:SubmitButton buttonId="railwayOperation.transaction.gatePassRequisition.add.save" 
											   classStyle ="button_example"
											   buttonLabel="Save"/></td>
		</tr>
	</table>
	</div>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />

<script type="text/javascript">
afterLookup("lookUpVesselNumber");
function afterLookup(lookupID)
{
	if(lookupID=="lookUpVesselNumber")
	{
		var vcn=document.getElementById('ImportExportApplicationAction_bean_vessel_no').value;
		var vcnLookup=document.getElementById('b_lookUpVesselNumber');
		if(vcn=='')
		{
			vcnLookup.style.display="inline-block";
		}
		else
		{
			vcnLookup.style.display='none';
		}
	}
}
function callAjax(ObjCtrl){
	var rakeno = document.forms[0].elements['detailBean.rake_no'].value;
	var agent = document.forms[0].elements['bean.agent_cd'].value;
	var gatePassType = document.forms[0].elements['bean.gate_in_gate_out_pass_flag'].value;
	var paramNames = ["rake_no","agent_cd","gate_in_gate_out_pass_flag"];	  
	var paramValues = [rakeno,agent,gatePassType];	  
	var returnMethodName="ajaxCallReturn";

	commonAjaxCall("GatePassRequisitionAction.action","ajaxCall",paramNames,paramValues,returnMethodName);
	
}


function ajaxCallReturn(data){
	
	var splitData=data;
	alert("No of Wagons For which Gate Pass Can be Generated is :"+splitData);
	document.getElementsByName('bean.available_wagon_no')[0].value=splitData;
}




function afterLookup(lookupID)
{    
	if(lookupID=="lookUpRakeNumber")
	{
		callAjax();
	}
}
</script>

</body>
</html>