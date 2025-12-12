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
		
			    <s:form action="ETAAmendmentAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				
		
			    <g:QuickLink linkAccessId="agent.application.etaAmmend.add" text="Click here to add new ETA Ammend" 
				     task="add" />
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="ETA Ammend:"
			detailLinkAccessID="agent.application.etaAmmend.show.grid.hyperlink"
	        fieldNames="vessel_no,vessel_name,vessel_typenm"
	       	columnNames="Vessel No,Vessel Name,Vessel Type Name"
			columnLengths="10,10,10"
			hyperLinkdField="vessel_no" 
			primaryKeys="vessel_no"
			actionName="ETAAmendmentAction.action" 
			task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="ETAAmendmentAction.action"
			rootSearchActionTask="filteredShow"	/>
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
