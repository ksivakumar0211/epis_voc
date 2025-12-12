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
        
	<g:Grid tableLabel="Employee Daily Attendance Records :"
			detailLinkAccessID="chlp.transaction.dailyattendance.show.grid.hyperlink"
	        fieldNames="attendance_date_s,roll_no,designation_name,shift_name,reporting_time_s,isHolidayDesc"
			columnNames="Attendance Date,Roll Number,Designation,Shift,Reporting Time,Holiday"
			columnLengths="18,18,18,10,10,5"
			hyperLinkdField="" primaryKeys=""
			actionName="CHLPDailyAttendanceAction.action" task="edit"
			tableHeightInPx="300" 						
			rootSearchActionName="CHLPDailyAttendanceAction.action"
			rootSearchActionTask="filteredShow" 
			conditionalFormatting="isHolidayDesc:SEE,Yes,,Green@SEE,No,,Red"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
