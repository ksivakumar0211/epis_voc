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
	<s:form action="RakeGenerationAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="wagonBean.srl_no" />
		
		<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 430px;">
					<H2>Rake Generation</H2>
					<div
						style="color: #0000FF; border-width: 1px; border-style: solid; border-color: #33CCFF;">
						<table>
							<!-- 1 -->
							<tr>
								<td><g:Fieldlabel text="Arrival Date Time" isRequired="true" /></td>
								<td><s:fielderror fieldName="bean.arrival_dt_s" /> <s:textfield
										name="bean.arrival_dt_s" size="20" maxlength="20"
										readonly="true" cssClass="readOnlyTextBox" /> <input
									type=button class=calB
									onclick="g_Calendar.show(event,'bean.arrival_dt_s',true,'dd-mm-yyyy')">
								</td>
								<td><g:Fieldlabel text="Engine Number"  /></td>
								<td width="300"><s:fielderror fieldName="bean.power_no" />
									<s:textfield name="bean.power_no" size="16" maxlength="10" />
								</td>
							</tr>
							<!-- 1 -->
							<!-- 2 -->
							<tr>
								
										
							    <td><g:Fieldlabel text="CFS Number"
										isRequired="false" /></td>
								<td width="250"><s:fielderror fieldName="bean.asst_bill_no" />
									<s:textfield name="bean.asst_bill_no" size="16" readonly="true"
										cssClass="readOnlyTextBox" /> 
										<g:Lookup
											lookupID="lookUpAsstBillNo" 
											fieldNames="asst_bill_no,agent,private_flag,loco_flag,loco_ind_no,cargo_qty,vessel_no,vessel_name,shipping_agent_name,shipping_agent_cd,agent_cd,agent_category"
											columnNames="CFS Number,Agent,Loco Flag,Private Flag"
											textFieldNames="bean.asst_bill_no,bean.agentNm,bean.private_flag,bean.loco_flag,bean.loco_ind_no,bean.cargo_qty,vesselBean.vessel_no,vesselBean.vessel_name,vesselBean.agentNm,vesselBean.agent_cd,bean.agent_cd,bean.agent_category"
											actionName="RakeGenerationAction.action"
											task="lookUpAsstBillNo" lookupTitle="CFS No"
											height="300" width="700" />
								</td>	
								
								<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
								<td width="500"><s:fielderror fieldName="bean.agent_cd" />
								<s:textfield name="bean.agent_cd" size="14" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
								<s:hidden name="bean.agent_category" />
								<s:textfield name="bean.agentNm" size="40" 
										onMouseover="showTextToolTip(this.value, 200)"
										onMouseout="hideTextToolTip()" readonly="true" cssClass="readOnlyTextBox" /> 
								
								<%-- <td><g:Fieldlabel text="Agent" isRequired="true" /></td>
								<td width="450"><s:fielderror fieldName="bean.agent_cd" />
								<s:textfield name="bean.agent_cd" size="14" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
								<s:hidden name="bean.agent_category" />
								<s:textfield name="bean.agentNm" size="40" 
										onMouseover="showTextToolTip(this.value, 200)"
										onMouseout="hideTextToolTip()" />  <g:Lookup lookupID="lookUpAgent"
										fieldNames="agent_nm,party_cd,agent_category" columnNames="Agent,Agent Code,Category"
										textFieldNames="bean.agentNm,bean.agent_cd,bean.agent_category"
										actionName="RakeGenerationAction.action" task="lookUpAgent"
										lookupTitle="Agent" height="300" width="400" /></td> --%>
												
							</tr>
							<!-- 2 -->
							<!-- 3 -->
							<tr>
							
							    <td><g:Fieldlabel text="Operation Type" isRequired="false" /></td>
								<td width="300"><s:fielderror fieldName="bean.private_flag" />
									<s:select name="bean.private_flag" label="Private/Port"
										list="privateFlagDesc" listKey="key" listValue="value"
										headerKey="Y" /></td>
								
							   
								<td width="200"><g:Fieldlabel text="With Loco/Without Loco"
										isRequired="false" /></td>
								<td width="300"><s:fielderror fieldName="bean.loco_flag" />
									<s:select name="bean.loco_flag" label="With Loco/Without Loco"
										list="locoFlagDesc" listKey="key" listValue="value"
										headerKey="Y" onchange="locoIndentLOV();makeClearLocoIndent()" />
								</td>
							</tr>
							<!-- 3 -->
							
							<!-- 4 -->
							<tr>
								<td><g:Fieldlabel text="Loco Indent No" isRequired="false" /></td>
								<td width="300"><s:fielderror fieldName="bean.loco_ind_no" />
									<s:textfield name="bean.loco_ind_no" size="25" readonly="true"
										cssClass="readOnlyTextBox" /> <g:Lookup
										lookupID="lookUpLocoIndentNo" fieldNames="loco_ind_no,vessel_no,vessel_name,agentNm,party_cd"
										columnNames="Loco Indent No" textFieldNames="bean.loco_ind_no,vesselBean.vessel_no,vesselBean.vessel_name,vesselBean.agentNm,vesselBean.agent_cd"
										actionName="RakeGenerationAction.action"
										task="lookUpLocoIndentNo" lookupTitle="Loco Indent No"
										paramFieldNames="Agent" paramLists="bean.agent_cd"
										height="200" width="350" /></td>
								<td><g:Fieldlabel text="From Station" isRequired="false" /></td>
								<td width="300"><s:fielderror fieldName="bean.sourceStnNm" />
									<s:textfield name="bean.sourceStnNm" size="25" value="Tuticorin"
										onMouseover="showTextToolTip(this.value, 100)"
										onMouseout="hideTextToolTip()" /> <s:hidden
										name="bean.source_stn_cd" value="STN/7417"/> 
										<g:Lookup
										lookupID="lookUpSourceStation" fieldNames="stn_name,stn_cd"
										columnNames="Source Station"
										textFieldNames="bean.sourceStnNm,bean.source_stn_cd"
										actionName="RakeGenerationAction.action"
										task="lookUpSourceStation" lookupTitle="Source Station"
										height="200" width="350" /></td>
							</tr>
							<!-- 4 -->
							
							<tr>
									
								<td><g:Fieldlabel text="Consignee"  /></td>
								<td width="450"><s:fielderror fieldName="bean.rake_consignee_cd" />
								<s:hidden name="bean.rake_consignee_cd" />
								<s:textfield name="bean.rake_consignee_name" size="40" 
										onMouseover="showTextToolTip(this.value, 200)"
										onMouseout="hideTextToolTip()" />  <g:Lookup lookupID="lookUpConsignee"
										fieldNames="consign_name,consignee_code" columnNames="Consignee,Consignee Code"
										textFieldNames="bean.rake_consignee_name,bean.rake_consignee_cd"
										actionName="RakeGenerationAction.action" task="lookUpConsignee"
										lookupTitle="Consignee" height="200" width="350" /></td>
										
								<td><g:Fieldlabel text="Rake Remarks" /></td>
								<td width="300"><s:fielderror fieldName="bean.train_name" />
									<s:textfield name="bean.train_name" size="30" maxlength="50" />
								</td>	
							</tr>
							
							
							
							
							<!-- 5 -->
						
							<tr>
							    <td  width="160"><g:Fieldlabel text="Total Number Of Wagon" isRequired="true" /></td>
							    <td width="200"><s:fielderror fieldName="bean.no_of_wagon" />
									<s:textfield name="bean.no_of_wagon" size="11" cssClass="rightToLeft" />
								</td>
								  <td  width="170"><g:Fieldlabel text="Total Cargo Quantity(MT)" isRequired="true" /></td>
							    <td width="200"><s:fielderror fieldName="bean.cargo_qty" />
									<s:textfield name="bean.cargo_qty" size="11" cssClass="rightToLeft" />
								</td>
							</tr>
							<!-- 5 -->
						</table>
					</div>
					<div class="tabbertab" id="wagonTab"
						style="height: 265px; overflow: auto;">
						<H2>Vessel Details</H2>
						<div
							style="color: #0000FF; border-width: 1px; border-style: solid; border-color: #33CCFF;">
							<table>
								<!-- 1 -->
								<tr>
									<td width="260"><g:Fieldlabel text="Vessel No" isRequired="false" /></td>
									<td width="700"><s:fielderror
											fieldName="vesselBean.vessel_no" /> <s:textfield
											name="vesselBean.vessel_no" size="25" readonly="true"
											cssClass="readOnlyTextBox" /> <g:Lookup
											lookupID="lookUpForVslDtl"
											fieldNames="vessel_no,vessel_name,agent_nm,party_cd"
											columnNames="Vessel No,Vessel Name"
											textFieldNames="vesselBean.vessel_no,vesselBean.vessel_name,vesselBean.agentNm,vesselBean.agent_cd"
											actionName="RakeGenerationAction.action"
											task="lookUpForVslDtl" lookupTitle="Vessel" height="400"
											width="450" /></td>

									<td width="230"><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
									<td width="560"><s:fielderror
											fieldName="vesselBean.vessel_name" /> <s:textfield
											name="vesselBean.vessel_name" size="25" readonly="true"
											cssClass="readOnlyTextBox" />
								</tr>
								<!-- 1 -->
								<!-- 2 -->
								<tr>
									<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
									<td width="300"><s:fielderror
											fieldName="vesselBean.agentNm" /> <s:textfield
											name="vesselBean.agentNm" size="48" readonly="true"
											cssClass="readOnlyTextBox" /> <s:hidden
											name="vesselBean.agent_cd" /></td>
									<td><g:Fieldlabel text="Import/Export" isRequired="false" /></td>
									<td width="300"><s:fielderror
											fieldName="vesselBean.import_export_flag" /> <s:select
											name="vesselBean.import_export_flag" label="Import/Export"
											list="ImportExportFlagDesc" listKey="key" listValue="value"
											headerKey="I" /></td>
								</tr>
								<!-- 2 -->
							</table>
						</div>
						<table width="100%">
							<tr>
								<td align="center"> <g:MultiEntryButton
										task="okClickAddVessel"
										buttonId="railwayOperation.transaction.rakeGeneration.tab2.ok"
										classStyle ="button_example"
										buttonLabel="OK" 
										gridID="VESSEL_GRID" /></td>
							</tr>
						</table>
						<g:Grid tableLabel="Vessel:"
							fieldNames="vessel_no,vessel_name,agentNm,importExportFlagDesc"
							columnNames="Vessel No,Vessel Name,Agent,Import/Export Flag"
							columnLengths="15,25,25,15" hyperLinkdField="vessel_no"
							primaryKeys="rake_no,vessel_no"
							actionName="RakeGenerationAction.action" task="onGridClickVessel"
							tableHeightInPx="120" gridID="VESSEL_GRID"
							deleteLinkAccessID="railwayOperation.transaction.rakeGeneration.tab2.grid.delete"
							deleteLink="RakeGenerationAction.action"
							deleteLinkTask="onGridDeleteVessel"
							deleteLinkToolTip="Click to delete this Record"
							deleteLinkConfirmationMsg="Are you sure to delete?" />

					</div>
				</div>
			</div>
		</div>
		<table width="100%">
			<tr>
				<td align="center"><g:SubmitButton
						buttonId="railwayOperation.transaction.rakeGeneration.add.save"
						classStyle ="button_example"
						buttonLabel="Save" /></td>
			</tr>
		</table>
		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Rake Generation Show"
						linkAccessId="railwayOperation.transaction.rakeGeneration.show"
						task="show" /></td>
			</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140" />
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp" />

	<script>
		////////look up for onload calling for loco indent //////////
       
		var locoFlg = document.forms[0].elements['bean.loco_flag'].value;

		if (locoFlg == 'Y') {
			var locoIndentLOVid = document
					.getElementById("b_lookUpLocoIndentNo");
			locoIndentLOVid.style.display = "inline-block";
		} else {
			var locoIndentLOVid = document
					.getElementById("b_lookUpLocoIndentNo");
			locoIndentLOVid.style.display = 'none';

		}

		////////look up for onload calling for loco indent //////////

		////////look up for onload calling for cargo/container flag //////////


		////////look up for onload calling for cargo/container flag //////////

		function locoIndentLOV() {
			var locoFlg = document.forms[0].elements['bean.loco_flag'].value;

			if (locoFlg == 'Y') {
				var locoIndentLOVid = document
						.getElementById("b_lookUpLocoIndentNo");
				locoIndentLOVid.style.display = "inline-block";
			} else {
				var locoIndentLOVid = document
						.getElementById("b_lookUpLocoIndentNo");
				locoIndentLOVid.style.display = 'none';

			}
		}

	

		function makeClearLocoIndent() {
			document.forms[0].elements['bean.loco_ind_no'].value = "";
			document.forms[0].elements['bean.asst_bill_no'].value = '';
		}
		
		$(document).ready(function(){

			setAutoComplete('RakeGenerationAction.action','lookUPAgent','bean.agentNm,bean.agent_cd,bean.agent_category',0,'Agent,300,Agent Code,100,Agent Category,150', null);
			setAutoComplete('RakeGenerationAction.action','lookUPSourceStation','bean.sourceStnNm,bean.source_stn_cd',0,'Station Name,300,Station Code,100', null);
			setAutoComplete('RakeGenerationAction.action','lookUPConsignee','bean.rake_consignee_name,bean.rake_consignee_cd',0,'Consignee,400,Consignee Code,100', null);
			
			 $(window).keydown(function(event){
				    if(event.keyCode == 13) {
				      event.preventDefault();
				      return false;
				    }
				  });	
		});
		
	
	</script>
</body>

</html>