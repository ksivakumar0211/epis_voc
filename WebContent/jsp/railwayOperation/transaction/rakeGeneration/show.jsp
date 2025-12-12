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
			
				    <s:form action="RakeGenerationAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.transaction.rakeGeneration.add" text="Click here to add new Rake Generation" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Rake Generation:"
				detailLinkAccessID="railwayOperation.transaction.rakeGeneration.show.grid.hyperlink"
		        fieldNames="rake_no,arrival_dt_s,train_name,agent_cd,agentNm,asst_bill_no"
				columnNames="Rake No,Arrival Date,Train Name,Agent Code,Agent,CFS No"
				columnLengths="10,10,10,10,15,10"
				hyperLinkdField="rake_no" 
				primaryKeys="rake_no"
				actionName="RakeGenerationAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				rootSearchActionName="RakeGenerationAction.action"
				rootSearchActionTask="filteredShow"	
				
			
		/>
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
