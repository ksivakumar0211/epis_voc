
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
		
			    <s:form action="RentDemandNtGenAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink linkAccessId="cargoOperation.transaction.rentDemandNtGen.add" 
			    text="Click here to Add new Rental Demand Note Generation" 
				task="add" />		 
		    </td>
	    </tr>
    </table>
    
    <!-- hyperLinkdField="allotment_order_no" primaryKeys="rent_vac_document_no,rent_vac_amend_no,status_flag" -->
    
	<g:Grid tableLabel="Rental Demand Note Generation :"
			detailLinkAccessID="cargoOperation.transaction.rentDemandNtGen.show.grid.hyperlink"
	        fieldNames="demand_note_id,run_date,assessment_date,allotment_order_no,party_name,grand_total_amt,cfs_no,payment_date_s"
			columnNames="Demand Note Id(RDN),Generation Date,Demand Date,Allotment Order No,Party Name,Total Amount,CFS No,Payment Date"
			columnLengths="10,10,10,15,15,10,15,10"			
			hyperLinkdField="demand_note_id" 
			primaryKeys="process_id,party_code,allotment_order_no,status_flag,demand_note_id"			
			actionName="RentDemandNtGenAction.action" 
			task="edit" 
			tableHeightInPx="280"			
			
											
			rootSearchActionName="RentDemandNtGenAction.action"
			rootSearchActionTask="filteredShow"	
						
			extraHyperLinks="RentDemandNtGenAction.action,reportGenerate,Generate Report,Do you want to Generate Report?,cargoOperation.transaction.rentDemandNtGen.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="demand_note_id,K"
			
		/>
		<!-- 
			deleteLinkAccessID="cargoOperation.transaction.rentDemandNtGen.show.delete"
			deleteLink="RentDemandNtGenAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to Delete this Rental Demand Note Generation"
			deleteLinkConfirmationMsg="Sure To Delete this Rental Demand Note Generation Parmanently?"
			deleteLinkConditionColumnName="statusFlagDesc"
			deleteLinkConditionColumnValue="Submit" -->
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
