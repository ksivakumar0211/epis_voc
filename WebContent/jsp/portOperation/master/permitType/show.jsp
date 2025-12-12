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
			    <s:form action="PermitTypeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.permitType.add" text="Click here to Add new Permit Type" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Permit Type :"
			detailLinkAccessID="portOperation.master.permitType.show.grid.hyperlink"
	        fieldNames="permit_type_desc,no_of_days,permit_amt,currency_cd,activeFlagDesc"
			columnNames="Permit Type Description,No. of Days,Permit Amount,Currency Code,Active"
			columnLengths="25,10,10,10,10"
			hyperLinkdField="permit_type_desc" primaryKeys="permit_type_id"
			actionName="PermitTypeAction.action" task="edit" 
			tableHeightInPx="300" 									
			conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"		
			
			rootSearchActionName="PermitTypeAction.action"
			rootSearchActionTask="filteredShow"		
			
			/>
			
			<!-- searchPageResultName="show"			 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
