<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<div class="container mt-5">
    
   <h2>TEST2-구구단</h2>
    
    <div class="d-flex align-items-center gap-2">
    	<select id="danSelect" class="form-select form-select-lg" style="width: auto;">
            <option value="">선택</option>
            <option value="1">1단</option>
            <option value="2">2단</option>
            <option value="3">3단</option>
            <option value="4">4단</option>
            <option value="5">5단</option>
            <option value="6">6단</option>
            <option value="7">7단</option>
            <option value="8">8단</option>
            <option value="9">9단</option>
        </select>
        <button id="btnCalc">계산</button>
    </div>
    <div id="resultDiv">
        결과가 여기에 표시됩니다.
    </div>
</div>

<div class="container mt-5">
    
   <h2>TEST4-색상변경</h2>
    <div id="colorResultDiv">
        <div id="box1" class="col-3 p-4 border">첫번째</div>
        <div id="box2" class="col-3 p-4 border">두번째</div>
        <div id="box3" class="col-3 p-4 border">세번째</div>
        <div id="box4" class="col-3 p-4 border">네번째</div>
    </div>
    <div class="d-flex align-items-center gap-2">
    	<select id="focusSelect" class="form-select form-select-lg" style="width: auto;">
            <option value="">선택</option>
            <option value="0">전체</option>
            <option value="box1">첫번째</option>
            <option value="box2">두번째</option>
            <option value="box3">세번째</option>
            <option value="box4">네번째</option>
        </select>
        <select id="colorSelect" class="form-select form-select-lg" style="width: auto;">
            <option value="">선택</option>
            <option value="red">빨강</option>
            <option value="blue">파랑</option>
            <option value="yellow">노랑</option>
            <option value="green">초록</option>
        </select>
        <button id="btn">변경</button>
    </div>
</div>

<div class="container mt-5">
    
   <h2>TEST6</h2>
    
    <div style="display: flex; align-items: center; gap: 10px;">
        <input type="number" id="makeBoxInput" style="width: 100px; height: 30px;">
        <button id="btnBox" style="height: 30px; padding: 0 15px;">계산</button>
    </div>
    <br>   
    <div id="rDiv">
        
   	</div>
</div>

<script src="/resources/js/testJs/timesTable.js"></script>
<script src="/resources/js/testJs/colorTable.js"></script>
<script src="/resources/js/testJs/makeBox.js"></script>
</body>
</html>