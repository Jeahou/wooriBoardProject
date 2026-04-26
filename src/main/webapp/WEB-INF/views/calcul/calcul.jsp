<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/commons/common.jsp" %>
<%@ include file="/WEB-INF/views/commons/nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>계산기</title>
</head>
<body>
<div class="container mt-5">
    
   <h2>계산기!</h2>
    
    
    <br>   
    <div id="rDiv" style="width: 100%;"> 
    <input type="text" id="display" value="0" readonly style="width: 100%; text-align: right; padding: 15px; 
                  box-sizing: border-box; border: 1px solid black; border-bottom: 0; display: block;">

    <table style="border-collapse: collapse; width: 100%; text-align: center; table-layout: fixed; border: 1px solid black;">
    <tr>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">7</td>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">8</td>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">9</td>
        <td onclick="handleBtn(this)" data-type="operator" style="padding: 20px; border: 1px solid black; cursor: pointer;">X</td>
    </tr>
    <tr>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">4</td>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">5</td>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">6</td>
        <td onclick="handleBtn(this)" data-type="operator" style="padding: 20px; border: 1px solid black; cursor: pointer;">-</td>
    </tr>
    <tr>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">1</td>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">2</td>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">3</td>
        <td onclick="handleBtn(this)" data-type="operator" style="padding: 20px; border: 1px solid black; cursor: pointer;">+</td>
    </tr>
    <tr>
        <td onclick="handleBtn(this)" data-type="clear" style="padding: 20px; border: 1px solid black; cursor: pointer; color: red;">Del</td>
        <td onclick="handleBtn(this)" data-type="number" style="padding: 20px; border: 1px solid black; cursor: pointer;">0</td>
        <td onclick="handleBtn(this)" data-type="point" style="padding: 20px; border: 1px solid black; cursor: pointer;">.</td>
        <td onclick="handleBtn(this)" data-type="calculate" style="padding: 20px; border: 1px solid black; cursor: pointer;">=</td>
    </tr>
</table>
</div>

<script src="/resources/js/calculJs/calcul.js"></script>
</body>
</html>