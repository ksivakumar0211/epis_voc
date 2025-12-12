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
<script>
var detailBeanDtl = "<%=request.getAttribute("detailBean")%>";
</script>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="PlacementForLoadingAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="detailBean.srl_no" />
	<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<!--Header starts-->
	<div class="tabbertab" style="height:430px;overflow: auto;">
	<H2>Placement For Loading</H2>
	<table>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Rake Number" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.rake_no" /> 
		<s:textfield name="bean.rake_no" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
		<g:Lookup 
				lookupID="lookUpRakeNumber"
				fieldNames="rake_no,agentNm,agent_cd"
				columnNames="Rake Number,Agent"
				textFieldNames="bean.rake_no,bean.agent,bean.agent_cd"
				actionName="PlacementForLoadingAction.action" 
				task="lookUpRakeNumber" 
				lookupTitle="Rake Number"
				height="300"
				width="450"
			/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Agent"/></td>
	<td width="250">
	<s:fielderror fieldName="bean.agent" /> 
	<s:textfield name="bean.agent" size="40" readonly="true" cssClass="readOnlyTextBox"/> 
	<s:hidden name="bean.agent_cd"/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Side" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.side_desc" /> 
		<s:textfield name="bean.side_desc" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.side_cd"></s:hidden>
		<g:Lookup 
				lookupID="lookUpSide"
				fieldNames="side_desc,side_cd"
				columnNames="Side"
				textFieldNames="bean.side_desc,bean.side_cd"
				actionName="PlacementForLoadingAction.action" 
				task="lookUpSide" 
				lookupTitle="Side"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Line"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.line_desc" /> 
		<s:textfield name="bean.line_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.line_cd"></s:hidden>
		<g:Lookup 
				lookupID="lookUpLine"
				fieldNames="line_desc,line_cd"
				columnNames="Line"
				textFieldNames="bean.line_desc,bean.line_cd"
				actionName="PlacementForLoadingAction.action" 
				task="lookUpLine" 
				lookupTitle="Line"
				height="200"
				width="350"
			/>
	</td>				
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Inside/Outside" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.inside_out_flag" /> 
		<s:select name="bean.inside_out_flag" label="Inside/Outside"
		list="insideOutFlagDesc" listKey="key" listValue="value" headerKey="I"
		/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Remarks" /></td>
	<td width="250">
	<s:textfield name="bean.remark" size="20" maxlength="20"/>
	</td>
	</tr>
	</table>
	<hr>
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
	
	<div class="tabbertab" style="height:430px;overflow: auto;" id="cargoTab" >	
	<H2>Wagon Details</H2>
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
	<table>
	<tr>
	<td width="240"><g:Fieldlabel text="Wagon Number" isRequired="true"/></td>
	<td width="300">
		<s:fielderror fieldName="detailBean.wagon_no" /> 
		<s:textfield name="detailBean.wagon_no" size="15" maxLength="11"/> 
		</td>
	    
	</tr>
	<tr>
	     <td><g:Fieldlabel text="Wagon Type" isRequired="true" /></td>
								<td width="300"><s:fielderror
										fieldName="detailBean.wagon_type_cd" /> <s:textfield
										name="detailBean.wagonTypeDesc" size="25" readonly="true"
										cssClass="readOnlyTextBox" /> <s:hidden
										name="detailBean.wagon_type_cd" /> <g:Lookup
										lookupID="lookUpWagonType"
										fieldNames="wagon_type_desc,wagon_type_cd"
										columnNames="Wagon Type"
										textFieldNames="detailBean.wagonTypeDesc,detailBean.wagon_type_cd"
										actionName="RakeGenerationAction.action"
										task="lookUpWagonType" lookupTitle="Wagon Type" height="200"
										width="350" /></td>
	    <td><g:Fieldlabel text="Owning Railway"  /></td>
								<td width="300"><s:fielderror fieldName="detailBean.or_cd" />
									<s:textfield name="detailBean.orDesc" size="30" value="SOUTHERN RAILWAY" readonly="true"
										cssClass="readOnlyTextBox"
										onMouseover="showTextToolTip(this.value, 100)"
										onMouseout="hideTextToolTip()" /> <s:hidden
										name="detailBean.or_cd" value="SR" /> <g:Lookup
										lookupID="lookUpOwingRailway" fieldNames="or_desc,or_cd"
										columnNames="Owning Railway"
										textFieldNames="detailBean.orDesc,detailBean.or_cd"
										actionName="RakeGenerationAction.action"
										task="lookUpOwingRailway" lookupTitle="Owning Railway"
										height="200" width="350" /></td>
	</tr>
	
	<tr>
				<td width="240"><g:Fieldlabel text="Cargo"/></td>
				<td width="300">
					<s:fielderror fieldName="detailBean.cargo" /> 
					<s:textfield name="detailBean.cargo" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="detailBean.cargo_cd"></s:hidden>
					<s:hidden name="detailBean.cargo_type_cd"></s:hidden>
					<s:hidden name="detailBean.cargo_cd_desc"></s:hidden>
					<g:Lookup 
							lookupID="lookUpCargo"
							fieldNames="cargo_cd_desc,cargo_category,cargo_cd,cargo_type_cd"
							columnNames="Cargo,Cargo Category"
							textFieldNames="detailBean.cargo,detailBean.cargo_category,detailBean.cargo_cd,detailBean.cargo_type_cd"
							actionName="PlacementForLoadingAction.action" 
							task="lookUpCargo" 
							lookupTitle="Cargo"
							height="200"
							width="350"
				
						/>
				</td>
				
				<td width="240"><g:Fieldlabel text="Cargo Category"/></td>
				<td width="300">
					<s:fielderror fieldName="detailBean.cargo_category" /> 
					<s:textfield name="detailBean.cargo_category" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			
			</tr>
			
			<tr>
			
			
			<td width="240"><g:Fieldlabel text="Cargo Quantity(in MT)" /></td>
			<td width="300">
			<s:fielderror fieldName="detailBean.cargo_quantity"/>
			<s:textfield name="detailBean.cargo_quantity" size="16"  cssClass="rightToLeft"/>
			</td>
			
			<td width="240"><g:Fieldlabel text="Remarks" /></td>
			<td width="300">
			<s:fielderror fieldName="detailBean.remarks"/>
			<s:textfield name="detailBean.remarks" size="30"  maxlength="100"/>
			</td>
			
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Cargo/Container" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="detailBean.cargo_cont_flag" /> 
						<s:select name="detailBean.cargo_cont_flag" label="Active"
							list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="Y" onchange="enableDisable();disensdiv();makeClearContainerDtl();"/>
					</td>
			</tr>
			</table>
			
		  <div id="cargo_container_flag_div"
						style="color: #0000FF; display: none; border-width: 1px; border-style: solid; border-color: #33CCFF; background-color: #F0FFF0;">	
			<table>
			<tr>
			<td width="240"><g:Fieldlabel text="Container Number1" /></td>
			<td width="300">
			<s:fielderror fieldName="detailBean.cont_no1" /> 
			<s:textfield name="detailBean.cont_no1" size="20" maxlength="11"/>
			</td>
			<td width="240"><g:Fieldlabel text="Container Number2" /></td>
			<td width="300">
			<s:fielderror fieldName="detailBean.cont_no2" />
			<s:textfield name="detailBean.cont_no2" size="20" maxlength="11"/>
			</td>
			</tr>
			
			<tr>
			<td width="240"><g:Fieldlabel text="Container Size1" /></td>
			<td width="300">
			<s:fielderror fieldName="detailBean.cont_size1" /> 
				<s:select name="detailBean.cont_size1" label="Container Size1"
				list="contSize1Desc" listKey="key" listValue="value" headerKey="T"
				/>
			</td>	
			<td width="240"><g:Fieldlabel text="Container Size2" /></td>
			<td width="300">
				<s:fielderror fieldName="detailBean.cont_size2" /> 
				<s:select name="detailBean.cont_size2" label="Container Size2"
				list="contSize2Desc" listKey="key" listValue="value" headerKey="T"
				/>
			</td>
			</tr>
			   <tr>
				<td><g:Fieldlabel text="Container 1 Load/Empty"
						isRequired="false" /></td>
				<td><s:fielderror
						fieldName="detailBean.cont1_load_empty_flag" /> <s:select
						name="detailBean.cont1_load_empty_flag" label="Load/Empty"
						list="cont1loadEmpFlagDesc" listKey="key" listValue="value"
						headerKey="L" /></td>

				<td><g:Fieldlabel text="Container 2 Load/Empty"
						isRequired="false" /></td>
				<td><s:fielderror
						fieldName="detailBean.cont2_load_empty_flag" /> <s:select
						name="detailBean.cont2_load_empty_flag" label="Load/Empty"
						list="cont2loadEmpFlagDesc" listKey="key" listValue="value"
						headerKey="L" /></td>
				</tr>
			</table>
			</div>
		
			<table>
			<tr>
			<td width="240"><g:Fieldlabel text="Release Flag" /></td>
			<td width="300">
			<s:fielderror fieldName="detailBean.release_flag" /> 
				<s:select name="detailBean.release_flag" label="Release Flag"
				list="releaseFlagDesc" listKey="key" listValue="value" headerKey="Y"
				/>
			</td>
			
			<td width="240"><g:Fieldlabel text="Manual/Mechanical" /></td>
			<td width="300">
			<s:fielderror fieldName="detailBean.man_mec_flag" /> 
				<s:select name="detailBean.man_mec_flag" label="Manual/Mechanical"
				list="manMecFlagDesc" listKey="key" listValue="value" headerKey="MEC"
				/>
			</td>
			</tr>
			<tr>
			<td width="240"><g:Fieldlabel text="Placement Date and Time" isRequired="true"/></td>
			<td width="300">
				<s:fielderror fieldName="detailBean.place_date_s"/>
				<s:textfield name="detailBean.place_date_s" size="19" readonly="true" cssClass="readOnlyTextBox"/>					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'detailBean.place_date_s',true,'dd-mm-yyyy')">
			</td>
			<td width="240"><g:Fieldlabel text="Work Commenced Date and Time"/></td>
					<td width="300">
						<s:fielderror fieldName="detailBean.commence_work_date_s"/>
						<s:textfield name="detailBean.commence_work_date_s" size="19" readonly="true" cssClass="readOnlyTextBox"/>					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'detailBean.commence_work_date_s',true,'dd-mm-yyyy')">
			</td>
			</tr>
			
			<tr>
			<td width="240"><g:Fieldlabel text="Work Completed Date and Time"/></td>
			<td width="300">
				<s:fielderror fieldName="detailBean.finish_work_date_s"/>
				<s:textfield name="detailBean.finish_work_date_s" size="19" readonly="true" cssClass="readOnlyTextBox"/>					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'detailBean.finish_work_date_s',true,'dd-mm-yyyy')">
			</td>
			<td width="240"><g:Fieldlabel text="Release Date and Time" isRequired="false"/></td>
			<td width="300">
				<s:fielderror fieldName="detailBean.release_date_s"/>
				<s:textfield name="detailBean.release_date_s" size="19" readonly="true" cssClass="readOnlyTextBox"/>					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'detailBean.release_date_s',true,'dd-mm-yyyy')">
			</td>
			</tr>
	</table>
	</div>
	<table width="10%" align="center">
	   <tr>
	     <td align="right">
	      			<input type=button class="button_example" value="Copy" onclick="fillupFormWithData(detailBeanDtl);">
		 </td>
	    <td align="left">
		<!-- Access key modified on 13.09.2013,according to the Access allocation (nirmalendu da)-->
		<%-- <g:MultiEntryButton task="okClickAddDetail" buttonId="cargoOperation.transaction.igmEgmClosure.tab1.ok" 
		buttonLabel="OK" 
		gridID="detailGrid"/> --%>
		<g:MultiEntryButton task="okClickAddDetail" buttonId="railwayOperation.master.placementForLoading.wagonDetail.tab1.ok" 
		buttonLabel="OK" 
		gridID="detailGrid"/>
		</td>
	   </tr>
	</table>
	
				
	<g:Grid tableLabel="Placement For Loading detail:"
					detailLinkAccessID="railwayOperation.master.placementForLoading.wagonDetail.Grid"
	        		fieldNames="srl_no,wagon_no,place_date_s,cargo_type,cargo,cargo_quantity"
					columnNames="Srl No,Wagon Number,Placement Date,Cargo Type,Cargo,Cargo Quantity(in Ton)"
					columnLengths="5,20,20,20,20,20"
					hyperLinkdField="wagon_no" 
					primaryKeys="rake_no,wagon_no,side_cd"
					actionName="PlacementForLoadingAction.action" 
					task="onGridClickForDetail" 
					tableHeightInPx="180"
					gridID="detailGrid"
					
					deleteLinkAccessID="railwayOperation.master.placementForLoading.wagonDetail.delete"
					deleteLink="PlacementForLoadingAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?" />
					
	</div>
	
	
	</div></div>
	
	<table width=100% >
		<tr>
			<td align="center">
			<g:SubmitButton buttonId="railwayOperation.master.placementForLoading.add.save" 
							classStyle ="button_example" 
							buttonLabel="Save"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
  
