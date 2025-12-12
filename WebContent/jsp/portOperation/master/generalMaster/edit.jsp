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
<s:form action="GeneralMasterAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
	
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber" >
		
		<!-- *** General Master Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2>
	
		<table>
		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="General Master Type" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.tabtype" />
				<s:textfield name="bean.tabtype" size="20" maxlength="6"  readonly="true" cssClass="readOnlyTextBox" />					 			
			</td>
			<td><g:Fieldlabel text="General Master Name" isRequired="false"/></td>
			<td width="350">
				<s:fielderror fieldName="bean.tab_name" /> 
				<s:textfield name="bean.tab_name" size="20" maxlength="20" readonly="false" />
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Del Flag" isRequired="true" /></td>
				<td>
					<s:select name="bean.del_flag" label="Status" list="delFlagDesc" listKey="key" listValue="value" headerKey="Y"/>
			</td> 			
		</tr>
		<!-- R2 Ends -->
		
		</table>	
	</div>
	<!-- *** General Master Header Tab Ends Here *** -->
	
	<!-- *** General Master Detail Tab Starts Here *** -->
	<div class="tabbertab" style="height:425px;overflow: auto;" >
	<H2>General Master Details</H2>
	<s:hidden name="detailBean.tabtype" />
	<s:hidden name="detailBean.field_code" />
	<table>
		<!-- R1 Start -->
		<tr>
		<td><g:Fieldlabel text="Description" isRequired="false" /></td>	
		<td width="350">
				<s:fielderror fieldName="detailBean.descript" />
				<s:textfield name="detailBean.descript" size="20" maxlength="100" />
		</td>
		<tr>
			<td><g:Fieldlabel text="Short Name" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.short_name" />
				<s:textfield name="detailBean.short_name" size="20" maxlength="10" />
			</td>
			
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		
			<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.remarks" />
				<s:textfield name="detailBean.remarks" readonly="false" />					 
			</td>
			
			<td><g:Fieldlabel text="Active" isRequired="true" /></td>
				<td>
					<s:select name="detailBean.del_flag" label="Status" list="delFlagDesc" listKey="key" listValue="value" headerKey="Y"/>
			</td> 	
		</tr>
		<!-- R2 End -->	
		</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForGeneralMasterDtlOnEditPage" buttonId="portOperation.master.generalMaster.tab.ok" buttonLabel="OK" gridID="generalMasterDtl_grid_id"/>
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="General Master Detail List"
	    fieldNames="descript,short_name,remarks"
		columnNames="Description,Short Name,Remarks"
		columnLengths="20,10,10,10"
		hyperLinkdField="descript" primaryKeys="tabtype,field_code"
		actionName="GeneralMasterAction.action" task="onGridClickForGeneralMasterOnEditPage" 
		gridID="generalMasterDtl_grid_id"
        tableHeightInPx="160"        
        
		deleteLink="GeneralMasterAction.action"
		deleteLinkTask="onGridDeleteClickForGeneralMaster"
		deleteLinkToolTip="Click to Delete this General Master Details"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/>	
	
		</div>
		<!-- *** General Master Detail Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.master.generalMaster.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to General Master Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>