<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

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
		
			    <s:form action="WharfageRateMasterAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.wharfageRateMaster.add" 
			    	text="Click here to add new Wharfage Rate Master" 
				    task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Wharfage Rate Master:"
			detailLinkAccessID="portOperation.master.wharfageRateMaster.show.grid.hyperlink"
	        fieldNames="cargo_desc,advelorumDesc,foreignCoastalDesc,uomDesc,rate,effective_from_s,effective_to_s,zoneDesc,activeDeactiveDesc"
			columnNames="Cargo,Advelorum Flag,Foreign/ Coastal,UOM,Rate,Effective From,Effective To,Zone,Active/ Deactive"
			columnLengths="15,10,10,10,10,10,10,10,10"
			hyperLinkdField="cargo_desc" 
			primaryKeys="sor_slab_id"
			actionName="WharfageRateMasterAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="activeDeactiveDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
