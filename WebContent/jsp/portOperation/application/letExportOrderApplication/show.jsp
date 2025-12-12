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
		
			    <s:form action="LetExportOrderApplicationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.letExportOrderApplication.add" text="Click here to Add new Let Export Order Application" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
<!-- searchPageResultName="show" -->
	<g:Grid tableLabel="Let Export Order Application:"
			detailLinkAccessID="portOperation.application.letExportOrderApplication.show.grid.hyperlink"
	        fieldNames="site_id,sb_no,sb_date_s,rotation_no,rotation_dt_s,nature_of_cargo,statusFlagDesc"
			columnNames="Site Id,SB No,SB Date,Rotation No,Rotation Date,Nature Of Cargo,Verified"
			columnLengths="10,10,10,10,20,20,10"
			hyperLinkdField="site_id" primaryKeys="chpoe07_document_number,chpoe07_amendment_number,status_flag"
			actionName="LetExportOrderApplicationAction.action" task="edit" 
			tableHeightInPx="160"     
        	
        	
			conditionalFormatting="statusFlagDesc:SEE,No,,Orange@SEE,Yes,,Blue"
			
			deleteLink="LetExportOrderApplicationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to Delete this Let Export Order"
			deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
			
			rootSearchActionName="LetExportOrderApplicationAction.action"
			rootSearchActionTask="filteredShow"	
			
			extraHyperLinks="LetExportOrderApplicationAction.action,generateReport,Generate Report,Do you want to Generate Report?,portOperation.application.letExportOrderApplication.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag,D"
			
	/>
	<!-- conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown" -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
