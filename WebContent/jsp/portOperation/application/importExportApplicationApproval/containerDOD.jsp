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

<s:form action="ImportExportApplicationDODApprovalAction" method="POST">

	<s:hidden name="task" value="done" />
	<s:hidden name="pk" value="" />
	
	<s:hidden name="containerDODBean.ia_ea_no" />
	<s:hidden name="containerDODBean.ia_ea_amend_srl_no" />
	<s:hidden name="containerDODBean.container_srl_no" />
	<s:hidden name="containerDODBean.item_no" />
	<div align="center" style="overflow : auto;" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<div class="tabbertab" style="height:360px;overflow: auto;" >
			<H2>Container</H2>
				<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Container&nbsp;Number" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.container_no" /> 
						<s:textfield name="bean.container_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
					</td>
					
					<td><g:Fieldlabel text="Container&nbsp;Category" isRequired="false" /></td>
					<td width="300">
						<s:select name="bean.container_category" label="Category"
							list="containerCatagoryDesc" listKey="key" listValue="value" headerKey="OWC" disabled="true"/>
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>	
					<td><g:Fieldlabel text="Container Code" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.container_iso_name" /> 
						<s:textfield name="bean.container_iso_name" size="30" maxlength="200" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="PCS Container&nbsp;Code" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.pcs_container_iso_cd" /> 
						<s:textfield name="bean.pcs_container_iso_cd" size="30"  readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.ctr_iso_cd" /> 
					</td>
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Loaded&nbsp;Container Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ctr_load_name" /> 
						<s:textfield name="bean.ctr_load_name" size="30" maxlength="200" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="PCS Code of Loaded Container Type" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.pcs_ctr_load_cd" /> 
						<s:textfield name="bean.pcs_ctr_load_cd" size="30" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.ctr_load_cd" />
					</td>
				</tr>
				<!-- 3 -->
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Line No" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.line_no" /> 
						<s:textfield name="bean.line_no" size="5" maxlength="3" readonly="true" cssClass="readOnlyTextBox" cssClass="rightToLeft"/>
					</td>
					
					<td><g:Fieldlabel text="Sub Line No" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.sub_line_no" /> 
						<s:textfield name="bean.sub_line_no" size="5" maxlength="3" readonly="true" cssClass="readOnlyTextBox" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!-- 4 -->
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Container&nbsp;Status" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.container_status" /> 
						<s:select name="bean.container_status" label="Category"
							list="containerStatusDesc" listKey="key" listValue="value" headerKey="F" disabled="true" />
					</td>
					<td><g:Fieldlabel text="Container&nbsp;Temp" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.container_temp" /> 
						<s:textfield name="bean.container_temp" size="5" maxlength="4" readonly="true" cssClass="readOnlyTextBox" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!-- 5 -->
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Loading Port" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.port_of_loading_name" /> 
						<s:textfield name="bean.port_of_loading_name" size="30" maxlength="300" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="PCS&nbsp;Code&nbsp;of&nbsp;Loading&nbsp;Port" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.pcs_loading_port_cd" /> 
						<s:textfield name="bean.pcs_loading_port_cd" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.port_of_loading" />
					</td>
				</tr>
				<!-- 6 -->
				<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Discharge Port" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.port_of_discharge_name" /> 
						<s:textfield name="bean.port_of_discharge_name" size="30" maxlength="300" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="PCS&nbsp;Code&nbsp;of&nbsp;Discharge&nbsp;Port" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.pcs_discharge_port_cd" /> 
						<s:textfield name="bean.pcs_discharge_port_cd" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.port_of_discharge" />
					</td>
				</tr>
				<!-- 7 -->
			</table>
				
				
			</div>
	
	
	<div class="tabbertab" style="height:360px;overflow: auto;">
	<H2>Container Detail</H2>
	<table>
			<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.cargo_name" /> 
						<s:textfield name="containerDODBean.cargo_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						
						<g:Lookup 
							  lookupID="lookUpCargo"
					          fieldNames="cargo_cd_desc,pcs_cargo_cd,cargo_cd"
							  columnNames="Cargo,PCS Code"
						      textFieldNames="containerDODBean.cargo_name,containerDODBean.pcs_cargo_cd,containerDODBean.cargo_cd"
						      actionName="ImportExportApplicationAction.action" 
						      task="lookUpCargo" 
							  lookupTitle="Cargo"
						      height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="PCS&nbsp;Cargo&nbsp;Code" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="containerDODBean.pcs_cargo_cd" /> 
						<s:textfield name="containerDODBean.pcs_cargo_cd" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="containerDODBean.cargo_cd" /> 
					</td>
				</tr>
			<!-- 1 -->
			<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Hazardous" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.hazardious_cargo" /> 
						<s:select name="containerDODBean.hazardious_cargo" label="Hazardous"
							list="hazardousCargoDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
					<td><g:Fieldlabel text="Description&nbsp;of&nbsp;Goods" isRequired="true" /></td>
					<td >
						<s:fielderror fieldName="containerDODBean.description_of_goods" /> 
						<s:textfield name="containerDODBean.description_of_goods" size="30" maxlength="256"/> 
					</td>
				</tr>
			<!-- 2 -->
			<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Line No" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.line_no" /> 
						<s:textfield name="containerDODBean.line_no" size="5" maxlength="3" cssClass="rightToLeft"/>
					</td>
					<td><g:Fieldlabel text="Sub Line No" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="containerDODBean.sub_line_no" /> 
						<s:textfield name="containerDODBean.sub_line_no" size="5" maxlength="3" cssClass="rightToLeft"/>
					</td>
				</tr>
			<!-- 3 -->
			<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Consignee&nbsp;name" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.consignee_name" /> 
						<s:textfield name="containerDODBean.consignee_name" size="30" maxlength="256"/> 
					</td>
					<td><g:Fieldlabel text="Consignor name" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="containerDODBean.consignor_name" /> 
						<s:textfield name="containerDODBean.consignor_name" size="30" maxlength="256"/> 
					</td>
				</tr>
			<!-- 4 -->
			<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Notifying&nbsp;Party" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.notifying_party" /> 
						<s:textfield name="containerDODBean.notifying_party" size="30" maxlength="256"/> 
					</td>
					<td><g:Fieldlabel text="Quantity" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="containerDODBean.quantity_weight" /> 
						<s:textfield name="containerDODBean.quantity_weight" size="14" maxlength="13" cssClass="rightToLeft"/> 
					</td>
				</tr>
			<!-- 5 -->
			<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.quantity_uom_name" />
						<s:textfield name="containerDODBean.quantity_uom_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/> 
						
						<g:Lookup 
						  lookupID="lookUpUOMConventional"
				          fieldNames="uom_desc,pcs_uom_cd,uom_cd"
						  columnNames="UOM,PCS Code"
					      textFieldNames="containerDODBean.quantity_uom_name,containerDODBean.pcs_uom_code,containerDODBean.quantity_uom"
					      actionName="ImportExportApplicationAction.action" 
					      task="lookUpUom" 
						  lookupTitle="Unit of Measurement"
					      height="200"
					      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="PCS UOM Code" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="containerDODBean.pcs_uom_code" /> 
						<s:textfield name="containerDODBean.pcs_uom_code" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="containerDODBean.quantity_uom" /> 
					</td>
				</tr>
			<!-- 6 -->
			
			<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Loading Port" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.port_of_loading_name" /> 
						<s:textfield name="containerDODBean.port_of_loading_name" size="30" maxlength="300" readonly="true" cssClass="readOnlyTextBox"/>
						
						<g:Lookup 
						  lookupID="lookUpLoadingPort"
				          fieldNames="port_nm,pcs_port_cd,port_cd"
						  columnNames="Port,PCS Code"
					      textFieldNames="containerDODBean.port_of_loading_name,containerDODBean.pcs_loading_port_cd,containerDODBean.port_of_loading"
					      actionName="ImportExportApplicationAction.action" 
					      task="lookUpPort" 
						  paramFieldNames="Port of Discharge"
					      paramLists="containerDODBean.port_of_discharge"
					  	  isParamListsNullable="Y"
						  lookupTitle="Port of Loading"
					      height="200"
					      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="PCS&nbsp;Code&nbsp;of&nbsp;Loading&nbsp;Port" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.pcs_loading_port_cd" /> 
						<s:textfield name="containerDODBean.pcs_loading_port_cd" size="30" maxlength="300" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="containerDODBean.port_of_loading" />
					</td>
					
				</tr>
			<!-- 7 -->	
			<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="FOB/CIF" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.fob_cif" /> 
						<s:textfield name="containerDODBean.fob_cif" size="5" maxlength="5" cssClass="rightToLeft"/> 
					</td>
					
					<td><g:Fieldlabel text="Marks on pack" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="containerDODBean.marks_on_packages" /> 
						<s:textfield name="containerDODBean.marks_on_packages" size="30" maxlength="200"/> 
					</td>
				</tr>
			<!-- 8 -->	
			<!-- 9 -->
				<tr>
					<td><g:Fieldlabel text="Discharge Port" isRequired="false" /></td>
					<td width="300">
					<s:fielderror fieldName="containerDODBean.port_of_discharge_name" /> 
					<s:textfield name="containerDODBean.port_of_discharge_name" size="30" maxlength="300" readonly="true" cssClass="readOnlyTextBox"/> 
					
					<g:Lookup 
							  lookupID="lookUpDischargePort"
					          fieldNames="port_nm,pcs_port_cd,port_cd"
							  columnNames="Port,PCS Code"
						      textFieldNames="containerDODBean.port_of_discharge_name,containerDODBean.pcs_discharge_port_cd,containerDODBean.port_of_discharge"
						      actionName="ImportExportApplicationAction.action" 
						      task="lookUpPort" 
							  lookupTitle="Port of Discharge"
							  paramFieldNames="Port of Loading"
						      paramLists="containerDODBean.port_of_loading"
						  	  isParamListsNullable="Y"
						      height="200"
						      width="350"
					/>
					</td>
					
					<td><g:Fieldlabel text="PCS&nbsp;Code&nbsp;of&nbsp;Discharge&nbsp;Port" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="containerDODBean.pcs_discharge_port_cd" /> 
						<s:textfield name="containerDODBean.pcs_discharge_port_cd" size="30" maxlength="300" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="containerDODBean.port_of_discharge" />
					</td>
				</tr>
			<!-- 9 -->
			</table>
	
	<g:Grid tableLabel="Container Detail:"
			fieldNames="cargo_name,hazardious_cargo_desc,description_of_goods"
			columnNames="Cargo,Hazardous Cargo,Description of Goods"
			columnLengths="20,20,20"
			hyperLinkdField="cargo_name" 
			primaryKeys="ia_ea_no,ia_ea_amend_srl_no,container_srl_no,item_no"
			actionName="ImportExportApplicationDODApprovalAction.action" 
			task="onGridClickContainerDOD" 
			tableHeightInPx="190"
			gridID="CONTAINER_DOD_GRID"
			
			/>
	
	
	</div>

	
	</div></div>
	
	<table width=100% >
	   	<tr align="right">
			<td align=right>
				<g:SubmitButton buttonId="portOperation.application.importExportApplicationApproval.DOD.done" 
								buttonLabel="Done"/></td>
		</tr>
	</table>
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Import/Export Application Approval Show Page" 
						     linkAccessId="portOperation.application.importExportApplication.show"
						     task="show" />	          
			</td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
