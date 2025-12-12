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
		
			    <s:form action="PCSPackageTypeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.pcsPackageType.add" text="Click here to add new PCS Package Type" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="PCS Package Type:"
			detailLinkAccessID="portOperation.master.pcsPackageType.show.grid.hyperlink"
	        fieldNames="package_type_code,package_type_desc,delFlagDesc,pcs_package_type_code"
			columnNames="Package Type Code,Package Type Description,Active,PCS Package Type Code"
			columnLengths="18,48,10,10"
			hyperLinkdField="package_type_code" primaryKeys="package_type_code"
			actionName="PCSPackageTypeAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
