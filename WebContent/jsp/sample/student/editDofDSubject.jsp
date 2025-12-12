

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

<s:form action="StudentDofDSubjectAction" enctype="multipart/form-data" method="POST">

	<s:hidden name="task" value="done" />
	<s:hidden name="pk" value="" />

<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:300px">
	<H2>Class</H2>
	
	<table>

		<tr>
			<td><g:Fieldlabel text="Class" isRequired="true" /></td>
			<td>
				<s:hidden name="bean.class_id" />
				<s:textfield name="bean.class_desc" size="50" readonly="true" cssClass="readOnlyTextBox" /> 
			</td>
         </tr>
         <tr> 
			<td><g:Fieldlabel text="Remark" isRequired="true" /></td>
			<td>
			    <s:textfield name="bean.remark" size="50" readonly="true" cssClass="readOnlyTextBox" />
			</td>

		</tr>
	</table>
	
	
	</div>

	<div class="tabbertab" style="height:300px;" >
	<H2>Subject</H2>
	

	<table>
	
		<tr>
		<td><g:Fieldlabel text="Subject" isRequired="false" /></td>
		<td>
		    <s:hidden name="selectedDetailSubjectBean.class_no" ></s:hidden>
		    <s:hidden name="selectedDetailSubjectBean.student_no"></s:hidden>
		    <s:hidden name="selectedDetailSubjectBean.subject_id"></s:hidden>
		    
		    
			<s:textfield name="selectedDetailSubjectBean.subject_name"  size="10" />
		</td>
		<td align="right">
		 <g:MultiEntryButton task="okClickForSubject" buttonId="abcd" buttonLabel="OK" gridID="subject_grid_id"/>
		</td>
		</tr>
	</table>

<BR>
	
	<g:Grid 
	    gridID="subject_grid_id"
	    tableLabel="Subject"
	    fieldNames="subject_name"
		columnNames="Subject Name"
		columnLengths="50"
		hyperLinkdField="subject_name" primaryKeys="student_no,class_no,subject_id"
		actionName="StudentDofDSubjectAction.action" task="onRowClickForSubject" 
		
        tableHeightInPx="200"
        
		deleteLinkAccessID="xxxxxx"
		deleteLink="StudentDofDSubjectAction.action"
		deleteLinkTask="onGridDeleteClickForSubject"
		deleteLinkToolTip="Click to delete this dependant"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
      
		
	/>

	
	</div>
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="sample.student.add.save" buttonLabel="Done"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
</s:form>
 <jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