</s:form>
<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink linkAccessId="railwayOperation.master.placementForLoading.show" 
						 text="Back to Placement For Loading Show" 
						 task="show" />
		</td>
	</tr>
</table>
<jsp:include page="/jsp/common/footer.jsp"  />

<script type="text/javascript">
//enableDisable();
disensdiv();
function enableDisable()
{
	var cargocntFlg = document.forms[0].elements['detailBean.cargo_cont_flag'].value;
	
	if(cargocntFlg == 'T')
	{
			var cargoLOVid=document.getElementById("b_lookUpCargo");
			cargoLOVid.style.display="none";
			
		// Priyanka Added::Ends //
		
		document.forms[0].elements['detailBean.cont_no1'].readOnly='';
		document.forms[0].elements['detailBean.cont_no1'].className ='';
		
		document.forms[0].elements['detailBean.cont_no2'].readOnly='';
		document.forms[0].elements['detailBean.cont_no2'].className ='';
		
		document.forms[0].elements['detailBean.cont_size1'].readOnly='';
		document.forms[0].elements['detailBean.cont_size1'].className ='';
		document.forms[0].elements['detailBean.cont_size1'].disabled=false;
		
		document.forms[0].elements['detailBean.cont_size2'].readOnly='';
		document.forms[0].elements['detailBean.cont_size2'].className ='';
		document.forms[0].elements['detailBean.cont_size2'].disabled=false;   
		
		document.forms[0].elements['detailBean.cont1_load_empty_flag'].readOnly='';
		document.forms[0].elements['detailBean.cont1_load_empty_flag'].className ='';
		document.forms[0].elements['detailBean.cont1_load_empty_flag'].disabled=false;
		
		document.forms[0].elements['detailBean.cont2_load_empty_flag'].readOnly='';
		document.forms[0].elements['detailBean.cont2_load_empty_flag'].className ='';
		document.forms[0].elements['detailBean.cont2_load_empty_flag'].disabled=false;
			
	}
	if(cargocntFlg == 'C')
	{
		document.forms[0].elements['detailBean.cont_no1'].value='';
		document.forms[0].elements['detailBean.cont_no1'].readOnly=true;
		document.forms[0].elements['detailBean.cont_no1'].className ='readOnlyTextBox';
		
		document.forms[0].elements['detailBean.cont_no2'].value='';
		document.forms[0].elements['detailBean.cont_no2'].readOnly=true;
		document.forms[0].elements['detailBean.cont_no2'].className ='readOnlyTextBox';
		
		document.forms[0].elements['detailBean.cont_size1'].value='';
		//document.forms[0].elements['detailBean.cont_size1'].readOnly=true;
		document.forms[0].elements['detailBean.cont_size1'].disabled=true;
				
		document.forms[0].elements['detailBean.cont_size2'].value='';
		//document.forms[0].elements['detailBean.cont_size2'].readOnly=true;
		document.forms[0].elements['detailBean.cont_size2'].disabled=true;
		
		document.forms[0].elements['detailBean.cont1_load_empty_flag'].value='';
		//document.forms[0].elements['detailBean.cont_size2'].readOnly=true;
		document.forms[0].elements['detailBean.cont1_load_empty_flag'].disabled=true;
		
		document.forms[0].elements['detailBean.cont2_load_empty_flag'].value='';
		//document.forms[0].elements['detailBean.cont_size2'].readOnly=true;
		document.forms[0].elements['detailBean.cont2_load_empty_flag'].disabled=true;
		
				
		var cargoLOVid=document.getElementById("b_lookUpCargo");
		cargoLOVid.style.display="inline-block";
		
		
	}
}

