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
<s:form action="CancellationOfRotationNoAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="bean.chsae04_document_number" />
	<s:hidden name="bean.chsae04_amendment_number" />
	
	<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<!-- *** Cancellation Of Rotation No Tab Starts Here***  -->
	
		<table>
		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="Site Id" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.site_id" /> 
				<s:textfield name="bean.site_id" size="10" maxlength="6"/> 
			</td>
			<td><g:Fieldlabel text="Rotation No" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.rotation_no" />
				<s:textfield name="bean.rotation_no"  size = "10" maxlength="7" cssClass="rightToLeft"/> 
				
			</td>				
			
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Rotation Date" isRequired="true" /></td>
			<td>
			    <s:fielderror fieldName="bean.rotation_dt_s" />
				<s:textfield name="bean.rotation_dt_s" readonly="true"
					         cssClass="readOnlyTextBox" maxlength="10" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.rotation_dt_s',false,'dd-mm-yyyy')">
				
			</td>
			
			<td><g:Fieldlabel text="Cancellation Status" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.cancel_status" />
				<s:textfield name="bean.cancel_status" size="10" maxlength="1" /> 
			</td>
			
		</tr>
		<!-- R2 Ends -->
		
		<!-- R3 Starts -->
		<tr>
			<td><g:Fieldlabel text="Cancellation Status Date" isRequired="true" /></td>
			<td>
			    <s:fielderror fieldName="bean.cancel_status_date_s" />
				<s:textfield name="bean.cancel_status_date_s" readonly="true"
					         cssClass="readOnlyTextBox" maxlength="10" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.cancel_status_date_s',false,'dd-mm-yyyy')">
				
			</td>
			<td><g:Fieldlabel text="Status" isRequired="false" /></td>
			<td>
			    <s:select name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
			
		</tr>
		<!-- R3 Ends -->
		</table>	
					
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:SubmitButton buttonId="portOperation.application.cancellationOfRotationNo.edit.save" buttonLabel="Save"/>
			</td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Cancellation Of Rotation No Show" task="show" />	          
			</td>
		</tr>
		</table>
		
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>