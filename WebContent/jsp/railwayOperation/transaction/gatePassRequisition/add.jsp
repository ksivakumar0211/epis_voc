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
	<div class="tabbertab" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:390px;">
	<H2>Gate Pass Requisition</H2>
	<table>
	<tr>
	<td width="190"><g:Fieldlabel text="Agent" isRequired="true"/></td>
	<td width="280">
	<s:fielderror fieldName="bean.agent" /> 
	<s:textfield name="bean.agent" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
	<s:hidden name="bean.agent_cd"/>
	<g:Lookup 
				lookupID="lookUpAgent"
				fieldNames="agent_nm,party_cd"
				columnNames="Agent"
				textFieldNames="bean.agent,bean.agent_cd"
				actionName="GatePassRequisitionAction.action" 
				task="lookUpAgent" 
				lookupTitle="Agent"
				height="200"
				width="450"
			/>
	</td>
	<td width="180"><g:Fieldlabel text="IA/EA Number" isRequired="true"/></td>
	<td width="280">
		<s:fielderror fieldName="bean.ia_ea_no"/>
		<s:textfield name="bean.ia_ea_no" size="25" readonly="true" cssClass="readOnlyTextBox"/>
		 <g:Lookup 
								  lookupID="lookIaEa"
						          fieldNames="ia_ea_no"
								  columnNames="IA/EA No"
							      textFieldNames="bean.ia_ea_no"
							      actionName="GatePassRequisitionAction.action" 
							      task="lookUpIaEaNumnber" 
								  lookupTitle="IA/EA No"
							      height="300"
							      width="250"
							/>					 
	</td>
	</tr>
	<tr>
		<td width="180"><g:Fieldlabel text="Gate Pass Submission Date" isRequired="true"/></td>
		<td width="280">
			<s:fielderror fieldName="bean.gate_pass_sub_date_s"/>
			<s:textfield name="bean.gate_pass_sub_date_s" size="18" readonly="true" cssClass="readOnlyTextBox"/>					 
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.gate_pass_sub_date_s',true,'dd-mm-yyyy')">
		</td>
		<td width="190"><g:Fieldlabel text="Gate Pass Acceptance Date" isRequired="true"/></td>
		<td width="280">
			<s:fielderror fieldName="bean.gate_pass_accp_date_s"/>
			<s:textfield name="bean.gate_pass_accp_date_s" size="18" readonly="true" cssClass="readOnlyTextBox"/>					 
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.gate_pass_accp_date_s',true,'dd-mm-yyyy')">
		</td>
	</tr>
	
	<tr>
		<td width="150"><g:Fieldlabel text="No of Wagon" /></td>
		<td width="280">
		<s:textfield name="bean.no_of_wagon" size="5" maxlength="3" cssClass="rightToLeft"/>
		</td>
	 <td width="150"><g:Fieldlabel text="Gate Pass Type (In/Out)" /></td>
	   <td width="280">
		  <s:fielderror fieldName="bean.gate_in_gate_out_pass_flag" /> 
		  <s:select name="bean.gate_in_gate_out_pass_flag" label="Gate Pass Type (IN/Out)"
		  list="gateInOutFlagDesc" listKey="key" listValue="value" headerKey="I"/>
	  </td>
	</tr>
	<tr>
   <td width="150"><g:Fieldlabel text="Remarks" /></td>
	<td width="280">
	<s:textfield name="bean.remarks" size="20" maxlength="20"/>
	</td>
	</tr>
	</table>
	<br>
	<div class="tabbertab" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:320px;" id="detailTab" >
	<H2>Gate Pass Requisition Detail</H2>
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
	<table>
	<tr>
	<td width="190"><g:Fieldlabel text="Rake Number" isRequired="true"/></td>
	<td width="250">
	<s:fielderror fieldName="detailBean.rake_no" /> 
	<s:textfield name="detailBean.rake_no" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
	<g:Lookup 
			lookupID="lookUpRakeNumber"
			fieldNames="rake_no"
			columnNames="Rake Number"
			textFieldNames="detailBean.rake_no"
			actionName="GatePassRequisitionAction.action" 
			task="lookUpRakeNumber" 
			lookupTitle="Rake Number"
			paramFieldNames="Agent,Gate Pass Type (In/Out)"
			paramLists="bean.agent_cd,bean.gate_in_gate_out_pass_flag"
			height="200"
			width="350"
	/>
	</td>
	
	<td width="190"><g:Fieldlabel text="Origin/Destination Station" isRequired="true"/></td>
	<td width="250">
	<s:fielderror fieldName="detailBean.destination_stn" /> 
	<s:textfield name="detailBean.destination_stn" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
	<s:hidden name="detailBean.destination_stn_cd"/>
	<g:Lookup 
			lookupID="lookUpDestination"
			fieldNames="stn_name,stn_cd"
			columnNames="Origin/Destination Station"
			textFieldNames="detailBean.destination_stn,detailBean.destination_stn_cd"
			actionName="GatePassRequisitionAction.action" 
			task="lookUpDestination" 
			lookupTitle="Origin/Destination Station"
			height="200"
			width="350"
	/>
	</td>
	</tr>
	
	<tr>
	<td width="190"><g:Fieldlabel text="From Owning Railway Code" /></td>
	<td width="250">
	<s:fielderror fieldName="detailBean.from_or_cd" /> 
	<s:textfield name="detailBean.from_or" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
	<s:hidden name="detailBean.from_or_cd"/>
	<g:Lookup 
			lookupID="lookUpFromORCode"
			fieldNames="or_desc,or_cd"
			columnNames="From Owning Railway Code"
			textFieldNames="detailBean.from_or,detailBean.from_or_cd"
			actionName="GatePassRequisitionAction.action" 
			task="lookUpFromORCode" 
			lookupTitle="From Owing Railway Code"
			height="200"
			width="350"
	/>
	</td>
	
	<td width="190"><g:Fieldlabel text="To Owning Railway Code" /></td>
	<td width="250">
	<s:fielderror fieldName="detailBean.to_or_cd" /> 
	<s:textfield name="detailBean.to_or" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
	<s:hidden name="detailBean.to_or_cd"/>
	<g:Lookup 
			lookupID="lookUpToORCode"
			fieldNames="or_desc,or_cd"
			columnNames="From Owning Railway Code"
			textFieldNames="detailBean.to_or,detailBean.to_or_cd"
			actionName="GatePassRequisitionAction.action" 
			task="lookUpToORCode" 
			lookupTitle="To OR Code"
			height="200"
			width="350"
	/>
	</td>
	</tr>
	</table>
	</div>
	<!-- Detail ends -->
	

	<table width="100%">
		<tr>
			<td align="center">
		 		<g:MultiEntryButton task="okClickAddDetail" 
		 		 buttonId="railwayOperation.transaction.gatePassRequisition.detail.tab1.ok" 
		 		 buttonLabel="OK" 
		 		 classStyle ="button_example"
		 		 gridID="detailGrid"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Gate Pass Requisition detail:"
					detailLinkAccessID="railwayOperation.transaction.gatePassRequisition.detail.Grid"
	        		fieldNames="rake_no,destination_stn,from_or,to_or"
					columnNames="Rake Number,Destination Station,From Owning Railway Code,To Owning Railway Code"
					columnLengths="20,20,25,25"
					hyperLinkdField="rake_no" 
					primaryKeys="rake_no,wagon_no"
					actionName="GatePassRequisitionAction.action" 
					task="onGridClickForDetail" 
					tableHeightInPx="160"
					gridID="detailGrid"
					
					deleteLinkAccessID="railwayOperation.transaction.gatePassRequisition.detail.delete"
					deleteLink="GatePassRequisitionAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?" />
					
	</div>
	</div>
	<!-- Header ends -->
	
	<!-- Detail starts -->
	
	</div></div>
	
 	<table width=100% >
		<tr>
			<td align="center"><g:SubmitButton buttonId="railwayOperation.transaction.gatePassRequisition.add.save" 
											   classStyle ="button_example"
											   buttonLabel="Save"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
  
</s:form>
<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink linkAccessId="railwayOperation.transaction.gatePassRequisition.show" text="Back to Gate Pass Requisition Show" task="show" />
		</td>
	</tr>
</table> 
<jsp:include page="/jsp/common/footer.jsp"  />

<script>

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
		
/* 	document.forms[0].elements['task'].value='populateAssesmentDtl';
	var asstBillNo = document.forms[0].elements['endorsementBean.asst_bill_no'].value;
	var agent = document.forms[0].elements['bean.agent_cd'].value;
	document.forms[0].submit(); */
	}
}
</script>

</body>
</html>