// Priyanka Added:Starts//

	function makeClear()
	{
		document.forms[0].elements['detailBean.cont_no1'].value = "";
		document.forms[0].elements['detailBean.cont_no2'].value = "";
		document.forms[0].elements['detailBean.cont_size1'].value = "";
		document.forms[0].elements['detailBean.cont_size2'].value = "";
		document.forms[0].elements['detailBean.cont1_load_empty_flag'].value = "";
		document.forms[0].elements['detailBean.cont2_load_empty_flag'].value = "";
		document.forms[0].elements['detailBean.cargo_type'].value = "";
		document.forms[0].elements['detailBean.cargo_cd'].value = "";
	}
	
// Priyanka Added:Ends//

	/* Added By Debjit*/
	
	function makeClearContainerDtl() {
			document.forms[0].elements['detailBean.cont_no1'].value = "";
			document.forms[0].elements['detailBean.cont_no2'].value = "";
			document.forms[0].elements['detailBean.cont_size1'].value = "";
			document.forms[0].elements['detailBean.cont_size2'].value = "";
			document.forms[0].elements['detailBean.cont1_load_empty_flag'].value = "";
			document.forms[0].elements['detailBean.cont2_load_empty_flag'].value = "";
			
		}
	
		function disensdiv() {
			var cargoContainerFlagValue = document.forms[0].elements['detailBean.cargo_cont_flag'].value;

			if (cargoContainerFlagValue == 'T') {
				document.getElementById('cargo_container_flag_div').style.display = 'block';
			} else {
				document.getElementById('cargo_container_flag_div').style.display = 'none';
			}
		}
		



		function fillOut()
		{
			  alert(1);
			}
		/* Debjit Ends */
</script>	
</body>
</html>