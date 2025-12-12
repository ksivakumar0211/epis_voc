<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="RailReceiptAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<div align="center" >
	<div align="left" style="width:99%;" id="tabberidx" class="tabber" >

	<!--Header starts-->
	<div class="tabbertab" style="height:490px;">
	<H2>Header</H2>
	<table>
	<s:hidden name="bean.srl_no" />
	<!-- R1 Start -->
	<tr>
	<td width="150"><g:Fieldlabel text="Rail&nbsp;Receipt&nbsp;Number" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.rr_no" /> 
		<s:textfield name="bean.rr_no" size="20" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Rail&nbsp;Receipt&nbsp;Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.rr_dt_s" /> 
		<s:textfield name="bean.rr_dt_s" size="17" readonly="true"
		             cssClass="readOnlyTextBox" />     			
		<input type=button class=calB onclick="g_Calendar.show(event,'bean.rr_dt_s',true,'dd-mm-yyyy')" >
	</td>
	</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		<tr>
				<td><g:Fieldlabel text="Rail&nbsp;Receipt&nbsp;Receive&nbsp;Date" isRequired="true" /></td>
				<td width="500">
					<s:fielderror fieldName="bean.rr_recv_dt_s" /> 
					<s:textfield name="bean.rr_recv_dt_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.rr_recv_dt_s',true,'dd-mm-yyyy')" >
					</td>
				<td width="20" ><g:Fieldlabel text="Foreign/Local" /></td>
			 	<td>  
			 		<s:fielderror fieldName="bean.foreign_local_flag" /> 
			    	<s:select name="bean.foreign_local_flag" label="Foreign/Local"
						list="foreignLocalFlagDesc" listKey="key" listValue="value" headerKey="Y"
				/> 
				</td>
		</tr>
		<!-- R2 End -->
		
		<tr>
		         <td><g:Fieldlabel text="Rake No" isRequired="true" /></td>
						<td width="350px">
					    <s:fielderror fieldName="bean.rake_no" /> 
					    <s:textfield name="bean.rake_no" size="20" maxlength="20"  readonly="true" cssClass="readOnlyTextBox"/>
					    <g:Lookup 
							  lookupID="lookUpRakeNo"
					          fieldNames="rake_no,agentNm,agent_cd,agent_category"
							  columnNames="Rake No,Agent Name,Agent Code,Agent Category"
						      textFieldNames="bean.rake_no,bean.agentName,bean.agent_cd,bean.agent_category"
						      actionName="RailReceiptAction.action" 
						      task="lookUpRakeNo" 
							  lookupTitle="Rake No"
						      height="200"
						      width="350"
						/>
					</td>
				<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
					<td width="450px">
					    <s:fielderror fieldName="bean.agent_cd" />
					    <s:textfield name="bean.agentName" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
					    <s:textfield name="bean.agent_cd" size="10" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:textfield name="bean.agent_category" size="2" readonly="true" cssClass="readOnlyTextBox"/>
						
						<%-- <s:hidden name="bean.agent_cd" />  --%>
						<%-- <g:Lookup 
							  lookupID="lookupAgentCd"
					          fieldNames="agent_nm,party_cd,agent_category"
							  columnNames="Agent,Agent Code,Category"
						      textFieldNames="bean.agentName,bean.agent_cd,bean.agent_category"
						      actionName="RailReceiptAction.action" 
						      task="lookupAgent" 
							  lookupTitle="Agent Info"
						      height="300"
						      width="450"
						      /> --%>
			</td>
			
			</tr>
		
	<!-- R3 Start -->
		<tr>
		
		    	<td><g:Fieldlabel text="From&nbsp;Station" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.frmStnNm" /> 
						<s:textfield name="bean.frmStnNm" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.from_stn" /> 
						<g:Lookup 
							  lookupID="lookupStationFrom"
					          fieldNames="stn_name,stn_cd"
							  columnNames="Source Station"
						      textFieldNames="bean.frmStnNm,bean.from_stn"
						      actionName="RailReceiptAction.action" 
						      task="lookupStation" 
							  lookupTitle="Source Station"
						      height="200"
						      width="350"
						/>
			</td>
			<td><g:Fieldlabel text="To&nbsp;Station" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.toStnNm" /> 
						<s:textfield name="bean.toStnNm" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.to_stn" /> 
						<g:Lookup 
							  lookupID="lookupStation"
					          fieldNames="stn_name,stn_cd"
							  columnNames="Destination Station"
						      textFieldNames="bean.toStnNm,bean.to_stn"
						      actionName="RailReceiptAction.action" 
						      task="lookupStation" 
							  lookupTitle="Destination Station"
						      height="200"
						      width="350"
						/>
			</td> 
		
			
		</tr>
		<!-- R3 End -->
	<!-- R4 Start -->
		<tr>
		   <td><s:hidden name="bean.inv_no" /></td>
		     <td><s:hidden name="bean.agentNm" /></td>
		     <td><s:hidden name="bean.handle_agent_cd" /></td>
			
			<%-- <td><g:Fieldlabel text="Invoice&nbsp;Number" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.inv_no" /> 
					    <s:textfield name="bean.inv_no" size="10" maxlength="10" />
					</td>
			
			<td><g:Fieldlabel text="Handle&nbsp;Agent" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.agentNm" /> 
						<s:textfield name="bean.agentNm" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.handle_agent_cd" /> 
						<g:Lookup 
							  lookupID="lookupAgent"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Handle Agent"
						      textFieldNames="bean.agentNm,bean.handle_agent_cd"
						      actionName="RailReceiptAction.action" 
						      task="lookupAgent" 
							  lookupTitle="Handle Agent"
						      height="200"
						      width="350"
						      />
					</td> --%>
		
		</tr>
		<!-- R4 End -->
		<tr>
		 <td><s:hidden name="bean.freight_amt" /></td>
		 <td><s:hidden name="bean.other_charge" /></td>
		
		<%-- <td><g:Fieldlabel text="Freight&nbsp;Amount" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.freight_amt" /> 
					    <s:textfield name="bean.freight_amt" size="10" maxlength="10" />
					</td>
			<td><g:Fieldlabel text="Other&nbsp;Charge" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.other_charge" /> 
					    <s:textfield name="bean.other_charge" size="10" maxlength="10" />
					</td> --%>
			
			
		</tr>
		
	<!-- R5 Start -->
		<tr>
			
			
			<td width="150"><g:Fieldlabel text="From Owning Railway" isRequired="false"/></td>
			<td width = "350px">
				<s:fielderror fieldName="bean.from_or_cd" /> 
				<s:textfield name="bean.orDesc" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
		        <s:hidden name="bean.from_or_cd" />         
				<g:Lookup 
						  lookupID="lookupOwingRailway"
				          fieldNames="or_desc,or_cd"
						  columnNames="From Owning Railway"
					      textFieldNames="bean.orDesc,bean.from_or_cd"
					      actionName="RailReceiptAction.action" 
					      task="lookupOwingRailway" 
						  lookupTitle="Owning Railway"
					      height="200"
					      width="400"
				/>
			</td>
			</tr>
			<!-- R5 End -->
			
		<!-- R6 Start -->
		
		<!-- R6 End -->
		<!-- R7 Start -->
		<tr>
		 <td><s:hidden name="bean.surcharge" /></td>
		 <td><s:hidden name="bean.remark" /></td>
		
		<%-- <td><g:Fieldlabel text="Surcharge" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.surcharge" /> 
					    <s:textfield name="bean.surcharge" size="10" maxlength="10" />
					</td>
			<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.remark" /> 
					    <s:textfield name="bean.remark" size="10" maxlength="10" />
					</td> --%>
				
		<!-- R7 End -->
	<!-- R8 Start -->	
	
	<tr>
	<td><g:Fieldlabel text="Total&nbsp;Chargeable&nbsp;Weight" isRequired="true" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.total_chargeable_wt" /> 
					    <s:textfield name="bean.total_chargeable_wt" size="10" maxlength="10" />
					</td>
					</tr>
	<!-- R8 End -->		
	
	</table>
	</div>
	<!--Header ends-->
	
	<!--Detail starts-->
	
	<div class="tabbertab" id="cargoTab" style="height:490px;overflow: auto;"  >
	<H2>Wagon Detail</H2>
	<div style="color:#0000FF;display:block;border-width: 1px; border-style: solid; border-color: #33CCFF;" >
	<table>
	<tr>
	<!-- PK -->
	<s:hidden name="wagonBean.rr_no" />
	<s:hidden name="wagonBean.srl_no" />
	<!-- PK -->
	<!-- R1 Start -->
	
		
			<td width="150"><g:Fieldlabel text="Wagon&nbsp;Number" isRequired="true" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.wagon_no" /> 
					    <s:textfield name="wagonBean.wagon_no" size="15" maxLength="11" />
					</td>
	
			<td><g:Fieldlabel text="Owning&nbsp;Railway" isRequired="false" /></td>
			<td width = "190">
				<s:fielderror fieldName="wagonBean.or_cd" /> 
				<s:textfield name="wagonBean.orDesc" size="40"  readonly="true" cssClass="readOnlyTextBox"
					         />
		        <s:hidden name="wagonBean.or_cd" />         
				<g:Lookup 
						  lookupID="lookupOrCd"
				          fieldNames="or_desc,or_cd"
						  columnNames="Owning Railway"
					      textFieldNames="wagonBean.orDesc,wagonBean.or_cd"
					      actionName="RailReceiptAction.action" 
					      task="lookupOwingRailway" 
						  lookupTitle="Owning Railway"
					      height="200"
					      width="400"
				/>
			</td>
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Wagon&nbsp;Type" isRequired="true" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.wagon_type_cd" /> 
					    <s:textfield name="wagonBean.wagonType" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					    <s:hidden name="wagonBean.wagon_type" />         
				<g:Lookup 
						  lookupID="lookupWagonType"
				          fieldNames="wagon_type_desc,wagon_type_cd"
						  columnNames="Wagon Type"
					      textFieldNames="wagonBean.wagonType,wagonBean.wagon_type"
					      actionName="RailReceiptAction.action" 
					      task="lookupWagonType" 
						  lookupTitle="Wagon Type"
					      height="200"
					      width="400"
				/>
					</td>
			<td><g:Fieldlabel text="Carrying&nbsp;Capacity" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.cc" /> 
					    <s:textfield name="wagonBean.cc" size="10" maxlength="10" cssClass="rightToLeft" />
					</td>					
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->	
		<tr>
		<td width="50" ><g:Fieldlabel text="Load/Empty" /></td>
			 <td>  <s:fielderror fieldName="wagonBean.load_empty_flag" /> 
			   <s:select name="wagonBean.load_empty_flag" label="Cargo/Container"
				list="loadEmptyFlagDesc" listKey="key" listValue="value" headerKey="Y"
			/></td>
		<td><g:Fieldlabel text="Tare Weight" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.tare_wt" /> 
					    <s:textfield name="wagonBean.tare_wt" size="10" maxlength="10" />
					</td>	
		</tr>
		 <!--D3 End-->
		  <!-- D4 Start -->
		  <tr>
		  <td width="50" ><g:Fieldlabel text="Cargo/Container" isRequired="true"/></td>
			 <td>  <s:fielderror fieldName="wagonBean.cargo_cont_flag" /> 
			   <s:select name="wagonBean.cargo_cont_flag" label="Cargo/Container"
				list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="Y" onchange="enableDisable();disensdiv();makeClear()"/>
				</td>
			</tr>
				</table>	
			</div>
		<!-- D4 End -->
		<br/>
		<!-- D5 Start -->
		<div id="cargo_container_flag_div" style="color:#0000FF;display:none;border-width: 1px; border-style: solid; border-color: #33CCFF;background-color:#F0FFF0;" >		
		<table>
		<tr>
			<td><g:Fieldlabel text="Container No.1" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.cont_no1" /> 
					    <s:textfield name="wagonBean.cont_no1" size="15" maxlength="11" />
					</td>
			<td><g:Fieldlabel text="Container No.2" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.cont_no2" /> 
					    <s:textfield name="wagonBean.cont_no2" size="15" maxlength="11" />
					</td>					
		</tr>
		<!-- D5 End -->
		<!-- D6 Start -->
		  <tr>
			<td><g:Fieldlabel text="Container Size 1" isRequired="false" /></td>
						<td>  <s:fielderror fieldName="wagonBean.cont_size1" /> 
			   			<s:select name="wagonBean.cont_size1" label="Cargo/Container"
								  list="contSize1Desc" listKey="key" listValue="value" headerKey="Y" onchange="enableDisable()"/>
						</td>
			<td><g:Fieldlabel text="Container Size 2" isRequired="false" /></td>
						<td>  <s:fielderror fieldName="wagonBean.cont_size2" /> 
			   			<s:select name="wagonBean.cont_size2" label="Cargo/Container"
								  list="contSize2Desc" listKey="key" listValue="value" headerKey="Y" onchange="enableDisable()"/>
						</td>						
		</tr>
		<!-- D6 End -->
		<!--  D7 Start -->
		  <tr>
			<td width="50" ><g:Fieldlabel text="Container1&nbsp;Load&nbsp;Empty&nbsp;Flag" isRequired="false"/></td>
			<td>   <s:fielderror fieldName="wagonBean.cont1_load_empty_flag" /> 
			   <s:select name="wagonBean.cont1_load_empty_flag" label="Container1&nbsp;Load&nbsp;Empty&nbsp;Flag"
				list="cont1LoadEmptyFlagDesc" listKey="key" listValue="value" headerKey="Y"
			/></td>
			<td><g:Fieldlabel text="Container2&nbsp;Load&nbsp;Empty&nbsp;Flag" isRequired="false" /></td>
						<td>   <s:fielderror fieldName="wagonBean.cont2_load_empty_flag" /> 
			   <s:select name="wagonBean.cont2_load_empty_flag" label="Container2&nbsp;Load&nbsp;Empty&nbsp;Flag"
				list="cont2LoadEmptyFlagDesc" listKey="key" listValue="value" headerKey="Y"
			/></td>				
		</tr>
		<!-- D7 End -->
		</table>
			</div>
			<br/>
			<div  style="color:#0000FF;display:block;border-width: 1px; border-style: solid; border-color: #33CCFF;" >
			<table>
			<!-- D8 Start -->
				<tr>
				<td width="220px"><g:Fieldlabel text="Cargo" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.cargo_cd" /> 
								<s:textfield name="wagonBean.cargoDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
								<s:hidden name="wagonBean.cargo_cd" />
							    <s:hidden name="wagonBean.cargo_type" />
						        <s:hidden name="wagonBean.cargoTypeDesc" />  
								<g:Lookup 
									  lookupID="lookUpCargoCode"
							          fieldNames="cargo_cd_desc,cargo_category,cargo_cd,cargo_type_cd"
									  columnNames="Cargo,Cargo Category"
								      textFieldNames="wagonBean.cargoDesc,wagonBean.cargo_category,wagonBean.cargo_cd,wagonBean.cargo_type"
								      actionName="PlacementForUnloadingAction.action" 
								      task="lookUpCargoCode" 
									  lookupTitle="Cargo"
								      height="200"
								      width="450"
								      />
					</td>
				<td width="220px"><g:Fieldlabel text="Cargo Category" isRequired="false" /></td>
								<td width="300"><s:fielderror
										fieldName="wagonBean.cargo_category" /> <s:textfield
										name="wagonBean.cargo_category" size="25" readonly="true"
										cssClass="readOnlyTextBox"
										onMouseover="showTextToolTip(this.value, 100)"
										onMouseout="hideTextToolTip()" /> 
								</td>
				</tr>
		<tr>
					<td width="220px"><g:Fieldlabel text="Railway Receipt Weight (in MT)" isRequired="true" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.chargeable_wt" /> 
					    <s:textfield name="wagonBean.chargeable_wt" size="10" maxlength="10" cssClass="rightToLeft"  />
					</td>
					<td width="220px"><g:Fieldlabel text="No.of&nbsp;Bags" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.no_of_bag" /> 
					    <s:textfield name="wagonBean.no_of_bag" size="10" maxlength="10" cssClass="rightToLeft" />
					</td>					
		</tr>
		<!-- D8 End -->
		<!-- D9 Start -->
		<tr>
		<td><g:Fieldlabel text="Consignor" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.cons_cd" /> 
						<s:textfield name="wagonBean.consignorNm" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="wagonBean.cons_cd" /> 
						<g:Lookup 
							  lookupID="lookUpConsignor"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Consignor"
						      textFieldNames="wagonBean.consignorNm,wagonBean.cons_cd"
						      actionName="RailReceiptAction.action" 
						      task="lookUpConsignor" 
							  lookupTitle="Consignor"
						      height="200"
						      width="350"
						/>
					</td>
			<td><g:Fieldlabel text="Consignee" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="wagonBean.consig_cd" /> 
						<s:textfield name="wagonBean.consigneeNm" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="wagonBean.consig_cd" /> 
						<g:Lookup 
							  lookupID="lookUpConsignee"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Consignee"
						      textFieldNames="wagonBean.consigneeNm,wagonBean.consig_cd"
						      actionName="RailReceiptAction.action" 
						      task="lookUpConsignee" 
							  lookupTitle="Consignee"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
		
		<!-- D9 End -->	
		<!-- D10 Start -->		
		<tr>
		
		<td width="50" ><g:Fieldlabel text="Wagon Arrival" /></td>
			<td>   <s:fielderror fieldName="wagonBean.wagon_arr_flag" /> 
			   <s:select name="wagonBean.wagon_arr_flag" label="Cargo/Container"
				list="wagonArrFlagDesc" listKey="key" listValue="value" headerKey="Y"
			/></td>
		</tr>
		
		<!-- D10 End -->	
		</table>
			</div>
	<table width="100%">
		<tr>
			<td align="right">
		 		<g:MultiEntryButton task="onOkClickForWagonOnEditPage" 
		 		 buttonId="railwayOperation.transaction.railReceipt.detailtab.ok" buttonLabel="OK" gridID="wagon_grid_id"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Wagon Detail:"
	        		fieldNames="sl_no,wagon_no,orDesc,wagon_type,chargeable_wt,cargo_cont_flag"
					columnNames="SL No.,Wagon Number,Owing Railway,Wagon Type,Railway Receipt Weight,Cargo/Container"
					columnLengths="5,20,25,20,20,20"
					hyperLinkdField="wagon_no"
					primaryKeys="rr_no,srl_no,wagon_no"
					actionName="RailReceiptAction.action" 
					task="onGridClickForWagon" 
					tableHeightInPx="170"
					gridID="wagon_grid_id"
					
					deleteLinkAccessID="railwayOperation.transaction.railReceipt.tab1.delete"
					deleteLink="RailReceiptAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
					 />
			
			
	</div>
	<!--Detail ends-->
    </div>
	</div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="railwayOperation.transaction.railReceipt.edit.save" buttonLabel="Save"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
