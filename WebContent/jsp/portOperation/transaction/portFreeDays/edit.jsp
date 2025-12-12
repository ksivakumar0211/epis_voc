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
	<s:form action="PortFreeDaysAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.free_day_id" /> 
		<s:hidden name="bean.zone_id" />
		<s:hidden name="bean.free_day_activity" />
		<s:hidden name="bean.free_day_closure" />		
		
		<table>			
		<!-- R1 Start -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Category" isRequired="true" /></td>
			<td width="350" height="30">
			    <s:select name="bean.free_day_cat" label="Active"
					list="categoryDesc" listKey="key" listValue="value" headerKey="P" />
			</td>
			<td><g:Fieldlabel text="Effective Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.free_frm_dt_s" />
				<s:textfield name="bean.free_frm_dt_s" readonly="true" cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.free_frm_dt_s',false,'dd-mm-yyyy')">
			</td>
		</tr>
		<tr>
			<!--  <td><g:Fieldlabel text="To Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.free_to_dt_s" />
				<s:textfield name="bean.free_to_dt_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.free_to_dt_s',false,'dd-mm-yyyy')">
			</td> -->
			<td width="200"><g:Fieldlabel text="Remarks" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.remarks" />
				<s:textarea name="bean.remarks" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 300);" /> 
			</td>
		</tr>
	</table>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.portFreeDays.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Port Free Days Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>	
<jsp:include page="/jsp/common/footer.jsp"  />		