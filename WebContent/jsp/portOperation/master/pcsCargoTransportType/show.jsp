<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="PCSCargoTransportTypeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.PCScargoTransportType.add" text="Click here to add new PCS Cargo Transportation Type" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    <g:Grid tableLabel="Cargo Transport Type:"
			detailLinkAccessID="portOperation.master.PCScargoTransportType.show.grid.hyperlink"
	        fieldNames="cargo_trans_type_id,cargo_trans_type_desc,delFlagDesc"
			columnNames="PCS Cargo Transportation Type,PCS Cargo Transportation Type Description,Active"
			columnLengths="10,20,10"
			hyperLinkdField="cargo_trans_type_id" 
			primaryKeys="cargo_trans_type_id"
			actionName="PCSCargoTransportTypeAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />
	
</body>
</html>