<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>register</title>
</head>
<body>
<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow">
                <div class="card-header bg-dark text-white">
                    <hr style="margin: 5px 0 !important;">
                    <h1 class="mb-0">게시글 작성</h1>
                </div>
                <div class="card-body p-4">
                    <form action="${path}/board/register" method="post" onsubmit="return validateForm()">
                        
                        <div class="mb-3">
                            <label for="title" class="form-label fw-bold">제목</label>
                            <input type="text" class="form-control" id="title" name="title" 
                                   placeholder="제목을 입력하세요">
                        </div>
                        
                        <hr style="margin: 5px 0 !important;">
                        
                        <div class="mb-3">
                            <label for="author" class="form-label fw-bold">작성자</label>
                            <input type="text" class="form-control" id="author" name="author" 
                                   placeholder="작성자를 입력하세요">
                        </div>

                        <hr style="margin: 5px 0 !important;">
                        
                        <div class="mb-4">
                            <label for="content" class="form-label fw-bold">내용</label>
                            <textarea class="form-control" id="content" name="content" 
                                      rows="10" placeholder="내용을 입력해주세요"></textarea>
                        </div>

                        <hr style="margin: 5px 0 !important;">

                        <div class="d-flex justify-content-between align-items-center mt-4">
                            <button type="submit" class="btn btn-info px-5 shadow-sm fw-bold text-white">
                                <i class="bi bi-check-lg"></i> 작성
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
<script type="text/javascript">
    function validateForm() {
        // 각 입력값 가져오기 (공백 제거 포함)
        var title = document.getElementById("title").value.trim();
        var author = document.getElementById("author").value.trim();
        var content = document.getElementById("content").value.trim();

        if (title == "") {
            alert("제목을 입력해 주세요.");
            document.getElementById("title").focus();
            return false;
        }

        if (author == "") {
            alert("작성자 이름을 입력해 주세요.");
            document.getElementById("author").focus();
            return false;
        }

        if (content == "") {
            alert("내용을 입력해 주세요.");
            document.getElementById("content").focus();
            return false;
        }

        return true;
    }
</script>

</body>
</html>