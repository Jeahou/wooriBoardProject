<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>update</title>
</head>
<body>
<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow">
                <div class="card-header bg-dark text-white">
                <hr style="margin: 5px 0 !important;">
                    <h1 class="mb-0">게시글 수정</h1>
                </div>
                <div class="card-body p-4">
                    <form action="${path}/board/updateBoard" method="post">
                        
                        <input type="hidden" name="boardNumber" value="${read.boardNumber}">
                        
                        <div class="mb-3">
                            <label for="title" class="form-label fw-bold">제목</label>
                            <input type="text" class="form-control" id="title" name="title" 
           					value="${read.title}"
           					placeholder="제목을 입력하세요" required>
                        </div>
						
						<hr style="margin: 5px 0 !important;">
						
                        <div class="mb-3">
                            <label for="writer" class="form-label fw-bold">작성자</label>
                            <input type="text" class="form-control" id="author" name="author" 
                            value="${read.author}"
                            placeholder="제목을 입력하세요" required>
                        </div>

						<hr style="margin: 5px 0 !important;">
						
                        <div class="mb-4">
                            <label for="content" class="form-label fw-bold">내용</label>
                            <textarea class="form-control" id="content" name="content" rows="10" placeholder="제목을 입력하세요" required>${read.content}</textarea>
                        </div>

                        <hr style="margin: 5px 0 !important;">

                        <div class="d-flex justify-content-between align-items-center mt-4">
                            <button type="submit" class="btn btn-info px-5 shadow-sm fw-bold text-white">
        						<i class="bi bi-check-lg"></i> 수정
    						</button>

   							 <a href="${path}/board/boardList" class="btn btn-primary px-4 shadow-sm fw-bold">
       							 목록 <i class="bi bi-list"></i>
   							 </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>