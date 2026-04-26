<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>viewBoard</title>
</head>
<body>
<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-10">
            <div class="card shadow-lg border-0">
                <div class="card-header bg-dark text-white p-3">
                    <h2 class="mb-0 text-start">게시글 상세</h2>
                </div>

                <div class="card-body p-5">
                   <div class="mb-3">
    					<h4 style="display: inline-block; margin-right: 15px;">번호</h4>
    					<h4 style="display: inline-block;">${read.boardNumber}</h4>
					</div>
					
					<div class="mb-3">
    					<h4 style="display: inline-block; margin-right: 15px;">제목</h4>
    					<h4 style="display: inline-block;">${read.title}</h4>
					</div>
					
					<div class="mb-3">
    					<h4 style="display: inline-block; margin-right: 15px;">작성자</h4>
    					<h4 style="display: inline-block;">${read.author}</h4>
					</div>

                    <hr class="my-4">

                    <div class="mb-5">
                        <h4>내용</h4>
                        <div class="p-4 border rounded bg-light" style= font-size: 1.2rem; white-space: pre-wrap;">
                            ${read.content}
                        </div>
                    </div>
                    
                    <hr class="my-4">

                    <div class="d-flex justify-content-center gap-3 pt-4 border-top">
                        <a href="${path}/board/updateBoard?boardNumber=${read.boardNumber}" 
                           class="btn btn-info text-white px-5 py-2 fw-bold shadow-sm">수정</a>

                        <button type="button" onclick="fn_delete()" 
                                class="btn btn-danger px-5 py-2 fw-bold shadow-sm">삭제</button>

                        <a href="${path}/board/boardList" 
                           class="btn btn-primary px-5 py-2 fw-bold shadow-sm">목록</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    function fn_delete() {
        // confirm은 확인(true), 취소(false)를 반환합니다.
        if (confirm("정말로 이 게시글을 삭제하시겠습니까?\n삭제 후에는 복구할 수 없습니다.")) {

            // 보내는 방식이 get이라서 가짜 폼을 만들어서 post 실행
        	var form = document.createElement("form");
            form.setAttribute("method", "post");
            form.setAttribute("action", "${path}/board/fakeDeleteBoard");

            var hiddenField = document.createElement("input");
            hiddenField.setAttribute("type", "hidden");
            hiddenField.setAttribute("name", "boardNumber");
            hiddenField.setAttribute("value", "${read.boardNumber}");
            form.appendChild(hiddenField);

            document.body.appendChild(form);
            form.submit(); 
        } else {
            // 취소를 눌렀을 때
            return false;
        }
    }
</script>
</body>
</html>
