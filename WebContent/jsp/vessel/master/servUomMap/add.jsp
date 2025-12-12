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
	<s:form action="ServiceUomMapAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Service Type" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.service_type_cd" /> 
				<s:textfield name="bean.service_desc"  readonly="true" cssClass="readOnlyTextBox" id="src_cd"/>
				<s:hidden name="bean.service_type_cd" />
				<g:Lookup 
						  lookupID="lookup_service"
				          fieldNames="service_type_desc,service_type_cd"
						  columnNames="Service Type"
					      textFieldNames="bean.service_desc,bean.service_type_cd,bean.uom_desc,bean.uom_cd"
					      actionName="ServiceUomMapAction.action" task="lookupService" 
					      lookupTitle="Service Type"
					      height="300"
					      width="300"					      
					      />
 				</td>
				<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.uom_cd" /> 
				<s:textfield name="bean.uom_desc"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.uom_cd" />
				<g:Lookup 
						  lookupID="lookupUOM"
				          fieldNames="uom_desc,uom_cd"
						  columnNames="UOM"
					      textFieldNames="bean.uom_desc,bean.uom_cd"
					      actionName="ServiceUomMapAction.action" task="lookupUOM" 
					      lookupTitle="UOM"
					      height="300"
					      width="300"
					      
					      paramFieldNames="Service Type"
					      paramLists="bean.service_type_cd"
					      />
 				</td>
 			</tr>
			<!-- R1 End -->
			<tr>
		
				<td><g:Fieldlabel text="Applicable For Service Plan/ Actual" /></td>
				<td>
					<s:select name="bean.serv_plan_actual_flag" label="Plan/ Actual"
						list="actualFlag" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
				
</tr>
			
	<tr></tr>
	<!-- R2 Start -->
		
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.servuommap.add.save" buttonLabel="Save" />
				</td>                                               
			</tr>
	<!-- R2 End -->
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Service UOM Map Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Service UOM Map added by this user after his/her last login"
	    fieldNames="service_desc,uom_desc,delFlagDesc"
		columnNames="Service Type,UOM,Active"
		columnLengths="20,20,10"
		hyperLinkdField="service_desc" primaryKeys="service_uom_map_cd"
		actionName="ServiceUomMapAction.action" task="edit" />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>