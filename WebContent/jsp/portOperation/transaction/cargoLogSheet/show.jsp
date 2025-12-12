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
		
			    <s:form action="CargoLogSheetAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink linkAccessId="portOperation.transaction.cargoLogSheet.add" 
			    			 text="Click here to add new Cargo Log Sheet" 
				     		 task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Cargo Log Sheet:"
					detailLinkAccessID="portOperation.transaction.cargoLogSheet.show.grid.hyperlink"
			        fieldNames="vessel_no,vessel_name,logsheet_date_s,shift_name,location_name,work_commence_time_s,work_finish_time_s,log_sheet_activity_desc"
					columnNames="Vessel No,Vessel&nbsp;Name,Logsheet Date,Shift,Location,Work Commence Time,Work Finish Time,Activity"
					columnLengths="10,10,8,8,14,10,10,10,5"
					hyperLinkdField="vessel_no" 
					primaryKeys="log_sheet_no,log_sheet_activity"
					actionName="CargoLogSheetAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					conditionalFormatting="log_sheet_activity_desc:SEE,Finalize,,Green@SEE,Non&nbsp;Finalize,,Red"
					
					rootSearchActionName="CargoLogSheetAction.action"
					rootSearchActionTask="filteredShow"
					
					deleteLinkAccessID="portOperation.transaction.cargoLogSheet.show.delete"
					deleteLink="CargoLogSheetAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
										
					extraHyperLinks="CargoLogSheetAction.action,reportGenerate,Print Report,Do you want to Print Report?,portOperation.transaction.cargoLogSheet.show.grid.hyperlink,Click to Print Report"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="log_sheet_no,x"
		
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
 
</html>