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
		
			    <s:form action="GatePassAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />		
					<s:hidden name="lpk" value="" />
					
				</s:form>
			<!-- QuickLink modified by PROSENJIT on 29.08.2012,as instructed by Subhabrata da -->
			    <g:QuickLink linkAccessId="portOperation.transaction.gatePass.add" text="Click here to Add new Gate Pass" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    <!-- Modification has been done by PROSENJIT on 29.08.2012,as instructed by Subhabrata da -->
	<g:Grid tableLabel="Gate Pass:"
			
	        fieldNames="documentDesc,concessionDesc,concession_pct,vipDesc,valid_till_s,amt_to_be_paid,statusFlagDesc"
			columnNames="Gate Pass Type,Concession,Concession Percentage,VIP,Valid Till,Amount to Be Paid,Status"
			columnLengths="12,10,10,10,12,15,10"
			hyperLinkdField="documentDesc" primaryKeys="gate_pass_document_number"
			actionName="GatePassAction.action" task="edit" 
			tableHeightInPx="265"
			
			rootSearchActionName="GatePassAction.action"
			rootSearchActionTask="filteredShow"		
			
			extraHyperLinks="GatePassAction.action,billGenerate,Print Report,Do you want to Generate Bill?,portOperation.transaction.surveyReport.show.grid.hyperlink,Click to Print Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="statusFlagDesc,no"	
			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"	
		/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
