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
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
	<div align="center" >
 	  <div align="left" style="width:99%" id="tabberidx" class="tabber"> 
		
<!-- 		//*** Store Master Header Tab Starts Here***/  -->
 		<div class="tabbertab" style="height:400px;overflow:auto"> 
		<H2>Header</H2>
		<table>
		<!-- R1 Starts -->
		<tr>
			<td width="150"><g:Fieldlabel text="Ware House Type" isRequired="true"/></td>
			<td width="350">
				<s:fielderror fieldName="bean.warehouse_type" /> 
				<%-- <s:textfield name="bean.typeDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> --%>
				<s:textfield name="bean.warehouse_desc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.warehouse_type"/>
					         
				<%-- <g:Lookup 
						  lookupID="lookup_TYPE"
				          fieldNames="field_code,descript"
						  columnNames="Type Code, Description"
					      textFieldNames="bean.warehouse_type,bean.typeDesc"
					      actionName="StoreAction.action" task="lookupType" 
						  lookupTitle="Type"
					      height="230"
					      width="330"
				/> --%>
				
				<g:Lookup 
						  lookupID="lookup_TYPE"
				          fieldNames="field_code,descript"
						  columnNames="Type Code, Description"
					      textFieldNames="bean.warehouse_type,bean.warehouse_desc"
					      actionName="StoreAction.action" task="lookupType" 
						  lookupTitle="Type"
					      height="230"
					      width="330"
				/>
			</td>
			<td width="150"><g:Fieldlabel text="Number of Bay" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.no_of_bay" />
				<s:textfield name="bean.no_of_bay"  size="5" maxlength="5"/>
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td width="150" ><g:Fieldlabel text="Number of Row" isRequired="false" /></td>
			<td width="350" >
				<s:fielderror fieldName="bean.no_of_row" />
				<s:textfield name="bean.no_of_row"  size="5" maxlength="5"/>
			</td>
			
			<td><g:Fieldlabel text="Uniform Position" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.is_uniform_position" /> 
			    <s:select name="bean.is_uniform_position" label="uniformPosition"
							list="uniformFlagDesc" listKey="key" listValue="value" headerKey="Y"
				/>
			</td>	
		</tr>
		<!-- R2 Ends -->
		<!-- 4 -->
		<tr>
			<td width="150" ><g:Fieldlabel text="Position Length" isRequired="true" /></td>
			<td width="350" >
				<s:fielderror fieldName="bean.position_length" />
				<s:textfield name="bean.position_length" size="16" maxlength="15" onblur="calculate();"/>
			</td>
			
			<td width="150" ><g:Fieldlabel text="Position Width" isRequired="true" /></td>
			<td width="350" >
				<s:fielderror fieldName="bean.position_width" />
				<s:textfield name="bean.position_width" size="16" maxlength="15" onblur="calculate();"/>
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
					         
				<g:Lookup 
						  lookupID="lookup_UOM"
				          fieldNames="uom_cd,uom_desc"
						  columnNames="UOM Code,UOM Description"
					      textFieldNames="bean.uom,bean.uomDesc"
					      actionName="StoreAction.action" task="lookupUOM" 
						  lookupTitle="UOM"
					      height="230"
					      width="330"
				/>
			</td>
		</tr>
		<!-- R3 Ends -->
		
		<!-- R4 Start -->
		<tr>
		<td><g:Fieldlabel text="Ground Category" isRequired="true" /></td>
			<td>
			    <s:fielderror fieldName="bean.ground_category" /> 
			    <s:select name="bean.ground_category" label="ground_category"
							list="groundCategoryDesc" listKey="key" listValue="value" headerKey="WAREHOUSE"
				/>
			</td>
		</tr>
		<!-- R4 End -->
		
		</table>	
	</div>
	</div></div>
	<!-- *** Store Master Header Tab Ends Here *** -->
		
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.master.storeMaster.add.save" buttonLabel="Save"/></td>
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
</body>

<script type="text/javascript">

function calculate()
{
	 var length = document.getElementsByName('bean.position_length')[0].value;
	 var width = document.getElementsByName('bean.position_width')[0].value;
	 
	 if(length != '' && width != '')
	 {
	 	var area=parseFloat(length)*parseFloat(width);
	 	document.getElementsByName('bean.total_area')[0].value=area;
	 }
	 else
	 {
		 document.getElementsByName('bean.total_area')[0].value='';
	 }
	 
}

</script>

</html>

