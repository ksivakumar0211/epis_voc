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
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		
	
		   
		   <table>	
		    <s:hidden name="bean.service_uom_map_cd" />				
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Service Type" isRequired="false" /></td>
				<td>
					
					<s:textfield name="bean.service_desc" size="22" readonly="true" cssClass="readOnlyTextBox" maxlength="22"/> 
					<s:hidden name="bean.service_type_cd" />
				</td>
 				
 				
 				<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
				<td>
					
					<s:textfield name="bean.uom_desc" size="22" readonly="true" cssClass="readOnlyTextBox" maxlength="22"/> 
					<s:hidden name="bean.uom_cd" />
				</td>			</tr>
			<!-- R1 End -->

<tr>
		
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
				<td><g:Fieldlabel text="Applicable For Service Plan/ Actual" /></td>
				<td>
					<s:select name="bean.serv_plan_actual_flag" label="Active"
						list="actualFlag" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
				
</tr>
			<!-- R2 End -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.servuommap.edit.save" buttonLabel="Save" />
				</td>
			</tr>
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
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>