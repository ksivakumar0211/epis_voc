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
	<s:form action="ContainerDemandNoteAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="rollback" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<table>
		
		<tr>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		     <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		     <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		     <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		     <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		     <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		     <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		    <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
		     <td>
		    	&nbsp;&nbsp;&nbsp;
		    </td>
			<td>
				<div align="center" style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:100%;height:55px;background-color: #F5FBFB;'>
				<table >
						<tr>
								<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								</td>
								<td>
								  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								</td>
								<td width="120"><g:Fieldlabel text="Enter the period :" isRequired="true"/>
								</td>
								<td width="350">
								<s:fielderror fieldName="bean.period" />
								<s:textfield  onMouseover="showTextToolTip('Please enter a valid 7 digits fortnight (format: yyyymm(1 or 2)', 200)" onMouseout="hideTextToolTip()" name="bean.period" size="15" maxlength="7" />
				
						</tr>
				</table>
				</div>
			</td>
		</tr>
		</table>
		<table width="100%">
			<tr>
				<td  width="100%" align="center">
				<g:SubmitButton classStyle="button_example"	buttonId="containerOperations.transaction.ContainerDemandNote.rollback" buttonLabel="RollBack" />
				<!-- tabindex="11" -->
				</td>
		</tr>

		</table>
		
	</s:form>

		
	
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>