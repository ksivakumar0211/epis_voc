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
			
				    <s:form action="NoticeToVacateBerthAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="vessel.transaction.noticeToVacateBerth.add" text="Click here to add new Notice To Vacate Berth" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Notice To Vacate Berth:"
				detailLinkAccessID="vessel.transaction.noticeToVacateBerth.show.grid.hyperlink"
		        fieldNames="vessel_no,vesselName,calinv_vcn,agentName,currentLocation,notice_issued_dt_s,add_charg_st_dt_s"
				columnNames="Vessel No,Vessel Name,VCN,Agent Name,Berth,Notice Issued Date,Additional Charges Starting Date"
				columnLengths="10,10,10,10,10,10,10"
				hyperLinkdField="vessel_no" primaryKeys="notice_vb_id"
				actionName="NoticeToVacateBerthAction.action" task="edit" 
				tableHeightInPx="250" 		
				
				rootSearchActionName="NoticeToVacateBerthAction.action"
				rootSearchActionTask="filteredShow"	
				
				deleteLinkAccessID="portOperation.transaction.noticeToVacateBerth.show.delete"
				deleteLink="NoticeToVacateBerthAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Notice To Vacate Berth"
				deleteLinkConfirmationMsg="Are You Sure To Delete?"
				
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
