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
		
			    <s:form action="PackageCodeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.packageCode.add" text="Click here to Add New Package Code" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Package Code :"
			detailLinkAccessID="portOperation.master.packageCode.show.grid.hyperlink"
	        fieldNames="package_code,package_desc,man_code,pcs_package_code,delFlagDesc"
			columnNames="Package Code,Package Description,Existing Code,PCS Package Code,Active"
			columnLengths="10,30,10,20,10"
			hyperLinkdField="package_code" primaryKeys="package_code"
			actionName="PackageCodeAction.action" task="edit" 
			tableHeightInPx="300" 						
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			rootSearchActionName="PackageCodeAction.action"
			rootSearchActionTask="filteredShow"				
	/>
	
	<!-- searchPageResultName="show"	 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
