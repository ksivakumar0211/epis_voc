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
		
			    <s:form action="WharfageChargesCargoAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="cargoOperations.transaction.wharfageCharges.add" 
			    			  	text="Click here to add new Wharfage Charges" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Wharfage Charges:"
					detailLinkAccessID="cargoOperations.transaction.wharfageCharges.show.grid.hyperlink"
			        fieldNames="ref_cfs_no,ref_assessment_date_s,vessel_no,vessel_name,appl_no,cha_party_conv_name,consignee_exporter_name,cargo_description,quantity,total_amount,endorsement_no"
					columnNames="CFS No,CFS Date,Vessel No,Vessel Name,Application No,Cargo Handling Agent,Consignee/Exporter,Cargo,Quantity,Amount,Endorsement No"
					columnLengths="10,7,7,15,10,15,15,15,5,7,10"

			       	hyperLinkdField="ref_cfs_no" 
					primaryKeys="ref_assessment_no,ref_cfs_no,appl_no"
					actionName="WharfageChargesCargoAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					
					rootSearchActionName="WharfageChargesCargoAction.action"
					rootSearchActionTask="filteredShow"
				

					extraHyperLinks="WharfageChargesCargoAction.action,reportGenerate,Print Report,Do you want to Print Report?,cargoOperations.transaction.wharfageCharges.show.grid.hyperlink,Click to Print Report"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="ref_assessment_no,x"
					
				/>	
				<table width="100%">
				<tr>
					<td align="right">	   
						<a href="javascript:openReport();">IGM/Shipping Bill Report</a>       
						
					</td>
				</tr>
			</table>
<!-- 					conditionalFormatting="status_flag_desc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown" -->
<%-- 					extraHyperLinks="WharfageChargesCargoAction.action,openReport,Print Report,Do you want to Print Report?,portOperation.application.importExportApplication.show.grid.hyperlink,Click to Print Report" --%>
<%-- 					extraHyperLinksWidth="7" --%>
<%-- 					extraHyperLinksColumnConditions="status_flag_desc,Draft,Submit,Rejected"	 --%>
					
<%-- 					miscLink="WharfageChargesCargoAction.action"  --%>
<%-- 					miscLinkTask="calculateAmount" --%>
<%-- 					miscLinkAccessID="portOperation.application.importExportApplication.show.grid.delete" --%>
<%-- 					miscLinkToolTip="View&nbsp;Assessed&nbsp;Amount" --%>
					
<%-- 					deleteLinkAccessID="portOperation.application.importExportApplication.show.grid.delete" --%>
<%-- 					deleteLink="WharfageChargesCargoAction.action" --%>
<%-- 					deleteLinkTask="delete" --%>
<%-- 					deleteLinkToolTip="Click to delete this Record" --%>
<%-- 					deleteLinkConfirmationMsg="Are you sure to delete?" --%>
							
<!-- 			/> -->
			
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