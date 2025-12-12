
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
		
			    <s:form action="SurveyDamageAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.surveyDamage.add" text="Click here to Add new Cargo Summery Report For Damage Cargo" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Survey Damage :"
			detailLinkAccessID="portOperation.transaction.surveyDamage.show.grid.hyperlink"
	        fieldNames="dam_dt_s,ia_ea_no,item_no,igm_no,igm_date_s,line_no,sub_line_no,sb_no,sb_date_s"
			columnNames="Damage Date,IA EA Number,Item Number,IGM Number,IGM Date,Line Number,Sub Line Number,SB NUmber,SB Date"
			columnLengths="10,10,10,10,10,10,10,10,10"
			hyperLinkdField="dam_dt_s" primaryKeys="dam_surv_id"
			actionName="SurveyDamageAction.action" task="edit" 
			tableHeightInPx="280"			
							
			rootSearchActionName="SurveyDamageAction.action"
			rootSearchActionTask="filteredShow"	
			
			deleteLinkAccessID="portOperation.transaction.surveyDamage.show.delete"
			deleteLink="SurveyDamageAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Survey Damage"
			deleteLinkConfirmationMsg="Are you sure to Delete this Survey Damage?"
			
			/>						
			<!-- 		
			
			conditionalFormatting="status_flag:SEE,Draft,,Orange@SEE,Submit,,Blue"
			
			
			
							
			searchPageResultName="show"
			 -->
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
