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
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="ImportExportApplicationAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="portOperation.application.importExportApplication.add" 
			    			  	text="Click here to add new Import/Export Application" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Import/Export Application:"
					detailLinkAccessID="portOperation.application.importExportApplication.show.grid.hyperlink"

			        fieldNames="ia_ea_no,vcn,vessel_no,manifest_cargo_type_desc,application_date_s,party_name,edi_enabled,status_flag_desc"
					columnNames="IA/EA No,VCN,Vessel No,Cargo Type,Application Date,Party,EDI Enabled,Status"
					columnLengths="10,8,8,10,10,15,5,10,5"

			        fieldNames="ia_ea_no,vessel_name,vessel_no,manifest_cargo_type_desc,application_date_s,party_name,edi_enabled,status_flag_desc"
					columnNames="IA/EA No,Vessel Name,Vessel No,Cargo Type,Application Date,Party,EDI Enabled,Status"
					columnLengths="15,15,10,10,10,20,5,10"

					hyperLinkdField="ia_ea_no" 
					primaryKeys="ia_ea_no,ia_ea_amend_srl_no,status_flag"
					actionName="ImportExportApplicationAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					conditionalFormatting="status_flag_desc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
					
					rootSearchActionName="ImportExportApplicationAction.action"
					rootSearchActionTask="filteredShow"
					
					extraHyperLinks="ImportExportApplicationAction.action,openReport,Print Report,Do you want to Print Report?,portOperation.application.importExportApplication.show.grid.hyperlink,Click to Print Report"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="status_flag_desc,Draft,Submit,Rejected"	
					
					miscLink="ImportExportApplicationAction.action" 
					miscLinkTask="calculateAmount"
					miscLinkAccessID="portOperation.application.importExportApplication.show.grid.delete"
					miscLinkToolTip="View&nbsp;Assessed&nbsp;Amount"
					
					deleteLinkAccessID="portOperation.application.importExportApplication.show.grid.delete"
					deleteLink="ImportExportApplicationAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
							
			/>
			
			<%
			String vTask = (String) request.getParameter("task");
			if(vTask.equals("calculateAmount")){
			%>
			<g:PopupMessage height="200" width="50" top="70" left="140"/>
			<%}else{ %> 
			<g:PopupMessage height="120" width="40" top="70" left="140"/>
			<%} %>
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>