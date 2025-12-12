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
			
				    <s:form action="DepositAccountPassCollectionAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="cargoOperation.transaction.passCollectionDepoAcc.add" text="Click here to add new Pass Collection Deposit Account" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Pass Collection Deposit Account :"
				detailLinkAccessID="cargoOperation.transaction.passCollectionDepoAcc.show.grid.hyperlink"
		        fieldNames="trans_no,trans_date_s,agentNm,vessel_no,agent_category"
			    columnNames="Transaction No,Transaction Date,Agent,Vessel No,Agent Category"
			    columnLengths="20,10,30,20,10"
				hyperLinkdField="trans_no" primaryKeys="trans_no"
			    actionName="DepositAccountPassCollectionAction.action" task="edit"  
				tableHeightInPx="300" 	
					
				rootSearchActionName="DepositAccountPassCollectionAction.action"
				rootSearchActionTask="filteredShow"
		/>
		<!--  conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"  -->
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
