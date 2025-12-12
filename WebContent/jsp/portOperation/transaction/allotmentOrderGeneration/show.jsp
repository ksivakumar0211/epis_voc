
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
		
			    <s:form action="AllotmentOrderGenerationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
					
					<s:hidden name="bean.rent_req_amend_no" />
					
				</s:form>
		
			    <g:QuickLink  text="Click here to Add new Allotment Order Generation" task="add" />
		    </td>
	    </tr>
    </table>
    
<%-- 	<g:Grid tableLabel="Rent Requisition Feed Back :" --%>
<!-- 			detailLinkAccessID="portOperation.transaction.rentRequisitionFeedBack.show.grid.hyperlink" -->
			
<!-- 			fieldNames="application_no,application_date_s,agent_nm,vessel_name,rent_start_date_s,no_of_periods" -->
<!-- 			columnNames="Application No,Application Date,Party,VCN,Rent Start Date,No Of Periods" -->
<!-- 			columnLengths="20,15,15,10,15,10" -->
<!-- 			hyperLinkdField="application_no" primaryKeys="rent_req_document_no,rent_req_amend_no" -->
<!-- 			actionName="AllotmentOrderGenerationAction.action" task="edit"  -->
<!-- 			tableHeightInPx="280"			 -->
										
<!-- 			rootSearchActionName="AllotmentOrderGenerationAction.action" -->
<!-- 			rootSearchActionTask="filteredShow"	 -->
			
<!-- 			extraHyperLinks="AllotmentOrderGenerationAction.action,reportGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.rentRequisitionFeedBack.show.grid.hyperlink,Click to Generate Report" -->
<!-- 			extraHyperLinksWidth="7" -->
<!-- 			extraHyperLinksColumnConditions="rent_req_document_no,K" -->
<!-- 			/> -->

			<g:Grid tableLabel="Rent Requisition Feed Back :"
			detailLinkAccessID="portOperation.transaction.allotmentOrderGeneration.tab.delete"
			fieldNames="allotment_order_no,allotment_order_date_s,agent_name,groundLocDesc,quantity,caution_deposit_opbal,instrument_no,instrument_date_s"
			columnNames="Allotment No.,Allotment Date,Agent,Plot No.,Area,Advance Amount,Payment Reference No.,Payment Reference Date"
			columnLengths="10,10,15,15,10,10,10,10"
			hyperLinkdField="allotment_order_no" 
			primaryKeys="rent_req_document_no,rent_req_amend_no,allotment_order_no"
			actionName="AllotmentOrderGenerationAction.action" 
			task="edit" 
			tableHeightInPx="280"			
										
			rootSearchActionName="AllotmentOrderGenerationAction.action"
			rootSearchActionTask="filteredShow"	
			
			extraHyperLinks="AllotmentOrderGenerationAction.action,reportGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.allotmentOrderGeneration.tab.ok,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="rent_req_document_no,K"
			/>
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
