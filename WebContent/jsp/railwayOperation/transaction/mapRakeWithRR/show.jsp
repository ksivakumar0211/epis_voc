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
			
				    <s:form action="RRwagonRecvAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.transaction.mapRakeWithRR.add" text="Click here to add new Map Rake With RR" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Map Rake With RR:"
				detailLinkAccessID="railwayOperation.transaction.mapRakeWithRR.show.grid.hyperlink"
		        fieldNames="agentNm,rake_no,arrvial_dt_s,rr_no,rr_dt_s"
				columnNames="Agent,Rake No,Arrival Date,RR No,RR Date"
				columnLengths="10,10,10,10,10"
				hyperLinkdField="agentNm" 
				primaryKeys="rake_no"
				actionName="RRwagonRecvAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				rootSearchActionName="RRwagonRecvAction.action"
				rootSearchActionTask="filteredShow"	
				
				
				deleteLinkAccessID="railwayOperation.transaction.mapRakeWithRR.delete"
				deleteLink="RRwagonRecvAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Record"
				deleteLinkConfirmationMsg="Are you sure to delete?"
		/>
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
