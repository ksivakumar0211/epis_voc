<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
		<jsp:include page="/jsp/common/header.jsp" />
		<s:form action="SidingChargeAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>
				<!-- R1 Start -->
				<tr>
				
					<td width="150"><g:Fieldlabel text="Operation Type" /></td>
					<td width="250">
					<s:select name="bean.private_flag" label="Operation Type"
					list="privateFlagDesc" listKey="key" listValue="value" headerKey="Y" onchange="privateFlagChanged()"
					/>
					</td>
				</tr>
				<!-- R1 End -->
			</table>
			
				<!-- R2 Start -->
			<div style='width: 700px; border-width: 1px; border-style: solid; border-color: #33CCFF;'>
			<table>
				<tr>
					<td>
						<div id='magicDiv_private_div_N1' style='display:none'>	
							<g:Fieldlabel text="LOCO Flag" isRequired="true" />
						</div>
					</td>	
				
					<td>					
						<div id='magicDiv_private_div_N2' style='display:none'>
						    <s:fielderror fieldName="bean.loco_flag" /> 
						    <s:select name="bean.loco_flag" label="Private"
								list="locoFlagDesc" listKey="key" listValue="value" headerKey="Y"
							/>
						</div>				    
					</td>
				</tr>
				
				<!-- R2 End -->
				
				<!-- R3 Start -->
				
				<tr>
					<td>
						<div id='magicDiv_private_div_N3' style='display:none'>	
							<g:Fieldlabel text="Cargo/Container" isRequired="true" />
						</div>
					</td>		
					
					<td>
						<div id='magicDiv_private_div_N4' style='display:none'>
						    <s:fielderror fieldName="bean.cargo_cont_flag" />
						    <s:select name="bean.cargo_cont_flag" label="Private"
								list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="" onchange="cargoContChanged()"
							/> 
						</div>	
					</td>
				</tr>	
				</table>
				</div>	
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<table>
				<tr>
					<td>
						<div id='magicDiv_cargocontainer_div_T1' style='display:none'>	
							<g:Fieldlabel text="Container Size" isRequired="true" />
						</div>
					</td>		
				
					<td>
						<div id='magicDiv_cargocontainer_div_T2' style='display:none'>
						    <s:fielderror fieldName="bean.cont_size_flag" /> 
						    <s:select name="bean.cont_size_flag" label="Cargo/Container"
								list="contSizeFlagDesc" listKey="key" listValue="value" headerKey="T"
							/>	
						</div>				    
					</td>
				
					<td>
						<div id='magicDiv_cargocontainer_div_T3' style='display:none'>	
							<g:Fieldlabel text="Loaded/Empty" isRequired="true" />
						</div>
					</td>	
					
					<td>
						<div id='magicDiv_cargocontainer_div_T4' style='display:none'>
						    <s:fielderror fieldName="bean.load_empty_flag" /> 
						    <s:select name="bean.load_empty_flag" label="Cargo/Container" 
						    list="loadEmptyFlagDesc" listKey="key" listValue="value" headerKey="L"/>	
						</div>	
					</td>
				</tr>
				
				<!-- R4 End -->
				
				<!-- R5 Start -->
				
				<tr>
					<td>
						<div id='magicDiv_cargocontainer_div_C1' style='display:none'>
						<g:Fieldlabel text="Cargo"/>
						</div>
					</td>
					
					<td>
						<div id='magicDiv_cargocontainer_div_C2' style='display:none'>
						<s:fielderror fieldName="bean.cargo" /> 
						<s:textfield name="bean.cargo" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.cargo_cd"></s:hidden>
						<g:Lookup 
							lookupID="lookUpCargo"
							fieldNames="cargo_cd_desc,cargo_cd"
							columnNames="Cargo"
							textFieldNames="bean.cargo,bean.cargo_cd"
							actionName="SidingChargeAction.action" 
							task="lookUpCargo" 
							lookupTitle="Cargo"
							height="200"
							width="350"
						/>
						</div>
					</td>
					
					</tr>
				</table>
				
				<!-- R5 End -->
				<br>
				<!-- R6 Start -->
				<div style='width: 700px; border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				<table>
				<tr>
					<td width="150"><g:Fieldlabel text="Quantity" isRequired="true"/></td>
					<td width="250">
					<s:fielderror fieldName="bean.cargo_unit" /> 
					<s:textfield name="bean.cargo_unit" size="20" maxlength="10"/> 
					</td>
					
					<td width="150"><g:Fieldlabel text="Unit Of Measurement" isRequired="true"/></td>
					<td width="250">
					<s:fielderror fieldName="bean.uom" /> 
					<s:textfield name="bean.uom" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.uom_cd"></s:hidden>
					<g:Lookup 
							lookupID="lookUpUOM"
							fieldNames="uom_desc,uom_cd"
							columnNames="Unit Of Measurement"
							textFieldNames="bean.uom,bean.uom_cd"
							actionName="SidingChargeAction.action" 
							task="lookUpUOM" 
							lookupTitle="Unit Of Measurement"
							height="200"
							width="350"
						/>
					</td>
				</tr>
				
				<!-- R6 End -->
				
				<!-- R7 Start -->
				
				<tr>
					<td width="150"><g:Fieldlabel text="Rate Amount" isRequired="true"/></td>
					<td width="250">
						<s:fielderror fieldName="bean.rate_amt" /> 
						<s:textfield name="bean.rate_amt" size="20" maxlength="10"/> 
					</td>
					
					<td width="150"><g:Fieldlabel text="Agent"/></td>
					<td width="250">
					<s:fielderror fieldName="bean.agent" /> 
					<s:textfield name="bean.agent" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.agent_cd"></s:hidden>
					<g:Lookup 
							lookupID="lookUpAgent"
							fieldNames="agent_nm,party_cd"
							columnNames="Agent"
							textFieldNames="bean.agent,bean.agent_cd"
							actionName="SidingChargeAction.action" 
							task="lookUpAgent" 
							lookupTitle="Agent"
							height="200"
							width="350"
						/>
					</td>
				
				</tr>
				
				<!-- R7 End -->
				
				<!-- R8 Start -->
				
				<tr>
					<td width="150"><g:Fieldlabel text="Effective From Date" isRequired="true"/></td>
					<td width="250">
						<s:fielderror fieldName="bean.eff_from_dt_s" />
						<s:textfield name="bean.eff_from_dt_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
						<input type=button class=calB 
						 onclick="g_Calendar.show(event,'bean.eff_from_dt_s',true,'dd-mm-yyyy')">
					</td>
					
					<td width="150"><g:Fieldlabel text="Effective To Date" isRequired="false"/></td>
					<td width="250">
						<s:fielderror fieldName="bean.eff_to_dt_s" />
						<s:textfield name="bean.eff_to_dt_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
						<input type=button class=calB 
						 onclick="g_Calendar.show(event,'bean.eff_to_dt_s',true,'dd-mm-yyyy')">
					</td>	
				</tr>
				
				<!-- R8 End -->
				
			</table>
			</div>
			<table width=100% >
			<tr>
				<td align="center"><g:SubmitButton buttonId="railwayOperation.master.sidingCharge.add.save" classStyle ="button_example" buttonLabel="Save"/></td>
			</tr>
			</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>
		</s:form>
		<table width="100%">
			<tr>
				<td align="right">
					<g:QuickLink linkAccessId="railwayOperation.master.sidingCharge.show" text="Back to Siding Charge Show" task="show" />
				</td>
			</tr>
		</table>
		<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript">
	
	// Commented by Soumita//
	
	/*function cargoContChanged(){
		
		var cargCont = document.forms[0].elements['bean.cargo_cont_flag'].value;
		
		if(cargCont == 'C'){
			document.forms[0].elements['bean.cont_size_flag'].disabled = true;			
			document.forms[0].elements['bean.load_empty_flag'].disabled = true;			
		}
		else{
			document.forms[0].elements['bean.cont_size_flag'].disabled = false;
			document.forms[0].elements['bean.load_empty_flag'].disabled = false;
		}
	}
		
	function privateFlagChanged(){
		
		var privateFlag = document.forms[0].elements['bean.private_flag'].value;
		
		if(privateFlag == 'Y'){
			document.forms[0].elements['bean.cont_size_flag'].disabled = true;			
			document.forms[0].elements['bean.load_empty_flag'].disabled = true;	
			document.forms[0].elements['bean.cargo_cont_flag'].disabled = true;	
			document.forms[0].elements['bean.loco_flag'].disabled = true;
			
			
		}else{
			document.forms[0].elements['bean.cont_size_flag'].disabled = false;
			document.forms[0].elements['bean.load_empty_flag'].disabled = false;
			document.forms[0].elements['bean.cargo_cont_flag'].disabled = false;
			document.forms[0].elements['bean.loco_flag'].disabled = false;
			
		}
	}*/
	
	// Comment Ends //
	
	// Added by Soumita //
	
	// For Private Flag //
	
	magicDiv("bean.private_flag",false,"Y","private_div");	
	
	function privateFlagChanged()
	{			
		magicDiv("bean.private_flag",false,"Z","private_div");
		
	}
	
	// Private Flag ends //
	
	// For Cargo/Container Flag //
	
	magicDiv("bean.cargo_cont_flag",false,"Z","cargocontainer_div");	
	
	function cargoContChanged()
	{			
		magicDiv("bean.cargo_cont_flag",false,"Z","cargocontainer_div");
		
	}
	
	// Cargo/Cantainer Flag Ends //
	
	//Soumita Ends//
	
</script>

</html>