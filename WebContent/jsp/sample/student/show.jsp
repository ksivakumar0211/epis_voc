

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
   
    <table width="100%">
    <tr>
    <td align="right">

    <s:form action="StudentAction">
		<s:hidden name="task" value="" />
		<s:hidden name="pk" value="" />
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		
	</s:form>
<!--
         NOTE :TO USE  g:QuickLink tag you must have a FORM in that page 
               and this form must have 2 hidden field  name="task" and name="pk"
               g:QuickLink can be places inside or outside this form.
               you can have any number of g:QuickLink tag in that page against that single FORM
 
-->
	     <g:QuickLink linkAccessId="kkk" text="Click here to add new Student" 
	     task="add" />
 


    </td>
    </tr>
    </table>
	<g:Grid tableLabel="Students:"
			detailLinkAccessID="sample.student.show.detail"
	        fieldNames="student_no,student_name,student_address"
			columnNames="Student No,Student name,Student Address"
			columnLengths="30,30,30"
			hyperLinkdField="student_no" primaryKeys="student_no"
			actionName="StudentAction.action" task="edit" 
			tableHeightInPx="300" 
			alternetText="No Search Criteria Specified Or No Matching Record Found..."
						
			deleteLinkAccessID="sample.student.add.save"
			deleteLink="StudentAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this employee"
			deleteLinkConfirmationMsg="Sure To Delete?"
			deleteLinkConditionColumnName="student_name"
			deleteLinkConditionColumnValue="ram,qqq"
			
			extraHyperLinks="StudentAction.action1,abcd1,Print A,Sure to print 1,sample.student.add.save,Print ABCD||StudentAction.action2,abcd2,Print B,Sure to print 2,sample.student.add.save,Print EFGH"
			extraHyperLinksWidth="5"
			extraHyperLinksColumnConditions="student_name,ram,qqq||student_name,ram,qqq"
			
			
			rootSearchActionName="StudentAction.action"
			rootSearchActionTask="filteredShow"
		
			/>

 <jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
