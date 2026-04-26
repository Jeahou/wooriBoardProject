<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>boardListAjax</title>
</head>
<body>
<div class="container mt-5">
    <h2 class="fw-bold mb-4"><i class="bi bi-list-ul"></i> 게시판</h2>
    
    <div class="card shadow-sm">
        <div class="card-body p-0">
            <table class="table table-hover mb-0">
                <thead class="table-light">
                    <tr class="text-start">
                    	<th style="width: 10%"><input type="checkbox" id="checkAll" class="form-check-input">전체선택</th>
                        <th style="width: 10%">번호</th>
                        <th style="width: 40%">제목</th>
                        <th style="width: 20%">작성자</th>
                        <th style="width: 20%">작성일</th>
                    </tr>
                    
                    <tr class="align-middle bg-white" style="border-bottom: 2px solid #eee;">
            			<th colspan="4" class="text-end pe-3">
                				<button id="btnDeleteSelected" class="btn btn-danger btn-sm">
                    			<i class="bi bi-trash"></i> 선택 삭제
                				</button>
            			</th>
        			</tr>
                </thead>
                <tbody id="boardListBody">
                    <tr>
                        <td colspan="5" class="text-center py-5">데이터를 불러오는 중입니다...</td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
     <div class="d-flex justify-content-end mt-4" id="registerContent" style="display: none;">
    	<a href="javascript:void(0);" id="btnWriteForm" class="btn btn-success shadow-sm">
        	<i class="bi bi-pencil-fill"></i> 글쓰기
    	</a>
	 </div>
    <div id="boardContent" class="mt-5">
    
    </div>
</div>

<script type="text/javascript">
    // 외부 JS 파일은 JSP의 ${path}를 인식 못하므로 여기서 변수로 넘겨줍니다.
    var contextPath = "${pageContext.request.contextPath}";
</script>

<script src="/resources/js/boardListFetch.js"></script>
<script src="/resources/js/viewBoardFetch.js"></script>
<script src="/resources/js/registerBoardFetch.js"></script>



</body>
</html>