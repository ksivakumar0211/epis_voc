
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
		
			    <s:form action="DemandNotePaymentAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		    </td>
	    </tr>
    </table>
    
   <g:Grid tableLabel="Demand Note Generation :"
			detailLinkAccessID="portOperation.transaction.licenseRentDemandNoteGeneration.show.grid.hyperlink"
	        fieldNames="process_id,run_date,assessment_date,allotment_order_no,party_name,rent_amount,demandNoteTypeDesc,statusFlagDesc"
			columnNames="Process Id,Run Date,Assessment Date,Allotment Order No,Party Name,Total Amount,Demand Note Type,Status"
			columnLengths="15,12,10,10,20,10,10,8"			
			hyperLinkdField="process_id" 
			primaryKeys="process_id,party_code,allotment_order_no,status_flag"			
			actionName="DemandNotePaymentAction.action" 
			task="edit" 
			tableHeightInPx="280"			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
											
			rootSearchActionName="DemandNotePaymentAction.action"
			rootSearchActionTask="filteredShow"	
			
			/>
			
<%-- 			extraHyperLinks="LicenseRentDemandNoteGenerationAction.action,billGenerate,Generate Bill,Do you want to Generate Bill?,portOperation.transaction.licenseRentDemandNoteGeneration.show.grid.hyperlink,Click to Generate Bill" --%>
<%-- 			extraHyperLinksWidth="7" --%>
<%-- 			extraHyperLinksColumnConditions="status_flag,K"	 --%>
			
<%-- 			deleteLinkAccessID="portOperation.transaction.licenseRentDemandNoteGeneration.show.delete" --%>
<%-- 			deleteLink="LicenseRentDemandNoteGenerationAction.action" --%>
<%-- 			deleteLinkTask="delete" --%>
<%-- 			deleteLinkToolTip="Click to Delete this Demand Note Generation" --%>
<%-- 			deleteLinkConfirmationMsg="Sure To Delete this Demand Note Parmanently?" --%>

		
			<!-- 
			extraHyperLinks="LicenseRentDemandNoteGenerationAction.action,billGenerate,Generate Bill,Do you want to Generate Bill?,portOperation.transaction.licenseRentDemandNoteGeneration.show.grid.hyperlink,Click to Generate Bill"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="dummy,no"	 -->
			
			<!-- deleteLinkAccessID="portOperation.transaction.licenseRentDemandNoteGeneration.show.delete"
			deleteLink="LicenseRentDemandNoteGenerationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to Delete this Demand Note Generation"
			deleteLinkConfirmationMsg="Sure To Delete this Demand Note Parmanently?"
			 -->
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
