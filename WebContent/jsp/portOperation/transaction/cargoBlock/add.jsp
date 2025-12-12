<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%String str=(String)session.getAttribute("CARGO_BLOCK_IE_FLAG");%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Cargo Block</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="CargoBlockAction" method="POST">
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
		<input type="hidden" name="ie_flag_hid" value="<%=str%>" id="ie_flag_id" />
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" >
		
		<!-- *** Permit Application Tab Starts Here***  -->
		<div  style="height:280px;overflow:auto">
		
		<table>
		<!-- R1 Starts -->
		<tr>											
			<td><g:Fieldlabel text="Cargo Block Order Date" isRequired="false"/></td>
			<td width="300px">
				<s:fielderror fieldName="bean.cargo_block_date_s" />
				<s:textfield name="bean.cargo_block_date_s" readonly="true" cssClass="readOnlyTextBox" /><!-- 	value="%{sysDate}" 	 -->			 
				<input type=button class=calB onclick="g_Calendar.show(event,'bean.cargo_block_date_s',false,'dd-mm-yyyy')">
			</td>
			
				<td><g:Fieldlabel text="Import Export Flag" isRequired="false" /></td>
				<td width="300px">
					<s:select name="bean.i_e_flag" label="Import Export Flag"
						list="importExportCmb" listKey="key" listValue="value" headerKey="I"
						onchange="importExportFlagChanged(this.value)"
					/>
				</td>
		</tr>
		<!-- R1 Ends -->	
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="IA/EA No." isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.ia_ea_no" />
				<s:textfield name="bean.ia_ea_no" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<%-- <s:hidden name="bean.ia_ea_no"/> --%>
				<s:hidden name="bean.cargo_code"/>	         
				<g:Lookup 
						  lookupID="lookup_IAEANo"
				          fieldNames="ia_ea_no,description_of_goods,cargo_cd"
						  columnNames="IA/EA No,Cargo"
					      textFieldNames="bean.ia_ea_no,bean.description_of_goods,bean.cargo_code"
					      actionName="CargoBlockAction.action" task="lookupIaEaNumber" 
						  lookupTitle="IA EA No."
					      height="200"
					      width="400"
				/>	         
			</td>
			
			<td><g:Fieldlabel text="Cargo Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.description_of_goods" />
				<s:textfield name="bean.description_of_goods" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				
			</td>
		</tr>
		<!-- R2 Ends -->
			
		<!-- R3 Starts -->
		<tr>
			<td>
			
					<g:Fieldlabel text="Log Sheet Id" isRequired="true" id="l1" />
			</td>
			<td>
			<s:fielderror fieldName="bean.logsheet_id" />
					<s:textfield name="bean.logsheet_id" size="25"  readonly="true"   cssClass="readOnlyTextBox" id="t1" />
					<g:Lookup 
							  lookupID="lookup_CargoLogSheet"
					          fieldNames="log_sheet_no,cargo_log_srlno"
							  columnNames="Log Sheet Id,Log Sheet Serial"
						      textFieldNames="bean.logsheet_id,bean.logsheet_serial"
						      actionName="CargoBlockAction.action" task="lookupLogSheet" 
							  lookupTitle="Log Sheet"
						      height="200"
						      width="400"
					/>
			
			</td>
			<td><g:Fieldlabel text="Log Sheet Serial" isRequired="false" /></td>
			<td>
				
					<s:fielderror fieldName="bean.logsheet_serial" />
					<s:textfield name="bean.logsheet_serial" size="25"  readonly="true"
						         cssClass="readOnlyTextBox" id="t2" />
			</td>
			
	</tr>
			<tr>
			<td>
					<g:Fieldlabel text="DC No." isRequired="false" />
			</td>
			<td>
					<s:fielderror fieldName="bean.dc_no" />
					<s:textfield name="bean.dc_no" size="25"  readonly="true"  cssClass="readOnlyTextBox" id="t3" />
									<g:Lookup 
							  lookupID="lookup_DCNo"
					          fieldNames="dock_challan_no,cargo_receive_no"
							  columnNames="DC No.,Receive Id"
						      textFieldNames="bean.dc_no,bean.receive_id"
						      actionName="CargoBlockAction.action" task="lookupDcNo" 
							  lookupTitle="Log Sheet"
						      height="200"
						      width="400"
					/>
				
			</td>
			
			
			<td>
					<g:Fieldlabel text="Receive Id" isRequired="false" />
			</td>
			<td>
					<s:fielderror fieldName="bean.receive_id" />
					<s:textfield name="bean.receive_id" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" id="t4" />
			
			</td>
		</tr>
		
		<!-- R3 Ends -->
		
		<!-- R5 Starts -->
		<tr>											
			<td><g:Fieldlabel text="Blocking From Date" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.blocking_from_dt_s" />
				<s:textfield name="bean.blocking_from_dt_s" readonly="true" cssClass="readOnlyTextBox" /><!-- 	value="%{sysDate}" 	 -->			 
				<input type=button class=calB onclick="g_Calendar.show(event,'bean.blocking_from_dt_s',false,'dd-mm-yyyy')">
			</td>
			
				<td><g:Fieldlabel text="Blocking To Date" isRequired="false" /></td>
				<td width="300px">
				<s:fielderror fieldName="bean.blocking_to_dt_s" />
				<s:textfield name="bean.blocking_to_dt_s" readonly="true" cssClass="readOnlyTextBox" /><!-- 	value="%{sysDate}" 	 -->			 
				<input type=button class=calB onclick="g_Calendar.show(event,'bean.blocking_to_dt_s',false,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<tr>											
			<td><g:Fieldlabel text="Blocking By" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.blocking_by" />
				<s:textfield name="bean.blocking_by" size="25" maxlength="10" /> 
				
			</td>
			
				<td><g:Fieldlabel text="Blocking Reason" isRequired="false" /></td>
				<td width="300px">
				<s:fielderror fieldName="bean.blocking_reason" />
				<s:textfield name="bean.blocking_reason" size="25" maxlength="100" /> 
				
			</td>
		</tr>
		<!-- R6 Ends -->
		<!-- R7 Starts -->
		<tr>											
			<td><g:Fieldlabel text="Blocking Type" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.blocking_type_desc" />
				<s:textfield name="bean.blocking_type_desc" size="25" maxlength="10" readonly="true"
					         cssClass="readOnlyTextBox" />
					         <s:hidden name="bean.blocking_type"/> 
				<g:Lookup 
						  lookupID="blockingType"
				          fieldNames="block_category,block_cd"
						  columnNames="Blocking Type"
					      textFieldNames="bean.blocking_type_desc,bean.blocking_type"
					      actionName="CargoBlockAction.action" task="lookupCargoBlockType" 
						  lookupTitle="Blocking Type"
					      height="200"
					      width="400"
				/>	         
		</tr>
		<!-- R7 Ends -->
		
		
	</table>
	</div>
	</div>
	</div>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.cargoBlock.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Cargo Block Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>	
