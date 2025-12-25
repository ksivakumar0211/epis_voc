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
		
			    <s:form action="ManEntryReqcacAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="cargoOperation.transaction.manualEntryReqcac.add" text="Click here to Add new Request for Wharfage Charge Assessment" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Request for Wharfage Charge Assessment :"
			detailLinkAccessID="cargoOperation.transaction.manualEntryReqcac.show.grid.hyperlink"
	        fieldNames="reqcoc_document_number,created_on_s,ref_cfs_no,ref_assessment_date_s,vessel_number,vessel_name,agentNameDesc,hsCommDesc,quantity_2,cargo_fob_cif,total_amount"
			columnNames="Request No,Request Date,CFS No,CFS Date,Vessel No,Vessel Name,CHA Agent,Cargo Name,Quantity(UOM),Cargo FOB/CIF,Total Amount"
			columnLengths="10,10,10,8,8,8,10,8,8,8,8"
			hyperLinkdField="reqcoc_document_number" primaryKeys="reqcoc_document_number"
			actionName="ManEntryReqcacAction.action" task="edit" 
			tableHeightInPx="250" 
			
			rootSearchActionName="ManEntryReqcacAction.action"
			rootSearchActionTask="filteredShow"	
							
			deleteLinkAccessID="cargoOperation.transaction.manualEntryReqcac.show.delete"
			deleteLink="ManEntryReqcacAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Request for Wharfage Charge Assessment"
			deleteLinkConfirmationMsg="Sure to delete this Request for Wharfage Charge Assessment?"
			/>
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"	 
		searchPageResultName="show"-->
				
			<!-- searchPageResultName="show"	
					 -->
			<table width="100%">
				<tr>
					<td align="right">	   
						<a href="javascript:openReport();">IGM/Shipping Bill Report</a>       
						
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to Request for Wharfage Charge Assessment Show" 
								     linkAccessId="cargoOperation.transaction.manualEntryReqcac.show"
								     task="show" />	          
					</td>
				</tr>
			</table>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
