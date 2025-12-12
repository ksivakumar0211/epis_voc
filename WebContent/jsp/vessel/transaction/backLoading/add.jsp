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
	<s:form action="BackLoadingAction"  method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
			
 <div style='border-width: 1px; border-style: solid; overflow:auto;border-color: #33CCFF;width:99%;height:30%;background-color: #F5FBFB;'>
		<table>			
		
		<tr>
			
			   <td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
					<g:Lookup 
						  lookupID="lookUpVesselNumber"
				          fieldNames="vessel_no,vessel_name,vcn,mv_mt_flag,agent_nm,party_cd"
						  columnNames="Vessel No,Vessel Name,VCN,MV/MT Flag,Agent"
					      textFieldNames="bean.vessel_no,bean.vessel_name,bean.vcn,bean.mv_mt_flag,bean.agent_nm,bean.party_cd"
					      actionName="BackLoadingAction.action" 
					      task="lookUpVesselNumber" 
						  lookupTitle="Vessel No"
					      height="200"
					      width="700"
					      
					/>
				</td>
			    <td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:textfield name="bean.mv_mt_flag" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:textfield name="bean.vessel_name" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.vcn" />
				</td>
				
				</tr>
                <tr>
				     <td><g:Fieldlabel text="Agent" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.agent_nm" /> 
						<s:hidden name="bean.party_cd" /> 
						<s:textfield name="bean.agent_nm" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						<g:Lookup 
						  lookupID="lookUpAgent"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Agent Name,Agent Code"
					      textFieldNames="bean.agent_nm,bean.party_cd"
					      actionName="BackLoadingAction.action" 
					      task="lookUpAgent" 
						  lookupTitle="Agent"
					      height="200"
					      width="700" 
					      paramFieldNames="Vessel No"
						  paramLists="bean.vessel_no"
					       />
					</td>
				
					
					 <td><g:Fieldlabel text="Import/ Export/ Transhipment Flag" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.imp_exp_trns_flg" /> 
						<s:select name="bean.imp_exp_trns_flg" label="Import/ Export/ Transhipment Flag"
						list="importExportTranshipmentFlagDesc" listKey="key" listValue="value" headerKey="I"  />
					</td>
				
				<tr>
				
				 <tr>
				     <td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.pcs_cargo_desc" /> 
						<s:hidden name="bean.pcs_cargo_cd" /> 
						<s:textfield name="bean.pcs_cargo_desc" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						<g:Lookup 
						  lookupID="lookUpCargo"
				          fieldNames="pcs_cargo_desc,pcs_cargo_cd"
						  columnNames="Cargo"
					      textFieldNames="bean.pcs_cargo_desc,bean.pcs_cargo_cd"
					      actionName="BackLoadingAction.action" 
					      task="lookUpCargo" 
						  lookupTitle="Cargo"
					      height="200"
					      width="700"  />
					</td>
					
					 <td><g:Fieldlabel text="Cargo Tonnage" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_car_tonn" /> 
						<s:textfield name="bean.tot_car_tonn" size="20" maxlength="12" cssClass="rightToLeft" /> 
					</td>
				
				<tr>
				
				 <tr>
				     <td><g:Fieldlabel text="SV Agent" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.sv_agent_name" /> 
						<s:hidden name="bean.sv_agent_cd" /> 
						<s:textfield name="bean.sv_agent_name" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						<g:Lookup 
						  lookupID="lookUpSVAgent"
				          fieldNames="sv_agent_name,sv_agent_cd"
						  columnNames="SV Agent,SV Agent Code"
					      textFieldNames="bean.sv_agent_name,bean.sv_agent_cd"
					      actionName="BackLoadingAction.action" 
					      task="lookUpSVAgent" 
						  lookupTitle="SV Agent"
					      height="200"
					      width="700"
					      
					/>
					</td>
					
					 <td><g:Fieldlabel text="Cargo Origin Country" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.origin_Country_nm" /> 
						<s:hidden name="bean.origin_country_cd" /> 
						<s:textfield name="bean.origin_Country_nm" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						<g:Lookup 
						  lookupID="lookUpCargoOriginCountry"
				          fieldNames="origin_Country_nm,origin_country_cd"
						  columnNames="Cargo Origin Country,Cargo Origin Country Code"
					      textFieldNames="bean.origin_Country_nm,bean.origin_country_cd"
					      actionName="BackLoadingAction.action" 
					      task="lookUpCargoOriginCountry" 
						  lookupTitle="Cargo Origin Country"
					      height="200"
					      width="700"
					      
					/>
					
					</td>
				
				<tr>
				 <tr>
				     <td><g:Fieldlabel text="Transhipment Port" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.trans_port_nm" /> 
						<s:hidden name="bean.trans_port_cd" /> 
						<s:textfield name="bean.trans_port_nm" size="20" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
				 <!--		<g:Lookup 
						  lookupID="lookUpTranshipment"
				          fieldNames="trans_port_nm,trans_port_cd"
						  columnNames="Transhipment Port"
					      textFieldNames="bean.trans_port_nm,bean.trans_port_cd"
					      actionName="BackLoadingAction.action" 
					      task="lookUpTranshipment" 
						  lookupTitle="Transhipment Port"
					      height="200"
					      width="700"
					      
					/>-->
				  	<input type="button" onclick="scrollLoadLookup('BackLoadingAction.action?task=lookupPort','X,bean.trans_port_nm,X,bean.trans_port_cd',null,this)" value="...">
					</td>
					
					 <td><g:Fieldlabel text="Cargo Destination" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo_dest_nm" /> 
						<s:hidden name="bean.cargo_dest" /> 
						<s:textfield name="bean.cargo_dest_nm" size="20" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
					<!--  	<g:Lookup 
						  lookupID="lookUpCargoDestination"
				          fieldNames="cargo_dest_nm,cargo_dest"
						  columnNames="Cargo Destination"
					      textFieldNames="bean.cargo_dest_nm,bean.cargo_dest"
					      actionName="BackLoadingAction.action" 
					      task="lookUpCargoDestination" 
						  lookupTitle="Cargo Destination"
					      height="200"
					      width="700"
					      
					/>-->
					<input type="button" onclick="scrollLoadLookup('BackLoadingAction.action?task=lookupPorts','X,bean.cargo_dest_nm,X,bean.cargo_dest',null,this)" value="...">
					</td>
				
				<tr>
				
			
    </table>
  </div> 
   
		<table width="100%">

			 <tr>
			 	<td align="center">
			 		<g:MultiEntryButton task="onOkClickForBackLoading" buttonId="vessel.transaction.backLoading.okGrid" 
			 		classStyle="button_example" buttonLabel="OK" gridID="backLoading_grid_id" />
				</td>
			 </tr>
	   </table>
	
	<g:Grid tableLabel="Back Loading:"
			detailLinkAccessID="vessel.transaction.backLoading.show.backLoadingOk.grid.hyperlink"
	        fieldNames="vessel_no,vessel_name,imp_exp_trns_flgDesc,pcs_cargo_desc,tot_car_tonn,sv_agent_name,cargo_dest"
			columnNames="Vessel&nbsp;No,Vessel&nbsp;Name,Import/Export/Transhipment,Cargo,Cargo&nbsp;Tonnage,SV&nbsp;Agent,Cargo Destination"
			columnLengths="15,15,15,15,15,10,10,10"
			hyperLinkdField="vessel_no" 
			primaryKeys="sl_no"
			actionName="BackLoadingAction.action" 
			task="onOkGridClickForBackLoading" 
			tableHeightInPx="200"
			gridID="backLoading_grid_id"
	    	tableHeightInPx="160"
		
	/>
				
	
	<table width="100%">
	             <%
				 
				 if(controller.util.ControllerUtil.multiEntryIsGridEntryFound(request,new String[]{"backLoading_grid_id"}))
				   {				   					
				   
					
				%>	 
	    	<tr>
				<td align="center">
					<g:SubmitButton buttonId="vessel.transaction.backLoading.add.save" classStyle="button_example" buttonLabel="Save" />
				</td>
			</tr>
			<%
				   }
				   else
				   {  
					   
				   }
			%>	
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to Back Loading Show Page"  task="show" />	          
			</td>
		</tr>
	</table>
	
	</s:form>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 	
	<jsp:include page="/jsp/common/footer.jsp" />
	<script>
	$(document).ready(function(){

		setAutoComplete('BackLoadingAction.action','LookUpTranshipment','bean.trans_port_nm,bean.trans_port_cd',0, 'Port Of Origin,170', null);
		setAutoComplete('BackLoadingAction.action','LookUpCargoDestination','bean.cargo_dest_nm,bean.cargo_dest',0, 'PCS Port Code,170', null);
		
		$(window).keydown(function(event){
		    if(event.keyCode == 13) {
		      event.preventDefault();
		      return false;
		    }
		  }
	 
	 
	 );
	});
	</script>
</body>
</html>