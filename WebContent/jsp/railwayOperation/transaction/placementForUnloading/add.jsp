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
<script>
var placementDtlBeanDtl = "<%=request.getAttribute("placementDtlBean")%>";
</script>

	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="PlacementForUnloadingAction" enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="placementDtlBean.srl_no" />
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:430px;">
			<H2>Placement for Unloading</H2>
			<table>
			<!-- Header Starts -->
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Rake Number" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.rake_no" /> 
						<s:textfield name="bean.rake_no" size="16" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<g:Lookup 
							  lookupID="lookUpRakeNo"
					          fieldNames="rake_no,agentNm,agent_cd"
							  columnNames="Rake Number,Agent"
						      textFieldNames="bean.rake_no,bean.agentNm,bean.agent_cd"
						      actionName="PlacementForUnloadingAction.action" 
						      task="lookUpRakeNo" 
							  lookupTitle="Rake Number"
						      height="300"
						      width="450" />
					</td>
					<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.agentNm" /> 
						<s:textfield name="bean.agentNm" size="45" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.agent_cd"/>
					</td>
					
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Side" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.side_cd" /> 
						<s:textfield name="bean.sideDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/>  
						<s:hidden name="bean.side_cd" /> 
						<g:Lookup 
							  lookupID="lookUpSideCode"
					          fieldNames="side_desc,side_cd"
							  columnNames="Side"
						      textFieldNames="bean.sideDesc,bean.side_cd"
						      actionName="PlacementForUnloadingAction.action" 
						      task="lookUpSideCode" 
							  lookupTitle="Side"
						      height="200"
						      width="350" />
					</td>
					<td><g:Fieldlabel text="Line" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.line_cd" /> 
						<s:textfield name="bean.lineDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.line_cd" /> 
						<g:Lookup 
							  lookupID="lookUpLineCode"
					          fieldNames="line_desc,line_cd"
							  columnNames="Line"
						      textFieldNames="bean.lineDesc,bean.line_cd"
						      actionName="PlacementForUnloadingAction.action" 
						      task="lookUpLineCode" 
							  lookupTitle="Line"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Inside/Outside" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.inside_out_flag" /> 
						<s:select name="bean.inside_out_flag" label="Inside/Outside"
							list="insideOutFlagDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
				<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.remark" /> 
						<s:textfield name="bean.remark" size="16" maxlength="50" />
					</td>	
				</tr>
				<!-- 3 -->
				
				<!-- Header Ends -->
			</table>
			 <br>
    <div style="color:#0000FF;display:block;border-width: 1px; border-style: solid; border-color: #33CCFF;" >
	<table>
		<tr>
	<!-- Browse Button -->
			<td><g:Fieldlabel text="Upload Excel File" isRequired="true" /></td>
			<td align="center">
				<s:fielderror fieldName="bean.file_path" labelposition="left"  requiredposition="right" />
				<s:file name="bean.file_path" size="80"  label="File"/>
				<input type="button" class="button_example" value="Upload" onclick="document.forms[0].elements['task'].value='upload';document.forms[0].submit()"/>
			</td>
		</tr>
	</table>
	</div>
			
		</div>
		<div class="tabbertab" style="height:360px;overflow: auto;"  >
			<H2>Wagon Details</H2>
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
			<table>
			<!-- Detail Starts -->
			
			<!-- D1R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Wagon No" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.wagon_no" /> 
					<s:textfield name="placementDtlBean.wagon_no" size="15" maxLength="11"/> 
	     	</td>
			</tr>
			
			<tr>
	     <td><g:Fieldlabel text="Wagon Type" isRequired="true" /></td>
								<td width="300"><s:fielderror
										fieldName="placementDtlBean.wagon_type_cd" /> <s:textfield
										name="placementDtlBean.wagonTypeDesc" size="25" readonly="true"
										cssClass="readOnlyTextBox" /> <s:hidden
										name="placementDtlBean.wagon_type_cd" /> <g:Lookup
										lookupID="lookUpWagonType"
										fieldNames="wagon_type_desc,wagon_type_cd"
										columnNames="Wagon Type"
										textFieldNames="placementDtlBean.wagonTypeDesc,placementDtlBean.wagon_type_cd"
										actionName="RakeGenerationAction.action"
										task="lookUpWagonType" lookupTitle="Wagon Type" height="200"
										width="350" /></td>
	    <td><g:Fieldlabel text="Owning Railway"  /></td>
								<td width="300"><s:fielderror fieldName="placementDtlBean.or_cd" />
									<s:textfield name="placementDtlBean.orDesc" size="30" readonly="true"
										cssClass="readOnlyTextBox"
										onMouseover="showTextToolTip(this.value, 100)"
										onMouseout="hideTextToolTip()" /> <s:hidden
										name="placementDtlBean.or_cd" /> <g:Lookup
										lookupID="lookUpOwingRailway" fieldNames="or_desc,or_cd"
										columnNames="Owning Railway"
										textFieldNames="placementDtlBean.orDesc,placementDtlBean.or_cd"
										actionName="RakeGenerationAction.action"
										task="lookUpOwingRailway" lookupTitle="Owning Railway"
										height="200" width="350" /></td>
	</tr>
			<!-- D1R1 End -->
			
			
			  <tr>
				<td width="240"><g:Fieldlabel text="Cargo"/></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.cargo" /> 
					<s:textfield name="placementDtlBean.cargo" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="placementDtlBean.cargo_cd"></s:hidden>
					<s:hidden name="placementDtlBean.cargo_type_cd"></s:hidden>
					<s:hidden name="placementDtlBean.cargo_cd_desc"></s:hidden>
					<s:hidden name="placementDtlBean.uom_cd" /> 
					<s:hidden name="placementDtlBean.uom" />
					<g:Lookup 
							lookupID="lookUpCargoCode"
							fieldNames="cargo_cd_desc,cargo_category,cargo_cd,cargo_type_cd"
							columnNames="Cargo,Cargo Category"
							textFieldNames="placementDtlBean.cargo,placementDtlBean.cargo_category,placementDtlBean.cargo_cd,placementDtlBean.cargo_type_cd"
							actionName="PlacementForUnloadingAction.action" 
							task="lookUpCargoCode" 
							lookupTitle="Cargo"
							height="200"
							width="350"
				
						/>
				</td>
				
				<td width="240"><g:Fieldlabel text="Cargo Category"/></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.cargo_category" /> 
					<s:textfield name="placementDtlBean.cargo_category" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			
			</tr>
			<tr>
			  <td width="240"><g:Fieldlabel text="Cargo Quantity (in MT)" /></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.cargo_quantity" /> 
					<s:textfield name="placementDtlBean.cargo_quantity" size="16" cssClass="rightToLeft" />
				</td>
				<td width="240"><g:Fieldlabel text="Remarks" /></td>
			<td width="300">
			<s:fielderror fieldName="placementDtlBean.remarks"/>
			<s:textfield name="placementDtlBean.remarks" size="30"  maxlength="100"/>
			</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Cargo/Container" isRequired="true" /></td>
			     <td>
				<s:fielderror fieldName="placementDtlBean.cargo_cont_flag" /> 
				<s:select name="placementDtlBean.cargo_cont_flag" label="Cargo/Container"
						list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="C" onchange="enableDisable();disensdiv();makeClearContainerDtl();"/>
				</td>
			</tr>
			</table>
			

			<!-- D1R2 Start -->
			 <div id="cargo_container_flag_div"
						style="color: #0000FF; display: none; border-width: 1px; border-style: solid; border-color: #33CCFF; background-color: #F0FFF0;">	
		
		<table>
			<tr>
			   <td width="240"><g:Fieldlabel text="Container Number1" /></td>
			   <td width="300">
			       <s:fielderror fieldName="detailBean.cont_no1" /> 
			       <s:textfield name="placementDtlBean.cont_no1" size="20" maxlength="11"/>
			  </td>
			   <td width="240"><g:Fieldlabel text="Container Number2" /></td>
			<td width="300">
			<s:fielderror fieldName="placementDtlBean.cont_no2" />
			<s:textfield name="placementDtlBean.cont_no2" size="20" maxlength="11"/>
			</td>	
			
			
			</tr>
			<tr>	
			<td width="240"><g:Fieldlabel text="Container Size1" /></td>
			<td width="300">
			<s:fielderror fieldName="placementDtlBean.cont_size1" /> 
				<s:select name="placementDtlBean.cont_size1" label="Container Size1"
				list="contSize1Desc" listKey="key" listValue="value" headerKey="Y"
				/>
			</td>
			<td width="240"><g:Fieldlabel text="Container Size2" /></td>
			<td width="300">
			<s:fielderror fieldName="placementDtlBean.cont_size2" /> 
				<s:select name="placementDtlBean.cont_size2" label="Container Size1"
				list="contSize2Desc" listKey="key" listValue="value" headerKey="Y"
				/>
			</td>
		</tr>
		 <tr>
				<td><g:Fieldlabel text="Container 1 Load/Empty"
						isRequired="false" /></td>
				<td><s:fielderror
						fieldName="placementDtlBean.cont1_load_empty_flag" /> <s:select
						name="placementDtlBean.cont1_load_empty_flag" label="Load/Empty"
						list="cont1loadEmpFlagDesc" listKey="key" listValue="value"
						headerKey="L" /></td>

				<td><g:Fieldlabel text="Container 2 Load/Empty"
						isRequired="false" /></td>
				<td><s:fielderror
						fieldName="placementDtlBean.cont2_load_empty_flag" /> <s:select
						name="placementDtlBean.cont2_load_empty_flag" label="Load/Empty"
						list="cont2loadEmpFlagDesc" listKey="key" listValue="value"
						headerKey="L" /></td>
				</tr>
		</table>
		</div>
			<!-- D1R2 End -->
			
			<table>
			<!-- D1R6 Start -->
			<tr>
				<td width="240"><g:Fieldlabel text="Release" /></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.release_flag" /> 
					<s:select name="placementDtlBean.release_flag" label="Release"
						list="releaseFlagDesc" listKey="key" listValue="value" headerKey="Y" />
				</td>
				
				<td width="240"><g:Fieldlabel text="Manual/Mechanical" /></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.man_mec_flag" /> 
					<s:select name="placementDtlBean.man_mec_flag" label="Manual/Mechanical"
						list="manMecFlagDesc" listKey="key" listValue="value" headerKey="MEC" />
				</td>
			</tr>
			<!-- D1R6 End -->
			
			<!-- D1R7 Start -->
			<tr>
				<td width="240"><g:Fieldlabel text="Placement Date and Time" isRequired="true"/></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.place_date_s" /> 
					<s:textfield name="placementDtlBean.place_date_s" size="19" readonly="true"
						cssClass="readOnlyTextBox" />     			
					<input type=button class=calB onclick="g_Calendar.show(event,'placementDtlBean.place_date_s',true,'dd-mm-yyyy')" >
				</td>
	            <td width="240"><g:Fieldlabel text="Work Commenced Date and Time" isRequired="false"/></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.commence_work_date_s" /> 
					<s:textfield name="placementDtlBean.commence_work_date_s" size="19" readonly="true"
					             cssClass="readOnlyTextBox" />     			
					<input type=button class=calB onclick="g_Calendar.show(event,'placementDtlBean.commence_work_date_s',true,'dd-mm-yyyy')" >
				</td>
							
			</tr>
			<tr>
			<td width="240"><g:Fieldlabel text="Work Completed Date and Time" isRequired="false"/></td>
				<td width="300">
					<s:fielderror fieldName="placementDtlBean.finish_work_date_s" /> 
					<s:textfield name="placementDtlBean.finish_work_date_s" size="19" readonly="true"
					             cssClass="readOnlyTextBox" />     			
					<input type=button class=calB onclick="g_Calendar.show(event,'placementDtlBean.finish_work_date_s',true,'dd-mm-yyyy')" >
				</td>
				<td><g:Fieldlabel text="Release Date and Time" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="placementDtlBean.release_date_s" /> 
					<s:textfield name="placementDtlBean.release_date_s" size="19" readonly="true"
						cssClass="readOnlyTextBox" />     			
					<input type=button class=calB onclick="g_Calendar.show(event,'placementDtlBean.release_date_s',true,'dd-mm-yyyy')" >
				</td>
				
			</tr>
			<!-- D1R7 End -->
			
			<!-- Detail Ends -->
			
			</table>
			</div>
			
			<table width="10%" align="center">
				   <tr>
				      	<td align="right">
								<input type=button class="button_example" value="Copy" onclick="fillupFormWithData(placementDtlBeanDtl);">
						</td>
						<td align="left">
						
						<!-- Access key modified on 13.09.2013,according to the Access allocation (nirmalendu da)-->
						
						<%-- <g:MultiEntryButton task="okClickAddDetail" buttonId="cargoOperation.transaction.igmEgmClosure.tab1.ok" 
							buttonLabel="OK" 
							gridID="UNLOAD_GRID"/> --%>
						
						<g:MultiEntryButton task="okClickAddDetail" buttonId="railwayOperation.transaction.placementForUnloading.tab1.ok" 
							buttonLabel="OK" 
							gridID="UNLOAD_GRID"/>
						
						</td>
					</tr>
			</table>
			
			<g:Grid tableLabel="Placement for Unloading Detail:"
					fieldNames="srl_no,wagon_no,place_date_s,cargo_quantity,cargoContFlagDesc,releaseFlagDesc"
					columnNames="Srl No,Wagon No,Placement date,Cargo Quantity,Cargo/Container,Wagon Release"
					columnLengths="5,15,15,15,15,20"
					hyperLinkdField="wagon_no" 
					primaryKeys="rake_no,wagon_no,side_cd,release_flag"
					actionName="PlacementForUnloadingAction.action" 
					task="onGridClickDetailOnAddPage" 
					tableHeightInPx="270"
					gridID="UNLOAD_GRID"
					
        			deleteLinkAccessID="railwayOperation.transaction.placementForUnloading.tab1.grid.delete"
					deleteLink="PlacementForUnloadingAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			
		</div>
		
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="railwayOperation.transaction.placementForUnloading.add.save" 
									classStyle ="button_example"
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Placement for Unloading Show" 
						     linkAccessId="railwayOperation.transaction.placementForUnloading.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	

