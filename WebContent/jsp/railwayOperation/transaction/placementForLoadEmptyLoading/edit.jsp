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
	<s:form action="PlacementForLoadEmptyLoadingAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber"">
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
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
						      actionName="PlacementForLoadEmptyLoadingAction.action" 
						      task="lookUpRakeNo" 
							  lookupTitle="Rake Number"
						      height="200"
						      width="350" />
					</td>
					<td><g:Fieldlabel text="Side" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.side_cd" /> 
						<s:textfield name="bean.sideDesc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
						<s:hidden name="bean.side_cd" /> 
						<g:Lookup 
							  lookupID="lookUpSideCode"
					          fieldNames="side_desc,side_cd"
							  columnNames="Agent"
						      textFieldNames="bean.sideDesc,bean.side_cd"
						      actionName="PlacementForLoadEmptyLoadingAction.action" 
						      task="lookUpSideCode" 
							  lookupTitle="Side"
						      height="200"
						      width="350" />
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.agentNm" /> 
						<s:textfield name="bean.agentNm" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.agent_cd"/>
					</td>
					<td><g:Fieldlabel text="Line" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.line_cd" /> 
						<s:textfield name="bean.lineDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.line_cd" /> 
						<g:Lookup 
							  lookupID="lookUpLineCode"
					          fieldNames="line_desc,line_cd"
							  columnNames="Line"
						      textFieldNames="bean.lineDesc,bean.line_cd"
						      actionName="PlacementForLoadEmptyLoadingAction.action" 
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
				<!-- 4 -->
				<!-- Priyanka commented Starts-->
					<!--tr>
				<td><g:Fieldlabel text="Total Cargo Quantity" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.total_cargo_qty" /> 
						<s:textfield name="bean.total_cargo_qty" size="16" maxlength="50" />
					</td>	
					<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.uom_cd" /> 
						<s:textfield name="bean.uom_cd" size="16" maxlength="50" />
					</td>	
					</tr-->	
					<!-- Priyanka commented Ends-->
					<!-- 4 -->
				<!-- Header Ends -->
			</table>
		</div>
		<div class="tabbertab" id="wagonTab" style="height:360px;overflow: auto;"  >
			<H2>Detail</H2>
			<table>
			<!-- PK -->
				<s:hidden name="loadPlacementDtlBean.rake_no" />
			<!-- PK -->
			<!-- Detail Starts -->
			<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Wagon No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.wagon_no" /> 
						<s:textfield name="loadPlacementDtlBean.wagon_no" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<g:Lookup 
							  lookupID="lookUpWagon"
					          fieldNames="wagon_no"
							  columnNames="Wagon No"
						      textFieldNames="loadPlacementDtlBean.wagon_no"
						      actionName="PlacementForUnloadingAction.action" 
						      task="lookUpWagon" 
							  lookupTitle="Wagon No"
							   paramFieldNames="Rake Number"
						      paramLists="bean.rake_no"
						      height="200"
						      width="350"
						/>
					</td>
	<td width="150"><g:Fieldlabel text="Placement Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="loadPlacementDtlBean.place_date_s" /> 
		<s:textfield name="loadPlacementDtlBean.place_date_s" size="17" readonly="true"
		             cssClass="readOnlyTextBox" />     			
		<input type=button class=calB onclick="g_Calendar.show(event,'loadPlacementDtlBean.place_date_s',true,'dd-mm-yyyy')" >
	</td>
	</tr>
	<!-- 1 -->
	<!-- Priyanka Starts:Comment -->
	<!-- 2 -->
	<!--<tr>
			<td><g:Fieldlabel text="Cargo Code" isRequired="false" /></td>
							<td width="300">
								<s:fielderror fieldName="loadPlacementDtlBean.cargo_cd" /> 
								<s:textfield name="loadPlacementDtlBean.cargoDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
								<s:hidden name="loadPlacementDtlBean.cargo_cd" /> 
								<g:Lookup 
									  lookupID="lookUpCargoCode"
							          fieldNames="cargo_cd_desc,cargo_cd"
									  columnNames="Cargo Code"
								      textFieldNames="loadPlacementDtlBean.cargoDesc,loadPlacementDtlBean.cargo_cd"
								      actionName="PlacementForLoadEmptyLoadingAction.action" 
								      task="lookUpCargoCode" 
									  lookupTitle="Cargo Code"
								      height="200"
								      width="350"
				/>
			</td>
					
			<td><g:Fieldlabel text="Cargo Type" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="loadPlacementDtlBean.cargo_type_cd" /> 
				<s:textfield name="loadPlacementDtlBean.cargoTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="loadPlacementDtlBean.cargo_type_cd" /> 
				<g:Lookup 
					  lookupID="lookUpCargoType"
			          fieldNames="cargo_type_desc,cargo_type_cd"
					  columnNames="Cargo Type"
				      textFieldNames="loadPlacementDtlBean.cargoTypeDesc,loadPlacementDtlBean.cargo_type_cd"
				      actionName="PlacementForLoadEmptyLoadingAction.action" 
				      task="lookUpCargoType" 
					  lookupTitle="Cargo Type"
				      height="200"
				      width="350"
				/>
			</td>
			</tr>
	<!-- 2 -->
	<!-- Priyanka Ends:Modifications -->
	<!-- 3 -->
	<tr>
	<td width="150"><g:Fieldlabel text="Release Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="loadPlacementDtlBean.release_date_s" /> 
		<s:textfield name="loadPlacementDtlBean.release_date_s" size="17" readonly="true"
		             cssClass="readOnlyTextBox" />     			
		<input type=button class=calB onclick="g_Calendar.show(event,'loadPlacementDtlBean.release_date_s',false,'dd-mm-yyyy')" >
	</td>
	<td><g:Fieldlabel text="Cargo Quantity" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.cargo_quantity" /> 
						<s:textfield name="loadPlacementDtlBean.cargo_quantity" size="16" maxlength="50" />
					</td>
	</tr>
	<!-- 3 -->
	<!-- 4 -->
	<tr>
	<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="loadPlacementDtlBean.uom_cd" /> 
				<s:textfield name="loadPlacementDtlBean.uom" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="loadPlacementDtlBean.uom_cd" /> 
				<g:Lookup 
					  lookupID="lookUpUOM"
			          fieldNames="uom_desc,uom_class_cd"
					  columnNames="UOM"
				      textFieldNames="loadPlacementDtlBean.uom,loadPlacementDtlBean.uom_cd"
				      actionName="PlacementForLoadEmptyLoadingAction.action" 
				      task="lookUpUOM" 
					  lookupTitle="UOM"
				      height="200"
				      width="350"
				/>
			</td>
	<!-- Priyanka commented -->
	<!--td><g:Fieldlabel text="Cargo/Container" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.cargo_cont_flag" /> 
						<s:select name="loadPlacementDtlBean.cargo_cont_flag" label="Active"
							list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="Y" onchange="enableDisable()"/>
					</td-->
				<!-- Priyanka Added -->	
					<td><g:Fieldlabel text="Cargo/Container" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.cargo_cont_flag" /> 
						<s:select name="loadPlacementDtlBean.cargo_cont_flag" label="Cargo/Container"
							list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="C" onchange="enableDisable();makeClear()"/>
					</td>
	</tr>
	<!-- 4 -->
	<!-- Priyanka Starts:Modifications -->
	<!-- 2 -->
	<tr>
	
		<td><g:Fieldlabel text="Cargo Type" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="loadPlacementDtlBean.cargo_type_cd" /> 
					<s:textfield name="loadPlacementDtlBean.cargoTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="loadPlacementDtlBean.cargo_type_cd" /> 
					<g:Lookup 
						  lookupID="lookUpCargoType"
				          fieldNames="cargo_type_desc,cargo_type_cd"
						  columnNames="Cargo Type"
					      textFieldNames="loadPlacementDtlBean.cargoTypeDesc,loadPlacementDtlBean.cargo_type_cd"
					      actionName="PlacementForLoadEmptyLoadingAction.action" 
					      task="lookUpCargoType" 
						  lookupTitle="Cargo Type"
					      height="200"
					      width="350"
					/>
				</td>
				
			<td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
							<td width="300">
								<s:fielderror fieldName="loadPlacementDtlBean.cargo_cd" /> 
								<s:textfield name="loadPlacementDtlBean.cargoDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
								<s:hidden name="loadPlacementDtlBean.cargo_cd" /> 
								<g:Lookup 
									  lookupID="lookUpCargoCode"
							          fieldNames="cargo_cd_desc,cargo_cd"
									  columnNames="Cargo"
								      textFieldNames="loadPlacementDtlBean.cargoDesc,loadPlacementDtlBean.cargo_cd"
								      actionName="PlacementForLoadEmptyLoadingAction.action" 
								      task="lookUpCargoCode" 
									  lookupTitle="Cargo"
								      height="200"
								      width="350"
								      
								      paramFieldNames="Cargo Type"
						      		  paramLists="loadPlacementDtlBean.cargo_type_cd"
				/>
			</td>
			</tr>
	<!-- 2 -->
	<!-- Priyanka Ends:Modifications -->
	<!-- 5 -->
	<tr>
	<td><g:Fieldlabel text="Container No 1" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.cont_no1" /> 
						<s:textfield name="loadPlacementDtlBean.cont_no1" size="16" maxlength="50" />
					</td>
	
	<td><g:Fieldlabel text="Container  No2" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.cont_no2" /> 
						<s:textfield name="loadPlacementDtlBean.cont_no2" size="16" maxlength="50" />
					</td>
	</tr>
	<!-- 5 -->
	<!-- 6 -->
	<tr>
	<td><g:Fieldlabel text="Container size1" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.cont_size1" /> 
						<s:select name="loadPlacementDtlBean.cont_size1" label="Container size1"
							list="contSize1Desc" listKey="key" listValue="value" headerKey="Y" />
					</td>
	
	<td><g:Fieldlabel text="Container size2" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.cont_size2" /> 
						<s:select name="loadPlacementDtlBean.cont_size2" label="Container size2"
							list="contSize2Desc" listKey="key" listValue="value" headerKey="Y" />
					</td>
	</tr>
	<!-- 6 -->
	<!-- 7 -->
	<tr>
	<td><g:Fieldlabel text="Release" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.release_flag" /> 
						<s:select name="loadPlacementDtlBean.release_flag" label="Release"
							list="releaseFlagDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
	
	<td><g:Fieldlabel text="Manual/Mechanical" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="loadPlacementDtlBean.man_mec_flag" /> 
						<s:select name="loadPlacementDtlBean.man_mec_flag" label="Manual/Mechanical"
							list="manMecFlagDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
	</tr>
	<!-- 7 -->
	<!-- 8 -->
	<tr>
	<td width="150"><g:Fieldlabel text="Commence Work  Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="loadPlacementDtlBean.commence_work_date_s" /> 
		<s:textfield name="loadPlacementDtlBean.commence_work_date_s" size="17" readonly="true"
		             cssClass="readOnlyTextBox" />     			
		<input type=button class=calB onclick="g_Calendar.show(event,'loadPlacementDtlBean.commence_work_date_s',true,'dd-mm-yyyy')" >
	</td>
	<td width="150"><g:Fieldlabel text="Finish work Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="loadPlacementDtlBean.finish_work_date_s" /> 
		<s:textfield name="loadPlacementDtlBean.finish_work_date_s" size="17" readonly="true"
		             cssClass="readOnlyTextBox" />     			
		<input type=button class=calB onclick="g_Calendar.show(event,'loadPlacementDtlBean.finish_work_date_s',true,'dd-mm-yyyy')" >
	</td>
	</tr>
	<!-- 8 -->
	<!-- Detail Ends -->
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="okClickEditDetail" 
		 								    buttonId="railwayOperation.transaction.placementForLoadEmptyLoading.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="LOAD_EMPTY_LOAD_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Wagon:"
					fieldNames="wagon_no,place_date_s,cargo_quantity,cargoContFlagDesc"
					columnNames="Wagon No,Placement date,Cargo Quantity,Cargo/Container"
					columnLengths="10,10,10,10"
					hyperLinkdField="wagon_no" 
					primaryKeys="rake_no,wagon_no"
					actionName="PlacementForLoadEmptyLoadingAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="270"
					gridID="LOAD_EMPTY_LOAD_GRID"
					
        			deleteLinkAccessID="railwayOperation.transaction.placementForLoadEmptyLoading.delete"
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
			<td align="right">
					<g:SubmitButton buttonId="railwayOperation.transaction.placementForLoadEmptyLoading.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Placement for Load-Empty-Load and Release Show" 
						     linkAccessId="railwayOperation.transaction.placementForLoadEmptyLoading.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	<script type="text/javascript">
	enableDisable();
	function enableDisable()
	{
		// Priyanka Commented:Starts //
		//var cargocntFlg = document.forms[0].elements['loadPlacementDtlBean.cargo_cont_flag'].value;
		//if(cargocntFlg == 'T')
		//{
			
			
			//document.forms[0].elements['loadPlacementDtlBean.cargo_cd'].value='';
			//document.forms[0].elements['loadPlacementDtlBean.cargo_cd'].readOnly=true;
			
			//document.forms[0].elements['loadPlacementDtlBean.cargo_type_cd'].value='';
			//document.forms[0].elements['loadPlacementDtlBean.cargo_type_cd'].readOnly=true;
			//document.forms[0].elements['loadPlacementDtlBean.cargo_type_cd'].className ='readOnlyTextBox';
			
			//document.forms[0].elements['loadPlacementDtlBean.cont_no1'].readOnly='';
			//document.forms[0].elements['loadPlacementDtlBean.cont_no1'].className ='';
			
			//document.forms[0].elements['loadPlacementDtlBean.cont_no2'].readOnly='';
			//document.forms[0].elements['loadPlacementDtlBean.cont_no2'].className ='';
			
			//document.forms[0].elements['loadPlacementDtlBean.cont_size1'].readOnly='';
			//document.forms[0].elements['loadPlacementDtlBean.cont_size1'].className ='';
			//document.forms[0].elements['loadPlacementDtlBean.cont_size1'].disabled=false;
			
			//document.forms[0].elements['loadPlacementDtlBean.cont_size2'].readOnly='';
			//document.forms[0].elements['loadPlacementDtlBean.cont_size2'].className ='';
			//document.forms[0].elements['loadPlacementDtlBean.cont_size2'].disabled=false;
		//}
		//if(cargocntFlg == 'C')
		//{
			//document.forms[0].elements['loadPlacementDtlBean.cont_no1'].value='';
			//document.forms[0].elements['loadPlacementDtlBean.cont_no1'].readOnly=true;
			//document.forms[0].elements['loadPlacementDtlBean.cont_no1'].className ='readOnlyTextBox';
			
			//document.forms[0].elements['loadPlacementDtlBean.cont_no2'].value='';
			//document.forms[0].elements['loadPlacementDtlBean.cont_no2'].readOnly=true;
			//document.forms[0].elements['loadPlacementDtlBean.cont_no2'].className ='readOnlyTextBox';
			
			//document.forms[0].elements['loadPlacementDtlBean.cont_size1'].value=' ';
			//document.forms[0].elements['placementDtlBean.cont_size1'].readOnly=true;
			//document.forms[0].elements['loadPlacementDtlBean.cont_size1'].disabled=true;
					
			//document.forms[0].elements['loadPlacementDtlBean.cont_size2'].value='';
			//document.forms[0].elements['placementDtlBean.cont_size2'].readOnly=true;
			//document.forms[0].elements['loadPlacementDtlBean.cont_size2'].disabled=true;
			
			// Priyanka Commented:Starts //
			
			//document.forms[0].elements['loadPlacementDtlBean.cargo_cd'].readOnly='';
			//document.forms[0].elements['loadPlacementDtlBean.cargo_cd'].className ='';
			
			//document.forms[0].elements['loadPlacementDtlBean.cargo_type_cd'].readOnly='';
			//document.forms[0].elements['loadPlacementDtlBean.cargo_type_cd'].className ='';
			
			// Priyanka Commented:Ends //
			
		// Priyanka Added:Starts //
		{
		var flg = document.forms[0].elements['loadPlacementDtlBean.cargo_cont_flag'].value;
		
		if(flg=='C')
			{
				document.forms[0].elements['loadPlacementDtlBean.cont_no1'].readOnly=true;
				document.forms[0].elements['loadPlacementDtlBean.cont_no1'].className='readOnlyTextBox';
				
				document.forms[0].elements['loadPlacementDtlBean.cont_no2'].readOnly=true;
				document.forms[0].elements['loadPlacementDtlBean.cont_no2'].className='readOnlyTextBox';
				
				document.forms[0].elements['loadPlacementDtlBean.cont_size1'].disabled=true;
				document.forms[0].elements['loadPlacementDtlBean.cont_size1'].className='readOnlyTextBox';
				
				document.forms[0].elements['loadPlacementDtlBean.cont_size2'].disabled=true;
				document.forms[0].elements['loadPlacementDtlBean.cont_size2'].className='readOnlyTextBox';
				
				var cargoTypeLOVid=document.getElementById("b_lookUpCargoType");
				cargoTypeLOVid.style.display="inline-block";
				
				var cargoLOVid=document.getElementById("b_lookUpCargoCode");
				cargoLOVid.style.display="inline-block";
				
		
			}
		else{
				document.forms[0].elements['loadPlacementDtlBean.cont_no1'].readOnly=false;
				document.forms[0].elements['loadPlacementDtlBean.cont_no1'].className='none';
				
				document.forms[0].elements['loadPlacementDtlBean.cont_no2'].readOnly=false;
				document.forms[0].elements['loadPlacementDtlBean.cont_no2'].className='none';
				
				document.forms[0].elements['loadPlacementDtlBean.cont_size1'].disabled=false;
				document.forms[0].elements['loadPlacementDtlBean.cont_size1'].className='none';
				
				document.forms[0].elements['loadPlacementDtlBean.cont_size2'].disabled=false;
				document.forms[0].elements['loadPlacementDtlBean.cont_size2'].className='none';
			
				var cargoTypeLOVid=document.getElementById("b_lookUpCargoType");
				cargoTypeLOVid.style.display="none";
				
				var cargoLOVid=document.getElementById("b_lookUpCargoCode");
				cargoLOVid.style.display="none";
			}
	}
		
		
		// Priyanka Added::Ends //
	}
	
	// Priyanka Added:Starts//

	function makeClear()
	{
		document.forms[0].elements['loadPlacementDtlBean.cont_no1'].value = "";
		document.forms[0].elements['loadPlacementDtlBean.cont_no2'].value = "";
		document.forms[0].elements['loadPlacementDtlBean.cont_size1'].value = "";
		document.forms[0].elements['loadPlacementDtlBean.cont_size2'].value = "";
		document.forms[0].elements['loadPlacementDtlBean.cargo_type_cd'].value = "";
		document.forms[0].elements['loadPlacementDtlBean.cargo_cd'].value = "";
		document.forms[0].elements['loadPlacementDtlBean.cargoTypeDesc'].value = "";
		document.forms[0].elements['loadPlacementDtlBean.cargoDesc'].value = "";
	}
	
// Priyanka Added:Ends//
	
</script>
</body>

</html>