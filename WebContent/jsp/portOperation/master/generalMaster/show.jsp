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
		
			    <s:form action="GeneralMasterAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.generalMaster.add" text="Click here to add new General Master" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="General Masters:"
		detailLinkAccessID="portOperation.master.generalMaster.show.grid.hyperlink"
	    fieldNames="tabtype,tab_name,delFlagDesc"
		columnNames="General Master Type,General Master Name,Active"
		columnLengths="5,5,5"
		hyperLinkdField="tabtype" primaryKeys="tabtype"
		actionName="GeneralMasterAction.action" task="edit" 
		tableHeightInPx="300"
        searchPageResultName="show"
            
        conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
   
		/>	
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
