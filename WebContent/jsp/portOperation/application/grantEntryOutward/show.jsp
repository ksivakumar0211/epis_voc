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
		
			    <s:form action="GrantEntryOutwardAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<!-- 'lpk' Added by PROSENJIT on 23.08.2012. -->
					<s:hidden name="lpk" value="" />
					<!-- End of addition. -->
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.grantEntryOutward.add" text="Click here to add new Grant Entry Outward" task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Grant Entry Outward:"
			detailLinkAccessID="portOperation.application.grantEntryOutward.show.grid.hyperlink"
	        fieldNames="chpoe11_document_number,chpoe11_amendment_number,site_id,rot_no,rot_date_s,agentName,espected_date_of_load_s,grant_entry_out_dt_s,statusFlagDesc"
			columnNames="Document Number,Amendment Number,Site ID,Rotation No,Rotation Date,Shipping Agent,Expected Date of Commencement of Loading,Date of grant of Entry Outward,Status Flag"
			columnLengths="8,9,10,10,15,15,15,15,5"
			hyperLinkdField="chpoe11_document_number" primaryKeys="chpoe11_document_number,chpoe11_amendment_number"
			actionName="GrantEntryOutwardAction.action" task="edit"
			tableHeightInPx="300" 						
			rootSearchActionName="GrantEntryOutwardAction.action"
			rootSearchActionTask="filteredShow"		
			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"						
		/>
		<!-- 'conditionalFormatting' Added by PROSENJIT on 23.08.2012 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
