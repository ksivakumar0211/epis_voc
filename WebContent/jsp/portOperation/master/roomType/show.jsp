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
			
				    <s:form action="RoomTypeAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="portOperation.master.roomType.add" text="Click here to add new Room Type" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Room Type:"
				detailLinkAccessID="portOperation.master.roomType.show.grid.hyperlink"
		        fieldNames="room_id_code,room_desc,room_no,room_rate_code,room_rate,room_rate_desc"
				columnNames="Room ID Code,Room Description,Room No.,Rate Code,Rate,Rate Code Desc"
				columnLengths="15,20,15,15,15,20"
				hyperLinkdField="room_id_code" primaryKeys="room_id_code"
				actionName="RoomTypeAction.action" task="edit" 
				tableHeightInPx="300" 		
				searchPageResultName="show" 
				
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
