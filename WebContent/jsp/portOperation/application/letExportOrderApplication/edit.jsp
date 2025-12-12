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
<s:form action="LetExportOrderApplicationAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="bean.chpoe07_document_number" />
	<s:hidden name="bean.chpoe07_amendment_number" />
	<s:hidden name="bean.zone_id" />
	<s:hidden name="bean.leo_closure" />
	<s:hidden name="bean.leo_activity" />
	
	<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
	
	<!-- *** Let Export Order Application Tab Starts Here***  -->
		
		<table>
		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="Site Id" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.site_id" /> 
				<s:textfield name="bean.site_id" size="10" maxlength="6"/> 
			</td>
			<td><g:Fieldlabel text="SB No" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.sb_no" />
				<s:textfield name="bean.sb_no" maxlength="7" /> 
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="SB Date" isRequired="true" /></td>
			<td>
			    <s:fielderror fieldName="bean.sb_date_s" />
				<s:textfield name="bean.sb_date_s" readonly="true"
					         cssClass="readOnlyTextBox" maxlength="10" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.sb_date_s',false,'dd-mm-yyyy')">
				
			</td>
			<td><g:Fieldlabel text="Rotation&nbsp;No" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.rotation_no" />
				<s:textfield name="bean.rotation_no"  maxlength="7"/> 
				
			</td>	
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			<td><g:Fieldlabel text="Roation&nbsp;Date" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.rotation_dt_s" />
				<s:textfield name="bean.rotation_dt_s" readonly="true"
					         cssClass="readOnlyTextBox" maxlength="10" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.rotation_dt_s',false,'dd-mm-yyyy')">
				
			</td>
			<td><g:Fieldlabel text="LEO Date" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.leo_dt_s" />
				<s:textfield name="bean.leo_dt_s" readonly="false"
					         cssClass="readOnlyTextBox" readonly="true" maxlength="10" />
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.leo_dt_s',false,'dd-mm-yyyy')">	         					 
			</td>
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<tr>
			<td><g:Fieldlabel text="Nature&nbsp;Of&nbsp;Cargo" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.nature_of_cargo" />
				<s:textfield name="bean.nature_of_cargo" 
					         cssClass="" size="5" maxlength="2" />					 			
			</td>
			  <td><g:Fieldlabel text="Verified" isRequired="false" /></td>
			<td>
			    <s:select name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" 
				/>
			</td>
		</tr>
		<!-- R4 Ends -->
		
		<!-- below fields have been added on 10.12.2013 -->
		<!-- R5 Starts -->
		<tr>	
			<td><g:Fieldlabel text="Quantity (Packages&nbsp;&&nbsp;MT)" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.quantity" />
				<s:textfield name="bean.quantity"  cssClass="rightToLeft"
					         size="18" maxlength="16" />					 			
			</td>
			
			<td><g:Fieldlabel text="FOB&nbsp;Value" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.fob" />
				<s:textfield name="bean.fob" size="15" maxlength="15" />					 			
			</td>
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<tr>	
			<td><g:Fieldlabel text="Vessel&nbsp;Name" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.vessel_name" />
				<s:textfield name="bean.vessel_name" size="25" maxlength="50" />					 			
			</td>
		</tr>
		<!-- R6 Ends -->
		</table>	
					
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:SubmitButton buttonId="portOperation.application.letExportOrderApplication.add.save" buttonLabel="Save"/>
			</td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Let Export Order Application Show" task="show" />	          
			</td>
		</tr>
		</table>
				
		<!-- g:Grid tableLabel="Let Export Order Application"
	    fieldNames="site_id,sb_no,sb_date,rotation_no,rotation_dt,leo_dt,nature_of_cargo"
		columnNames="Site Id,Sb No,Sb Date,Rotation No,Rotation Date,Leo Date,Nature Of Cargo"
		columnLengths="10,10,10,10,20,20,30"
		hyperLinkdField="Document Number" primaryKeys="chpoe07_document_number,chpoe07_amendment_number"
		actionName="LetExportOrderApplicationAction.action" task="onGridClickForLetExportOrderApplicationOnAddPage" 
		gridID="letExportOrderApplicaton_grid_id"
        tableHeightInPx="160"        
        
		deleteLink="LetExportOrderApplicationAction.action"
		deleteLinkTask="onGridDeleteClickForAgentDeliveryOrder"
		deleteLinkToolTip="Click to Delete this Let Export Order Application"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/-->	
				
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>