<jsp:include page="/jsp/common/footer.jsp"  />	
<script>
/* importExportFlagChanged('I');
	
	function importExportFlagChanged(ieflag)
	{
		document.getElementById("t1").value='';
		document.getElementById("t2").value='';
		document.getElementById("t3").value='';
		document.getElementById("t4").value='';
		
		if(ieflag=='I')
		{
			document.getElementById("b_lookup_DCNo").style.display='none';
			document.getElementById("b_lookup_CargoLogSheet").style.display='inline-block';
		
		}else{	
			
			document.getElementById("b_lookup_CargoLogSheet").style.display='none';
			document.getElementById("b_lookup_DCNo").style.display='inline-block';
		}
		
	} */
	
	importExportFlagChanged('','out');

	function importExportFlagChanged(ieflag,out)
	{
		var ie_flag=document.getElementById("ie_flag_id").value;
		if(ie_flag!=null && out!=null)
			{
			ieflag=ie_flag;
			}
		
		if(ieflag=='I')
		{
			document.getElementById("t3").value='';
			document.getElementById("t4").value='';
			document.getElementById("b_lookup_DCNo").style.display='none';
			document.getElementById("b_lookup_CargoLogSheet").style.display='inline-block';
			<%session.setAttribute("CARGO_BLOCK_IE_FLAG",null);%> 
		}else{
			document.getElementById("t1").value='';
			document.getElementById("t2").value='';
			document.getElementById("b_lookup_CargoLogSheet").style.display='none';
			document.getElementById("b_lookup_DCNo").style.display='inline-block';
			<%session.setAttribute("CARGO_BLOCK_IE_FLAG",null);%> 
		}
		
		
	}
</script>
</body>

