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
		
			    <s:form action="SurveyReportAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<!-- Add the following field by Achintya on 17-AUG-2012, as it is required for architectural change by Subhajit Basak  -->
					<s:hidden name="lpk" value="" />
					<!-- Achintya End - 17-AUG-2012 -->
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.surveyReport.add" text="Click here to add new Survey Report" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Survey Report:"
			detailLinkAccessID="portOperation.transaction.surveyReport.show.grid.hyperlink"
			fieldNames="ia_ea_no,item_no,cargoDesc,quantity,surveyUOMDesc"
			columnNames="Import/Export Application No,Item No,Cargo,Survey Quantity,Survey UOM"
			columnLengths="10,10,10,10,10"			
			hyperLinkdField="ia_ea_no" primaryKeys="survey_document_no,survey_amend_no"
			actionName="SurveyReportAction.action" task="edit" 
			tableHeightInPx="250"
			
			rootSearchActionName="SurveyReportAction.action"
			rootSearchActionTask="filteredShow"		
			
			extraHyperLinks="SurveyReportAction.action,reportGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.surveyReport.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="survey_document_no,K"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
