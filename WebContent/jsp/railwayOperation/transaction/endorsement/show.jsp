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
			
				    <s:form action="RailEndorsementAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.transaction.endorsement.add" text="Click here to add new Endorsement" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Endorsement:"
				detailLinkAccessID="railwayOperation.transaction.endorsement.show.grid.hyperlink"
		        fieldNames="endr_bill_no,agentNm,vessel_no,vessel_name,endorse_date_s,assessed_amt,actual_amt"
				columnNames="Endorsement Bill No,Agent,Vessel Number,Vessel Name,Endorsement Date,Assessed Amount,Actual Amount"
				columnLengths="15,25,10,20,10,10,10"
				hyperLinkdField="endr_bill_no" 
				primaryKeys="endr_bill_no"
				actionName="RailEndorsementAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				rootSearchActionName="RailEndorsementAction.action"
				rootSearchActionTask="filteredShow"	/>
				
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
