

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

<s:form action="StudentAction" enctype="multipart/form-data" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />

<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >

	<div class="tabbertab" style="height:220px">
	<H2>Student</H2>
	
	<table>
		<tr>
			<td><g:Fieldlabel text="Student name" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.student_name" /> 
				<s:textfield name="bean.student_name" size="50" /> 
			</td>
         </tr>
         <tr> 
			<td><g:Fieldlabel text="Student Address" isRequired="true" /></td>
			<td>
			    <s:fielderror><s:param>bean.student_address</s:param></s:fielderror> 
			    <s:textfield name="bean.student_address" size="50" />
			</td>

		</tr>
	</table>
	
	
	</div>

	<div class="tabbertab" style="height:220px;" >
	<H2>Class</H2>
	

	<table>
	
		<tr>
		<td><g:Fieldlabel text="Class" isRequired="false" /></td>
		<td>
			<s:textfield name="selectedDetailClassBean.class_desc"  size="10" />
		</td>
		<td><g:Fieldlabel text="Remark" isRequired="false" /></td>
		<td>
			<s:textfield name="selectedDetailClassBean.remark"  size="20" />
		</td>
		<td align="right">
		 <g:MultiEntryButton task="okClickForDependentOnAddPage" buttonId="dep" buttonLabel="OK" gridID="class_grid_id"/>
		</td>
		</tr>
	</table>

<BR>
	
	<g:Grid 
	    gridID="class_grid_id"
	    tableLabel="Dependant List"
	    fieldNames="class_desc,remark"
		columnNames="Class,Remark"
		columnLengths="20,50"
		hyperLinkdField="class_desc" primaryKeys="student_id,class_id"
		actionName="StudentAction.action" task="onGridClickForDependent" 
		
        tableHeightInPx="140"
        
        childLink="StudentDofDSubjectAction.action"
        childLinkAccessID="sample.student.show.delete"
        childLinkTask="openDofD"
        childLinkToolTip="click here to add D of D"
        
		deleteLinkAccessID="sample.student.show.delete"
		deleteLink="StudentAction.action"
		deleteLinkTask="onGridDeleteClickForDependent"
		deleteLinkToolTip="Click to delete this dependant"
		deleteLinkConfirmationMsg="Sure To Delete?"
      
		
	/>

	
	</div>
	
	<div class="tabbertab" style="height:220px;" >
	<H2>Extra</H2>
	
	<table width="100%">
	 <tr>
		<td align="right">
			<g:MultiLookup
				lookupID="lookup_dep"
	         	fieldNames="name,gender"
			  	columnNames="Name,Gender"
		      	actionName="StudentAction.action" task="onMultiLookupClickForDependent" 
		      	lookupTitle="Dependant"
		      	height="200"
		      	width="300"
		      	buttonLabel="Multi Lookup"
		      	primaryKeys="name"
		      />
		    	          
			<g:QuickLink text="Back to Employee Show" 
		                 task="show" />	          
		</td>
	</tr>
	</table>
	</div>

	
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="sample.student.add.save" buttonLabel="Save"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
</s:form>
 <jsp:include page="/jsp/common/footer.jsp"  />	
</body>

<script>

function toChkIfGridEntryExist(){
   var isGridEntryFound = 
     <%= controller.util.ControllerUtil.multiEntryIsGridEntryFound(request,new String[]{"class_grid_id"}) %>
   alert("isGridEntryFound="+isGridEntryFound);
}

</script>
</html>
