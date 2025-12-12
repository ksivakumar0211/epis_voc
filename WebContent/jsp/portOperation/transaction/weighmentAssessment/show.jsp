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
		
			    <s:form action="WeighmentAssessmentAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.weighmentAssessment.add" text="Click here to add new Weighment Assessment" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    <%-- The following block is commented by Rittwika on 03122012, as instructed by Subhabratada
         Reason: To add Extra column "GenerateBill" at Show Page Grid.
	<g:Grid tableLabel="Weighment Assessment:"
		
	    fieldNames="ref_assessment_no,ref_assessment_date_s,ref_cfs_no,ref_cfs_amend_no,appl_no,assess_qty_in_ton,rate_of_weighment,ref_assess_amt,ref_assess_tot_amt,bill_to_party_name"
		columnNames="Assessment No.,Assessment Date,CFS No.,CFS Amend No.,Application No.,Assess Qty In Ton,Rate Of Weighment,Assess Amount,Assess Total Amount,Bill To Party"
		columnLengths="10,10,10,10,10,10,10,10,10,10,10"
		hyperLinkdField="ref_assessment_no" 
		primaryKeys="ref_assessment_no,ref_cfs_no"
		tableHeightInPx="250"
		actionName="WeighmentAssessmentAction.action" task="edit"
		
		deleteLinkAccessID="portOperation.transaction.weighmentAssessment.delete"
		deleteLink="WeighmentAssessmentAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" 
		
		rootSearchActionName="WeighmentAssessmentAction.action"
		rootSearchActionTask="filteredShow"	/> <!-- detailLinkAccessID="portOperation.transaction.weighmentAssessment.show.grid.hyperlink" -->
			
		--%>
		<g:Grid tableLabel="Weighment Assessment:"
		detailLinkAccessID="portOperation.transaction.weighmentAssessment.show.grid.hyperlink"
	    fieldNames="ref_assessment_no,ref_assessment_date_s,ref_cfs_no,ref_cfs_amend_no,appl_no,assess_qty_in_ton,rate_of_weighment,ref_assess_amt,ref_assess_tot_amt,bill_to_party_name"
		columnNames="Assessment No.,Assessment Date,CFS No.,CFS Amend No.,Application No.,Assess Qty In Ton,Rate Of Weighment,Assess Amount,Assess Total Amount,Bill To Party"
		columnLengths="10,8,10,10,8,8,8,8,10,10,10"
		hyperLinkdField="ref_assessment_no" 
		primaryKeys="ref_assessment_no,ref_cfs_no"
		tableHeightInPx="250"
		actionName="WeighmentAssessmentAction.action" task="edit"
				
		rootSearchActionName="WeighmentAssessmentAction.action"
		rootSearchActionTask="filteredShow"	
		
		extraHyperLinks="WeighmentAssessmentAction.action,billGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.weighmentAssessment.show.grid.hyperlink,Click to Generate Report"
		extraHyperLinksWidth="7"
		extraHyperLinksColumnConditions="status_flag,D"
		
		deleteLinkAccessID="portOperation.transaction.weighmentAssessment.delete"
		deleteLink="WeighmentAssessmentAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?"
		deleteLinkConditionColumnName="statusDesc"
		deleteLinkConditionColumnValue="Submit"
		/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