</body>
<script>
	magicDiv("placementDtlBean.cargo_cont_flag",false,"C","cargoCont_div");
	
	function cargoContDivControll()
	{
		magicDiv("placementDtlBean.cargo_cont_flag",false,"Z","cargoCont_div");	
	}
	
	/* This function invokes after closing the LOV(s). */
	function afterLookup(lookupID)
	{
		if(lookupID == 'lookUpWagon')
		{
			cargoContDivControll();
		}
	}

	function disensdiv() {
		
		var cargoContainerFlagValue = document.forms[0].elements['placementDtlBean.cargo_cont_flag'].value;

		if (cargoContainerFlagValue == 'T') {
			document.getElementById('cargo_container_flag_div').style.display = 'block';
		} else {
			document.getElementById('cargo_container_flag_div').style.display = 'none';
		}
	}

	function makeClearContainerDtl() {
		document.forms[0].elements['placementDtlBean.cont_no1'].value = "";
		document.forms[0].elements['placementDtlBean.cont_no2'].value = "";
		document.forms[0].elements['placementDtlBean.cont_size1'].value = "";
		document.forms[0].elements['placementDtlBean.cont_size2'].value = "";
		
	}
	
	disensdiv();

//	enableDisable();
	function enableDisable()
	{
		var cargocntFlg = document.forms[0].elements['placementDtlBean.cargo_cont_flag'].value;
		if(cargocntFlg == 'T')
		{
			
				var cargoLOVid=document.getElementById("b_lookUpCargoCode");
				cargoLOVid.style.display="none";
				
			document.forms[0].elements['placementDtlBean.cont_no1'].readOnly='';
			document.forms[0].elements['placementDtlBean.cont_no1'].className ='';
			
			document.forms[0].elements['placementDtlBean.cont_no2'].readOnly='';
			document.forms[0].elements['placementDtlBean.cont_no2'].className ='';
			
			document.forms[0].elements['placementDtlBean.cont_size1'].readOnly='';
			document.forms[0].elements['placementDtlBean.cont_size1'].className ='';
			document.forms[0].elements['placementDtlBean.cont_size1'].disabled=false;
			
			document.forms[0].elements['placementDtlBean.cont_size2'].readOnly='';
			document.forms[0].elements['placementDtlBean.cont_size2'].className ='';
			document.forms[0].elements['placementDtlBean.cont_size2'].disabled=false;
		}
		if(cargocntFlg == 'C')
		{
			document.forms[0].elements['placementDtlBean.cont_no1'].value='';
			document.forms[0].elements['placementDtlBean.cont_no1'].readOnly=true;
			document.forms[0].elements['placementDtlBean.cont_no1'].className ='readOnlyTextBox';
			
			document.forms[0].elements['placementDtlBean.cont_no2'].value='';
			document.forms[0].elements['placementDtlBean.cont_no2'].readOnly=true;
			document.forms[0].elements['placementDtlBean.cont_no2'].className ='readOnlyTextBox';
			
			document.forms[0].elements['placementDtlBean.cont_size1'].value=' ';
			document.forms[0].elements['placementDtlBean.cont_size1'].disabled=true;
					
			document.forms[0].elements['placementDtlBean.cont_size2'].value='';
			document.forms[0].elements['placementDtlBean.cont_size2'].disabled=true;
			
			var cargoLOVid=document.getElementById("b_lookUpCargoCode");
			cargoLOVid.style.display="inline-block";
			
			
		}
	}
	
	
</script>	
</html>