</s:form>
 <jsp:include page="/jsp/common/footer.jsp"  />	
</body>

<script type="text/javascript">
changeInputsReadonly();
function changeInputsReadonly()
{
	var els = document.getElementsByTagName('select');
	for(var i=0;i<els.length;i++ )
	{	
			els[i].disabled=true;
	}
  	els = document.getElementsByTagName('textarea');
	for(var i=0;i<els.length;i++ )
	{
	    //els[i].className='labeltext_readonly';
		els[i].className='readOnlyTextBox';
	    els[i].readOnly=true;
	}

    els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='text' || els[i].type=='password')
	    {
	      //els[i].className='labeltext_readonly';  
	    	els[i].className='readOnlyTextBox';
	      els[i].readOnly=true;
	    }
//	    if(els[i].type=='button'|| els[i].type=='submit' || els[i].type=='file')
//	    {
//	    	els[i].disabled=true;
//	    }
 		if(els[i].type=='button')
	    {
	    	els[i].disabled=true;
	    	els[i].style.display='none';
	    }
	}
	
}

<%
Object viewMode = request.getAttribute("_PAGE_VIEW_MODE_ENABLED");
%>
<% if(viewMode != null && ((String)viewMode).equals("true")){ %>
buttonDisable();
<%} %>
function buttonDisable() 
{
	var els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='button')
	    {
	    	els[i].disabled=true;
	    	els[i].style.display='none';
	    }
	}
}
</script>
</html>
