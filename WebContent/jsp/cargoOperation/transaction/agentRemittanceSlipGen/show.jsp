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
		
			    <s:form action="AgentRemittanceSlipGenAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="cargoOperation.transaction.agentRemittanceSlipGen.add" text="Click here to Add new Agent Remittance Slip" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Agent Remittance Slip Generation :"
			detailLinkAccessID="cargoOperation.transaction.remittanceSlipGen.show.grid.hyperlink"
	        fieldNames="remittance_run_id,remittance_for_date_s,locationDesc,tot_rem_amount"
			columnNames="Remittance Id,Remittance Date,Location,Total Amount"
			columnLengths="20,20,20,20"
			hyperLinkdField=""  
			primaryKeys="remittance_run_id,remittance_for_date_s,location"
			actionName="AgentRemittanceSlipGenAction.action" task="edit" 
			tableHeightInPx="250" 									
			searchPageResultName="show"
						
			extraHyperLinks="AgentRemittanceSlipGenAction.action,billGenerate,Generate Report,Do you want to Generate Report?,cargoOperation.transaction.agentRemittanceSlipGen.show,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="locationDesc,X"
			/>
			<!-- hyperLinkdField="ia_ea_no"  -->
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"	 
		-->
	
	<!-- PK fields has been modified for Report generation. -->
			
			<!-- searchPageResultName="show"			 -->
			<!-- 
			rootSearchActionName="RemittanceSlipGenAction.action"
			rootSearchActionTask="filteredShow"	
				 -->
				 <!-- deleteLinkAccessID="cargoOperation.transaction.remittanceSlipGen.show.delete"
			deleteLink="RemittanceSlipGenAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Remittance Slip"
			deleteLinkConfirmationMsg="Sure To Delete this Remittance Slip?" -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
