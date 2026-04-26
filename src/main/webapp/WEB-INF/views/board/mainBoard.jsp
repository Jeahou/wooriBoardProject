<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>main</title>
</head>
<div class="container" style="padding-top: 15vh;">
	<h1>${userEmail}</h1>
	<a href="home" class="lead fw-bold">Home</a>
</div>
<div class="container">
	<a href="http://www.wooriict.com">
		<img src="${path}/resources/img/wooriict.png" class="img-fluid w-75" alt="http://www.wooriict.com">
	</a>
</div>
</body>
</html>