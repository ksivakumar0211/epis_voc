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
		    
		    <s:form action="CargoAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
			<g:QuickLink linkAccessId="portOperation.master.cargo.add" text="Click here to add new Cargo" 
				     task="add" />	
				
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="Cargo:"
			detailLinkAccessID="portOperation.master.cargo.show.grid.hyperlink"
	        fieldNames="cargo_cd,cargo_cd_desc,cargo_type_desc,man_cargo_cd,delFlagDesc"
			columnNames="Cargo Code,Cargo Code Description,Sub Group,Group Code,Delete Flag"
			columnLengths="15,20,20,15,10"
			hyperLinkdField="cargo_cd" primaryKeys="cargo_cd"
			actionName="CargoAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>