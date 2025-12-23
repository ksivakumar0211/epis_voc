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
			
				    <s:form action="AssesmentAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.transaction.assesment.add" text="Click here to add new Assesment" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Assesment:"
		        detailLinkAccessID="railwayOperation.transaction.assesment.show.grid.hyperlink"
		        fieldNames="asst_bill_no,cfs_date_s,vessel_no,vessel_name,agent_cd,agent,grand_amt,status"
		        columnNames="CFS Number,CFS Date,Vessel Number,Vessel Name,Agent Code,Agent,Grand Amount,Status"
		        columnLengths="20,10,10,15,10,25,10,8"
		        hyperLinkdField="asst_bill_no" primaryKeys="asst_bill_no"
		        actionName="AssesmentAction.action" task="edit"
		        tableHeightInPx="300"
		        rootSearchActionName="AssesmentAction.action"
		        rootSearchActionTask="filteredShow"
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>