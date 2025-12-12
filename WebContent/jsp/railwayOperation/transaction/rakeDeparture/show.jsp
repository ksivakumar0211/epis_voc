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
			
				    <s:form action="RakeDepartureAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.transaction.rakeDeparture.add" text="Click here to add new Rake Generation" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Rake Departure:"
				detailLinkAccessID="railwayOperation.transaction.rakeDeparture.show.grid.hyperlink"
		        fieldNames="departure_rake_no,rake_no,departure_date_s,gate_pass_no"
				columnNames="Departure Rake No,Rake No,Departure Date,Gate Pass No"
				columnLengths="10,10,10,10"
				hyperLinkdField="departure_rake_no" 
				primaryKeys="departure_rake_no"
				actionName="RakeDepartureAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				rootSearchActionName="RakeDepartureAction.action"
				rootSearchActionTask="filteredShow"	
				
				
				deleteLinkAccessID="railwayOperation.transaction.rakeDeparture.delete"
				deleteLink="RakeDepartureAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Record"
				deleteLinkConfirmationMsg="Are you sure to delete?"
		/>
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
