<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>캘린더</title>
</head>
<body>
<div id="calendar-container">
	
</div>
<div class="modal fade" id="scheduleModal" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
      	<button type="button" class="close" data-dismiss="modal" aria-label="Close" style="font-size: 30px;">&times;
      	</button>
    	<h3 class="modal-title" style="display: inline-block;">스케줄 입력</h3>
        <h5 class="modal-title" id="modalDateTitle"></h5>
      </div>
      
      <div class="modal-body">
        <form id="scheduleForm">
          <input type="hidden" id="selectedDate">
          
          <div class="mb-3">
            <table class="table table-sm table-hover" style="width: 100%; table-layout: fixed;">
        		<thead class="thead-light"> <tr>
                	<th style="width: 20%">시간</th>
                	<th style="width: 50%">내용</th>
                	<th style="width: 15%" class="text-center">중요</th>
                	<th style="width: 15%" class="text-center">삭제</th>
            	</tr>
        	</thead>
        		<tbody id="existingSchedules">
            	
        		</tbody>
    		</table>
          </div>
          
          <br>
          <div class="mb-3">
            <label class="form-label">시간</label>
            <div class="row">
        		<div class="col-xs-4">
            		<input type="time" id="startTime" class="form-control" >
        		</div>
    		</div>
          </div>
          
          <br>
          <div class="mb-3">
            <label class="form-label">내용</label>
            <textarea id="scheduleContent" class="form-control" rows="3"></textarea>
            	<label style="font-weight: normal;"> 
            		<input type="checkbox" id="importantCheck" value="Y"> 
            		<span>중요 스케줄(체크 시 <b style="color:red;">*</b> 표시 됩니다.)</span>
        		</label>
          </div>
        </form>
      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-secondary" data-dismiss="modal">취소</button>
        <button type="button" class="btn btn-primary" onclick="saveSchedule()">저장</button>
      </div>
    </div>
  </div>
</div>

<script type="text/javascript">
    // 외부 JS 파일은 JSP의 ${path}를 인식 못하므로 여기서 변수로 넘겨줍니다.
    var contextPath = "${pageContext.request.contextPath}";
</script>

<script src="/resources/js/calendarJs/calendar.js"></script>    
</body>
</html>