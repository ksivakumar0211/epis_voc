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
			
				    <s:form action="LocoRequisitionAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.transaction.locoRequisition.add" text="Click here to add new Loco Requisition" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Loco Requisition:"
				detailLinkAccessID="railwayOperation.transaction.locoRequisition.show.grid.hyperlink"
		        fieldNames="loco_ind_no,ind_acp_ts_s,ind_sub_ts_s,agent_cd,cargo_qty,loco_hire_ts_s,loco_rel_ts_s,delFlagDesc"
				columnNames="Loco Indent Number,Indent Acceptance Date,Indent Submission Date,Agent,Cargo Quantity,Loco Hire Date,Loco Release Date,Active"
				columnLengths="10,10,9,10,10,10,10,10"
				hyperLinkdField="loco_ind_no" primaryKeys="loco_ind_no"
				actionName="LocoRequisitionAction.action" task="edit" 
				tableHeightInPx="200" 		
				conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
				rootSearchActionName="LocoRequisitionAction.action"
			rootSearchActionTask="filteredShow"	
		/>
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
