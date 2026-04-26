<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>boardlist</title>
</head>
<div class="container mt-5">
    <div class="row mb-4">
        <div class="col">
            <h2 class="fw-bold"><i class="bi bi-list-ul"></i>게시판</h2>
        </div>
    </div>

    <div class="card shadow-sm">
        <div class="card-body p-0">
            <table class="table table-hover mb-0">
                <thead class="table-light">
                    <tr class="text-center">
                        <th style="width: 10%">번호</th>
                        <th style="width: 50%">제목</th>
                        <th style="width: 16%">작성자</th>
                        <th style="width: 24%">작성일</th>
                    </tr>
                </thead>
                <tbody>
                    <%-- 컨트롤러에서 보낸 'list'가 비어있지 않을 때 --%>
                    <c:choose>
                        <c:when test="${not empty list}">
                            <c:forEach var="board" items="${list}">
                                <tr class="text-start">
                                    <td>${board.boardNumber}</td>
                                    <td class="text-start">
                                        <a href="${path}/board/viewBoard?boardNumber=${board.boardNumber}" class="text-decoration-none text-dark">
                                            <c:out value="${board.title}" />
                                        </a>
                                    </td>
                                    <td>${board.author}</td>
                                    <td>${board.regdate}</td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="5" class="text-center py-5 text-muted">등록된 게시글이 없습니다.</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>
    </div>

    <div class="d-flex justify-content-end mt-4">
        <a href="${path}/board/register" class="btn btn-success shadow-sm">
            <i class="bi bi-pencil-fill"></i> 글쓰기
        </a>
    </div>
</div>
</body>
</html>