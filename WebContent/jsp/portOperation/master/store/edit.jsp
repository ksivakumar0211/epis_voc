<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="StoreAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
<!-- 		//*** Store Master Header Tab Starts Here***/  -->
		<div class="tabbertab" style="height:400px;overflow:auto">
		<H2>Header</H2>
		<table>
		
		<!-- R1 Starts -->
		<s:hidden name="bean.warehouse_id" />
		
		<tr>
			<td width="150" ><g:Fieldlabel text="Ware House Type" isRequired="true"/></td>
			<td width="350" >
				<s:fielderror fieldName="bean.warehouse_type" /> 
				<%-- <s:textfield name="bean.typeDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> --%>
				<s:textfield name="bean.warehouse_desc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.warehouse_type" /> 
			</td>
			<td width="150" ><g:Fieldlabel text="Number of Bay" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="bean.no_of_bay" />
				<s:textfield name="bean.no_of_bay"  size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td width="150" ><g:Fieldlabel text="Number of Row" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="bean.no_of_row" />
				<s:textfield name="bean.no_of_row"  size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td><g:Fieldlabel text="Uniform Position" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.is_uniform_position" /> 
			    <s:select name="bean.is_uniform_position" label="uniformPosition"
							list="uniformFlagDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"
				/>
				
				<s:hidden name="bean.is_uniform_position" />
			</td>	
		</tr>
		<!-- R2 Ends -->
		<!-- 4 -->
		<tr>
			<td width="150" ><g:Fieldlabel text="Position Length" isRequired="true" /></td>
			<td width="350" >
				<s:fielderror fieldName="bean.position_length" />
				<s:textfield name="bean.position_length" size="16" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150" ><g:Fieldlabel text="Position Width" isRequired="true" /></td>
			<td width="350" >
				<s:fielderror fieldName="bean.position_width" />
				<s:textfield name="bean.position_width" size="16" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<!-- 4 -->
		<!-- R3 Starts -->
		<tr>
			<td width="150" ><g:Fieldlabel text="Total  Area" isRequired="true" /></td>
			<td width="350" >
				<s:fielderror fieldName="bean.total_area" />
				<s:textfield name="bean.total_area"  size="25" maxlength="21" readonly="true" cssClass="readOnlyTextBox" />
			</td>
		
			<td><g:Fieldlabel text="UOM" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.uom" /> 
				<s:textfield name="bean.uomDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.uom"/>
					         
			</td>
		</tr>
		<!-- R3 Ends -->
		
				<!-- R4 Start -->
		<tr>
		<td><g:Fieldlabel text="Ground Category" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.ground_category" /> 
			    <s:textfield name="bean.ground_category" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R4 End -->
		
		</table>	
	</div>
	<div class="tabbertab" style="height:400px;overflow:auto">
		<H2>Store Detail</H2>
		<s:hidden name="storeBean.position_id" />
		<s:hidden name="storeBean.warehouse_id" />
		<table>
		<!-- R1 Starts -->
		<tr>
			<td width="150" ><g:Fieldlabel text="Ware House Type" isRequired="false"/></td>
			<td width="350" >
				<s:fielderror fieldName="storeBean.position_type" /> 
				<s:textfield name="storeBean.position_type_desc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="storeBean.position_type" /> 
			</td>
			
		
			<td width="150" ><g:Fieldlabel text="Number of Bay" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="storeBean.bay_id" />
				<s:textfield name="storeBean.bay_id"  size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<tr>
			<td width="150" ><g:Fieldlabel text="Number of Row" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="storeBean.row_id" />
				<s:textfield name="storeBean.row_id"  size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td width="150" ><g:Fieldlabel text="Warehouse Description" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="storeBean.warehouse_desc" />
				<s:textfield name="storeBean.warehouse_desc"  size="25" maxlength="5"/>
			</td>
		</tr>
		<tr>
			<td width="150" ><g:Fieldlabel text="Position Length" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="storeBean.position_length" />
				<s:textfield name="storeBean.position_length" size="16" maxlength="15" onblur="calculateDetail();"/>
			</td>
			
			<td width="150" ><g:Fieldlabel text="Position Width" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="storeBean.position_width" />
				<s:textfield name="storeBean.position_width" size="16" maxlength="15" onblur="calculateDetail();"/>
			</td>
		</tr>
		<tr>
			<td width="150" ><g:Fieldlabel text="Square  Area" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="storeBean.square_area" />
				<s:textfield name="storeBean.square_area"  size="25" maxlength="21" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		
			
		
			<td width="150" ><g:Fieldlabel text="Bay Description" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="storeBean.bay_desc" />
				<s:textfield name="storeBean.bay_desc"  size="25" maxlength="21"/>
			</td>
		</tr>
		<tr>	
			<td><g:Fieldlabel text="Row Description" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="storeBean.row_desc" /> 
				<s:textfield name="storeBean.row_desc" size="25" /> 				
			</td>
		
			<td><g:Fieldlabel text="Active" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="storeBean.position_defunct_flag" /> 
							<s:select name="storeBean.position_defunct_flag" label="Active" list="positionFlagDesc"
									listKey="key" listValue="value" headerKey="N" />
							</td>
		</tr>
		</table>
		<% 
			if(request.getAttribute("okFlag") != null && request.getAttribute("okFlag").equals("active"))
			{
		%>
		<table width="100%">
						<tr>
							<td align="right"><g:MultiEntryButton
									task="okClickEditStore"
									buttonId="portOperation.master.storeMaster.tab1.ok"
									buttonLabel="OK" gridID="STORE_GRID" />
							</td>
						</tr>
					</table>
					<% }%>
		<g:Grid tableLabel="Store Details:"
						fieldNames="position_id,warehouse_id,position_type_desc,square_area,bay_desc,row_desc,warehouse_desc,positionFlagDesc"
						columnNames="Position ID,Warehouse ID,Position Type,Area,Bay Description,Row Description,Warehouse Description,Active"
						columnLengths="18,14,15,10,10,11,11,11" 
						hyperLinkdField="position_id"
						primaryKeys="position_id"
						actionName="StoreAction.action"
						task="onGridClickStore" tableHeightInPx="270"
						gridID="STORE_GRID"
						conditionalFormatting="positionFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
						
						/>
	</div>
	</div></div>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.master.storeMaster.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Store Master Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
<script type="text/javascript">

function calculateDetail()
{
	 var length = document.getElementsByName('storeBean.position_length')[0].value;
	 var width = document.getElementsByName('storeBean.position_width')[0].value;
	 
	 if(length != '' && width != '')
	 {
	 	var area=parseFloat(length)*parseFloat(width);
	 	document.getElementsByName('storeBean.square_area')[0].value=area;
	 }
	 else
	 {
		 document.getElementsByName('storeBean.square_area')[0].value='';
	 }
	 
}

</script>
</body>
</html>