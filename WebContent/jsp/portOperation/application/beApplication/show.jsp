<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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
		
			    <s:form action="BEApplicationAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
					
				</s:form>
				<g:QuickLink linkAccessId="portOperation.application.beApplication.add" 
			    			  	text="Click here to add new Bill of Entry" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
    
    <!-- Show page's columnLengths modified by Prosenjit on 26-09-2012. -->
    <g:Grid tableLabel="Bill of Entry :"
   					detailLinkAccessID="portOperation.application.beApplication.show.grid.hyperlink"
					fieldNames="igm_no,igm_date_s,line_no,sub_line_no,bl_no,bl_date_s,statusFlagDesc"
					columnNames="IGM No,IGM Date,Line No,Sub Line No,Bill of Entry No,Bill of Entry Date,Status"
					columnLengths="10,10,10,10,10,10,10"
					hyperLinkdField="igm_no" 
					primaryKeys="chpoi09_document_number,chpoi09_amendment_number,status_flag"
					actionName="BEApplicationAction.action" 
					task="edit"
					tableHeightInPx="270"
										
					conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
					
        			deleteLinkAccessID="portOperation.application.beApplication.delete"
					deleteLink="BEApplicationAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
					
					rootSearchActionName="BEApplicationAction.action"
					rootSearchActionTask="filteredShow"	
					
			/>
    
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>