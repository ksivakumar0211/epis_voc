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
		
			    <s:form action="IncentiveAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Incentive:"
					detailLinkAccessID="chlp.transaction.incentive.show.grid.hyperlink"
			        fieldNames="incentive_dt_s,shift_name,stevedor_agent_name,emp_name,cargo_name,vcn,incentive_amt,dust_allow,crane_allow"
					columnNames="Incentive Date,Shift,Stevadore Agent,Employee,Cargo,VCN,Incentive Amount,Dust Allow,Crane Allow"
					columnLengths="10,10,15,10,10,10,10,10,10"
					hyperLinkdField="incentive_dt_s" 
					primaryKeys="vcn,emp_no,incentive_dt_s,stevedor_agent,cargo"
					actionName="IncentiveAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					rootSearchActionName="IncentiveAction.action"
					rootSearchActionTask="filteredShow"
			/>

	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>