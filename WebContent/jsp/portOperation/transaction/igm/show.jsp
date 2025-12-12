<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
    	<tr>
		    <td align="right">
		    
		    <s:form action="IGMAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
			<g:QuickLink linkAccessId="portOperation.transaction.igm.add" text="Click here to add new IGM" 
				     task="add" />	
				
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="IGM:"
			detailLinkAccessID="portOperation.transaction.igmManifest.show.grid.hyperlink"
	        fieldNames="chpoi03_document_number,chpoi03_amendment_number,igm_no,igm_date,imo_code_of_vessel,statusFlagDesc"
			columnNames="Document Number,Amendment Number,IGM No,IGM Date,IMO Code,Status"
			columnLengths="20,15,10,10,10,10"
			hyperLinkdField="chpoi03_document_number" primaryKeys="chpoi03_document_number,chpoi03_amendment_number,status_flag"
			actionName="IGMAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			deleteLinkAccessID="portOperation.transaction.igm.show.delete"
			deleteLink="IGMAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this IGM"
			deleteLinkConfirmationMsg="Sure To Delete?"
			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
			
			rootSearchActionName="IGMAction.action"
			rootSearchActionTask="filteredShow" 
			
			extraHyperLinks="IGMAction.action,generateReport,Generate Report,Do you want to Generate Report?,portOperation.transaction.igmManifest.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag,D"
		/>
		<!-- 'conditionalFormatting' modified by PROSENJIT on 23.08.2012 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>