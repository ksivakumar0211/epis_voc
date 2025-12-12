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
	<s:form action="CargoAction" enctype="multipart/form-data" method="POST">
	    <s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber">
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
		<table>
		<!-- PK Filed (Hidden) - Start -->
		 <!--    <s:hidden name="bean.cargo_cd" />		 -->
		<!-- PK Filed (Hidden) - End -->
		    <!-- 1 -->
		<tr>
			<td><g:Fieldlabel text="Cargo Code" isRequired="true" /></td>
			<td width="250">
				<s:fielderror fieldName="bean.cargo_cd" /> 
				<s:textfield name="bean.cargo_cd" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Cargo Description" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.cargo_cd_desc" /> 
				<s:textfield name="bean.cargo_cd_desc" size="30" maxlength="50"/> 
			</td>
		</tr>
		<!-- 1 -->
		
		<!-- 2 -->
		<tr>
				<td><g:Fieldlabel text="Group Code" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.man_cargo_cd" /> 
					<s:hidden name="bean.man_cargo_cd" />
					<s:textfield name="bean.group_desc" size="30" maxlength="20" readonly="true"
								 cssClass="readOnlyTextBox"/> 
					<g:Lookup 
							  lookupID="lookUpGroupDesc"
					          fieldNames="descript,short_name"
							  columnNames="Group Description,Group Code"
						      textFieldNames="bean.group_desc,bean.man_cargo_cd"
						      actionName="CargoAction.action" 
						      task="lookUpGroupDesc" 
							  lookupTitle="Group"
						      height="200"
						      width="270"
						/>
				</td>
				
				<td><g:Fieldlabel text="Sub Group Code" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cargo_type_cd" /> 
					<s:hidden name="bean.cargo_type_cd" />
					<s:textfield name="bean.cargo_type_desc" size="30" maxlength="20" readonly="true"
								 cssClass="readOnlyTextBox"/> 
					<g:Lookup 
							  lookupID="lookUpSubGroupDesc"
					          fieldNames="cargo_type_desc,cargo_type_cd"
							  columnNames="Sub Group Description,Sub Group Code"
						      textFieldNames="bean.cargo_type_desc,bean.cargo_type_cd"
						      actionName="CargoAction.action" 
						      task="lookUpSubGroupDesc" 
							  lookupTitle="Sub Group"
						      height="200"
						      width="270"
						/>
				</td>
			</tr>
		
		<!-- 2 -->
		
		<!-- 4 -->
		<tr>
		<td><g:Fieldlabel text="Norms" /></td>
		<td>
			<s:fielderror fieldName="bean.norms" /> 
			<s:textfield name="bean.norms" size="30" maxlength="13" cssClass="rightToLeft"/> 
		</td>
		
		<td><g:Fieldlabel text="Datum" /></td>
		<td>
			<s:fielderror fieldName="bean.datum" /> 
			<s:textfield name="bean.datum" size="30" maxlength="13" cssClass="rightToLeft"/> 
		</td>
		</tr>
		<!-- 4 -->
		
		<!-- 5 -->
		<tr>
			<td><g:Fieldlabel text="Active" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.del_flag" /> 
				<s:select name="bean.del_flag" label="Active"
				list="delFlagDesc" listKey="key" listValue="value" headerKey="N" />
			</td>
		</tr>
		<!-- 5 -->
		</table>
		</div>
		<div class="tabbertab" id="cargoDetTab" style="height:360px;overflow: auto;"  >
			<H2>Cargo Details</H2>
			<table>
					<!-- 3 -->
				<tr>
				<td><g:Fieldlabel text="Cargo UOM" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="cargo.cargo_uom" />
					<s:textfield name="cargo.cargo_uom_name" size="35" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="cargo.cargo_uom" />
								
<!--  					<g:Lookup  
		 			lookupID="lookUpUOMCargo" 
		 			fieldNames="uom_desc,uom_cd" 
					columnNames="Unit of Measurement" 
		 			textFieldNames="cargo.cargo_uom_name,cargo.cargo_uom" 
		 			actionName="CargoAction.action" 
		 			task="lookUpUOMCargo"
		 			lookupTitle="Unit of Measurement" 
					height="200" 
		 			width="350" 
					/> -->
				</td>
				
				
				<td><g:Fieldlabel text="MT Conversion Factor" /></td>
				<td>
					<s:fielderror fieldName="cargo.conv_factor" /> 
					<s:textfield name="cargo.conv_factor" size="30" maxlength="13" cssClass="rightToLeft"/> 
				</td>
				
				</tr>
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickEditCargoDet" 
		 								    buttonId="portOperation.master.cargo.tab1.edit.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Cargo Details:"
					fieldNames="cargo_uom_name,conv_factor"
					columnNames="Cargo UOM,MT Conversion Factor"
					columnLengths="35,35"
					hyperLinkdField="cargo_uom_name" 
					primaryKeys="cargo_cd,cargo_uom"
					actionName="CargoAction.action" 
					task="onGridClickCargoDet" 
					tableHeightInPx="270"
					gridID="DETAIL_GRID"
	
			/>
			</div>
			</div></div>
			
		<table>			
			<tr>
				<td colspan="4" align="right">
				 	<g:SubmitButton buttonId="portOperation.master.cargo.edit.save" buttonLabel="Save"/>
				</td>
			</tr>
		</table>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>