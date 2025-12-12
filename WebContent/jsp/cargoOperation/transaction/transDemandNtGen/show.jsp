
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
		    <td align="left">
		
			    <s:form action="TransDemandNtGenAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink linkAccessId="cargoOperation.transaction.transDemandNtGen.add" 
			    text="Click here to Add new Transit Demand Note Generation" 
				task="add" />		 
		    </td>
	    </tr>
    </table>
    
    <!-- hyperLinkdField="allotment_order_no" primaryKeys="rent_vac_document_no,rent_vac_amend_no,status_flag" -->
    
	<g:Grid tableLabel="Transit Demand Note Generation :"
			detailLinkAccessID="cargoOperation.transaction.transDemandNtGen.show.grid.hyperlink"
	        fieldNames="demand_note_id,run_date,assessment_date,ia_ea_no,party_name,grand_total_amt,cfs_no,payment_date_s"
			columnNames="Demand Note Id(TDN),Generation Date,Demand Date,IA/EA No,Party Name,Total Amount,CFS No,Payment Date"
			columnLengths="10,10,10,10,10,15,10,10,10"			
			hyperLinkdField="demand_note_id" 
			primaryKeys="process_id,party_code,allotment_order_no,status_flag,demand_note_id"			
			actionName="TransDemandNtGenAction.action" task="edit" 
			tableHeightInPx="280"			
			
											
			rootSearchActionName="TransDemandNtGenAction.action"
			rootSearchActionTask="filteredShow"	
			
			extraHyperLinks="TransDemandNtGenAction.action,reportGenerate,Print Report,Do you want to Print Report?,cargoOperation.transaction.transDemandNtGen.show.grid.hyperlink,Click to Print Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="demand_note_id,x"
						
			deleteLinkAccessID="cargoOperation.transaction.transDemandNtGen.show.delete"
			deleteLink="TransDemandNtGenAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to Delete this Demand Note Generation"
			deleteLinkConfirmationMsg="Sure To Delete this Transit Demand Note Generation Parmanently?"
			deleteLinkConditionColumnName="statusFlagDesc"
			deleteLinkConditionColumnValue="Submit"
			
		/>
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
