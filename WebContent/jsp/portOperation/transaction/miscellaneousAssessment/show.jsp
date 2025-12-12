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
			
				    <s:form action="MiscellaneousAssessmentAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" /> 
					</s:form>
			
				    <g:QuickLink linkAccessId="portOperation.transaction.miscellaneousAssessment.add" text="Click here to add new Miscellaneous Assessment" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Miscellaneous Assessment:"
				detailLinkAccessID="portOperation.transaction.miscellaneousAssessment.show.grid.hyperlink"
		        fieldNames="misc_assessment_no,misc_assessment_date,bill_no,billToPartyIdDesc,statusFlagDesc,drCrFlagDesc"
				columnNames="Miscellaneous Assessment No,Miscellaneous Assessment Date,Bill No,Bill To Party,Status,Debit/Credit Note"
				columnLengths="10,10,10,10,10,10"
				hyperLinkdField="misc_assessment_no" primaryKeys="misc_assessment_no"
				actionName="MiscellaneousAssessmentAction.action" task="edit" 
				tableHeightInPx="300"
				
				rootSearchActionName="MiscellaneousAssessmentAction.action"
				rootSearchActionTask="filteredShow"	
				
				conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
				
				highlightedColumnName="drCrFlagDesc"
				highlightedColumnValue="Debit Note"
				
				deleteLinkAccessID="portOperation.transaction.miscellaneousAssessment.show.delete"
				deleteLink="MiscellaneousAssessmentAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Miscellaneous Assessment"
				deleteLinkConfirmationMsg="Are you sure to delete?"
				deleteLinkConditionColumnName="status_flag"
				deleteLinkConditionColumnValue="S"
				
			extraHyperLinks="MiscellaneousAssessmentAction.action,billGenerate,Generate Bill,Do you want to Generate Bill?,portOperation.transaction.miscellaneousAssessment.show.grid.hyperlink,Click to Generate Bill"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag,K"	
			
		/>
		
		<g:PopupMessage height="100" width="50" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>
</html>
