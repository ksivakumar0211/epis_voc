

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

    <s:form action="EmployeeAction">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
	</s:form>
<!--
         NOTE :TO USE  g:QuickLink tag you must have a FORM in that page 
               and this form must have 2 hidden field  name="task" and name="pk"
               g:QuickLink can be places inside or outside this form.
               you can have any number of g:QuickLink tag in that page against that single FORM
 
-->
	     <g:QuickLink linkAccessId="kkk" text="Click here to add new Employee" 
	     task="add" />
 


    </td>
    </tr>
    </table>
	<g:Grid tableLabel="Employees:"
			detailLinkAccessID="sample.employee.show.detail"
	        fieldNames="emp_id,name,gender_desc,dept_name,created_on"
			columnNames="Emp ID,Name,Gender,Department,Created On"
			columnLengths="10,30,6,10,20"
			hyperLinkdField="emp_id" primaryKeys="emp_id,name"
			actionName="EmployeeAction.action" task="edit" 
			tableHeightInPx="300" 
			searchPageResultName="show"
			
			miscLinkAccessID="sample.employee.show.misc"
			miscLink="EmployeeAction.action"
			miscLinkTask="viewCertificate"
			miscLinkToolTip="View Certificate"
			
			childLinkAccessID="sample.employee.show.child"
			childLink="EmployeeAction.action"
			childLinkTask="addDependent"
			childLinkToolTip="Click to add new Dependent of the employee"
			childLinkConditionColumnName="gender_desc"
			childLinkConditionColumnValue="Male"
						
			deleteLinkAccessID="sample.employee.show.delete"
			deleteLink="EmployeeAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this employee"
			deleteLinkConditionColumnName="dept_name"
			deleteLinkConditionColumnValue="HR"
			deleteLinkConfirmationMsg="Sure To Delete?"
			
		
			conditionalFormatting="gender_desc:SEE,Male,YELLOW,RED@SEE,Female,,GREEN$id:SCC,5,,Red@SCC,4,,green$address:SCC,kolkata,,Red@SCC,mumbai,,Blue$dept_name:NLE,2,,RED@NEE,3,yellow,blue@NGE,4&&NLE%5,#4E387E,RED"
			
			
			/>
 <jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
