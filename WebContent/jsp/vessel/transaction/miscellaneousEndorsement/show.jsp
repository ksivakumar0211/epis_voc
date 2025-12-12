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
		
			    <s:form action="MiscellaneousEndorsementAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
				<g:QuickLink linkAccessId="vessel.transaction.miscEndorsement.add" text="Click here to add new Miscellaneous Endorsement" 
				     		 task="add" />
	    					 
		    </td>
	    </tr>
	   
    </table>
    
    
     
     <g:Grid tableLabel="Miscellaneous Charges:"
					detailLinkAccessID="vessel.transaction.miscEndorsement.show.grid.hyperlink"
			        fieldNames="endr_no,vessel_no,vessel_name,agent,endorse_date_s,tot_amt"
					columnNames="Endorsement No,Vessel No,Vessel Name,Agent,Endorsement Date,Bill&nbsp;Amt"
					columnLengths="10,10,10,10,10,10"
					hyperLinkdField="endr_no" 
					primaryKeys="endr_no"
					actionName="MiscellaneousEndorsementAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					rootSearchActionName="MiscellaneousEndorsementAction.action"
			        rootSearchActionTask="filteredShow"
	
			/>
     
    
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>