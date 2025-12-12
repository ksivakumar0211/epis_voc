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
		
			    <s:form action="OutOfChargeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.outOfCharge.add" text="Click here to add new OOC" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Out Of Charge:"
			detailLinkAccessID="portOperation.application.outOfCharge.show.grid.hyperlink"
	        fieldNames="igm_no,igm_date_s,line_number,sub_line_no,bill_of_entry_no,bill_of_entry_date_s,statusFlagDesc"
			columnNames="IGM Number,IGM Date,Line Number,Sub Line Number,Bill of Entry Number,Bill of Entry Date,Status"
			columnLengths="10,10,10,10,10,10,10"
			hyperLinkdField="igm_no" primaryKeys="chpoi10_document_number,chpoi10_amendment_number,status_flag"
			actionName="OutOfChargeAction.action" task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="OutOfChargeAction.action"
			rootSearchActionTask="filteredShow"
			
			deleteLinkAccessID="portOperation.application.outOfCharge.show.delete"
			deleteLink="OutOfChargeAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this OOC"
			deleteLinkConfirmationMsg="Are you sure to delete?"
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
			
			extraHyperLinks="OutOfChargeAction.action,generateReport,Generate Report,Do you want to Generate Report?,portOperation.application.outOfCharge.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag,D"
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
