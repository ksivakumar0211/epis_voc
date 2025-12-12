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
		
			    <s:form action="ContainerISOCodeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink	linkAccessId="portOperation.master.containerISOCodeMasterAppl.add" 
			    			  	text="Click here to add new Container ISO Code" 
				     			task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Container ISO code:"
			detailLinkAccessID="portOperation.master.containerISOCodeMasterAppl.show.grid.hyperlink"
	        fieldNames="ctr_iso_cd,ctr_desc,ctr_size,ctr_type,pcs_ctr_iso_cd,delFlagDesc"
			columnNames="Container ISO Code ID,Container Description,Container Size,Container type,PCS Container ISO Code,Active"
			columnLengths="10,20,10,10,10,10"
			hyperLinkdField="ctr_iso_cd" 
			primaryKeys="ctr_iso_cd"
			actionName="ContainerISOCodeAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>