</s:form>
<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink text="Back to Rail Receipt Show" task="show" />
		</td>
	</tr>
</table>
<jsp:include page="/jsp/common/footer.jsp"  />
<script> 
//type="text/javascript">
<%
Object isPageViewModeEnabled = request.getAttribute("_DISABLE_WAGON");
%>
<% if(isPageViewModeEnabled != null && ((String)isPageViewModeEnabled).equals("true")){ %>
 makeDisableWagonNo();
<%} %>

function  makeDisableWagonNo()
{
	var wagonTypeLOVid=document.getElementById("b_lookupWagonType");
	wagonTypeLOVid.style.display='none';
	
	var owingRailwayLOVid=document.getElementById("b_lookupOrCd");
	owingRailwayLOVid.style.display='none';
	
	document.forms[0].elements['wagonBean.wagon_no'].readOnly=true;
	document.forms[0].elements['wagonBean.wagon_no'].className='readOnlyTextBox';
}

enableDisable();
function enableDisable()
{
	var cargocntFlg = document.forms[0].elements['wagonBean.cargo_cont_flag'].value;
	if(cargocntFlg == 'T')
	{
		//	var cargoTypeLOVid=document.getElementById("b_lookUpCargoType");
		//	cargoTypeLOVid.style.display="none";
				
			var cargoLOVid=document.getElementById("b_lookUpCargoCode");
			cargoLOVid.style.display="none";
		
		document.forms[0].elements['wagonBean.cont_no1'].readOnly='';
		document.forms[0].elements['wagonBean.cont_no1'].className ='';
		
		document.forms[0].elements['wagonBean.cont_no2'].readOnly='';
		document.forms[0].elements['wagonBean.cont_no2'].className ='';
		
		document.forms[0].elements['wagonBean.cont_size1'].readOnly='';
		document.forms[0].elements['wagonBean.cont_size1'].className ='';
		document.forms[0].elements['wagonBean.cont_size1'].disabled=false;
		
		document.forms[0].elements['wagonBean.cont_size2'].readOnly='';
		document.forms[0].elements['wagonBean.cont_size2'].className ='';
		document.forms[0].elements['wagonBean.cont_size2'].disabled=false;
	}
	if(cargocntFlg == 'C')
	{
		document.forms[0].elements['wagonBean.cont_no1'].value='';
		document.forms[0].elements['wagonBean.cont_no1'].readOnly=true;
		document.forms[0].elements['wagonBean.cont_no1'].className ='readOnlyTextBox';
		
		document.forms[0].elements['wagonBean.cont_no2'].value='';
		document.forms[0].elements['wagonBean.cont_no2'].readOnly=true;
		document.forms[0].elements['wagonBean.cont_no2'].className ='readOnlyTextBox';
		
		document.forms[0].elements['wagonBean.cont_size1'].value=' ';
		document.forms[0].elements['wagonBean.cont_size1'].disabled=true;
				
		document.forms[0].elements['wagonBean.cont_size2'].value='';
		document.forms[0].elements['wagonBean.cont_size2'].disabled=true;
				
	//	var cargoTypeLOVid=document.getElementById("b_lookUpCargoType");
	//	cargoTypeLOVid.style.display="inline-block";
			
		var cargoLOVid=document.getElementById("b_lookUpCargoCode");
		cargoLOVid.style.display="inline-block";
		
	}
}
/* Added By Sumoy*/
function makeClear()
{
	document.forms[0].elements['wagonBean.cont_no1'].value = "";
	document.forms[0].elements['wagonBean.cont_no2'].value = "";
	document.forms[0].elements['wagonBean.cont_size1'].value = "";
	document.forms[0].elements['wagonBean.cont_size2'].value = "";
	document.forms[0].elements['wagonBean.cont1_load_empty_flag'].value = "";
	document.forms[0].elements['wagonBean.cont2_load_empty_flag'].value = "";
	document.forms[0].elements['wagonBean.cargo_type'].value = "";
	document.forms[0].elements['wagonBean.cargo_cd'].value = "";
	document.forms[0].elements['wagonBean.cargoDesc'].value = "";
	document.forms[0].elements['wagonBean.cargoTypeDesc'].value = "";
}
disensdiv();
function disensdiv()
{
 var cargoContainerFlagValue = document.forms[0].elements['wagonBean.cargo_cont_flag'].value;
 
 if(cargoContainerFlagValue=='T')
	 {
	 document.getElementById('cargo_container_flag_div').style.display='block'; 
	 }
 else{
	 document.getElementById('cargo_container_flag_div').style.display='none';
     }
}
/* Sumoy Ends */


	
</script>
</body>
</html>