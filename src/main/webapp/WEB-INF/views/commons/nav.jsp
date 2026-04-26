<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<ul class="nav nav-tabs">
	<li role="presentation" class="home"><a href="home">Home</a></li>
	<li role="presentation" class="dropdown board">
	<a class="dropdown-toggle" data-toggle="dropdown" href="#" role="button" aria-expanded="false"> 게시판<span class="caret"></span></a>
		<ul class="dropdown-menu" role="menu">
			<li><a href="boardList">게시판 목록</a></li>
			<li><a href="boardAjax">게시판 목록 Ajax</a></li>
		</ul></li>
	<li role="presentation" class="test"><a href="test">test</a></li>
	<li role="presentation" class="calcul"><a href="calcul">계산기</a></li>
	<li role="presentation" class="calendar"><a href="calendar">캘린더</a></li>
	
	<li class="pull-right" style="margin-left: auto; display: flex; align-items: center;">
	    <div id="auth-guest" style="display: none;">
	        <a href="#" class="btn btn-link" data-toggle="modal" data-target="#loginModal">로그인</a>
	    </div>
	    
	    <div id="auth-user" style="display: none; align-items: center;">
	        <span style="padding: 10px;">
	            <strong id="user-name-display"></strong>님 환영합니다!
	        </span>
	        <a href="javascript:void(0);" onclick="handleLogout()" class="btn btn-link">로그아웃</a>
	    </div>
	</li>
	
	<!-- 세션 방식 썻을때 jsp  -->
	<%-- <li class="pull-right" style="margin-left: auto; display: flex; align-items: center;">
    	<c:choose>
        	<c:when test="${empty sessionScope.loginUser}">
            	<a href="#" class="btn btn-link" data-toggle="modal" data-target="#loginModal">로그인</a>
        	</c:when>
        	<c:otherwise>
            	<span style="padding: 10px;">
                	<strong>${loginUser.name}</strong>님 환영합니다!
            	</span>
            	<a href="${pageContext.request.contextPath}/logout" class="btn btn-link">로그아웃</a>
        	</c:otherwise>
    	</c:choose>
	</li> --%>

	<div class="modal fade" id="loginModal" tabindex="-1" aria-hidden="true">
	    <div class="modal-dialog modal-dialog-centered" style="max-width: 400px;">
	        <div class="modal-content rounded-0 border-0 shadow-lg">
	            
	            <div class="text-right p-3" style="position: absolute; right: 0; top: 0; z-index: 10;">
	                <button type="button" class="close" data-dismiss="modal" aria-label="Close" style="outline: none;">
	                    <span aria-hidden="true">&times;</span>
	                </button>
	            </div>
	
	            <div class="modal-body p-5 text-center"> <div class="mt-2 mb-5">
	                    <h2 class="font-weight-bold" style="letter-spacing: -2px; font-family: 'Helvetica', sans-serif;">LOGIN</h2>
	                </div>
	
	                <form id="loginForm" action="${pageContext.request.contextPath}/loginProcess" method="POST" class="text-left">
	                    <div class="form-group mb-2">
	                        <input type="text" name="userId" class="form-control rounded-0 border-secondary" placeholder="아이디" style="height: 50px;">
	                    </div>
	                    <div class="form-group mb-3">
	                        <input type="password" name="userPw" class="form-control rounded-0 border-secondary" placeholder="비밀번호" style="height: 50px;">
	                    </div>
	                    <button type="submit" class="btn btn-dark btn-block rounded-0 font-weight-bold" style="height: 55px; font-size: 16px;">로그인</button>
	                </form>
	
	                <div class="d-flex justify-content-center align-items-center small mt-4" style="color: #aaa; font-size: 12px;">
					    <a href="#" class="text-muted mx-2">아이디 찾기</a>
					    <span style="font-size: 8px;">|</span>
					    <a href="#" class="text-muted mx-2">비밀번호 찾기</a>
					    <span style="font-size: 8px;">|</span>
					    <a href="javascript:void(0)" onclick="openSignupModal()" class="text-dark font-weight-bold mx-2">회원가입</a>
					</div>
	
	                <div class="d-flex align-items-center my-5">
	                    <div class="flex-grow-1" style="height: 1px; background-color: #eee;"></div>
	                    <span class="mx-3 small text-muted font-weight-bold" style="font-size: 11px; letter-spacing: 1px;">SNS LOGIN</span>
	                    <div class="flex-grow-1" style="height: 1px; background-color: #eee;"></div>
	                </div>
	
	                <div class="social-group w-100">
	                    <a href="${pageContext.request.contextPath}/oauth2/authorization/google"" 
	                       class="btn btn-outline-secondary btn-block rounded-0 mb-2 d-flex align-items-center justify-content-center" 
	                       style="height: 50px; border-color: #e5e5e5; text-decoration: none;">
	                        <img src="https://developers.google.com/identity/images/g-logo.png" width="16px" class="mr-2">
	                        <span class="text-dark font-weight-bold" style="font-size: 14px;">구글 로그인</span>
	                    </a>
	                    
	                    <a href="${pageContext.request.contextPath}/auth/naver/login" 
	                       class="btn btn-block rounded-0 mb-2 d-flex align-items-center justify-content-center" 
	                       style="height: 50px; background-color: #03C75A; color: white; border: none; text-decoration: none;">
	                        <span class="font-weight-bold" style="font-size: 14px;">네이버 로그인</span>
	                    </a>
	                    
	                    <a href="${pageContext.request.contextPath}/oauth2/authorization/kakao" 
	                       class="btn btn-block rounded-0 d-flex align-items-center justify-content-center" 
	                       style="height: 50px; background-color: #FEE500; color: #191919; border: none; text-decoration: none;">
	                        <img src="${path}/resources/img/kakao_login_medium_narrow.png" width="18px" class="mr-2">
	                        <span class="font-weight-bold" style="font-size: 14px;">카카오 로그인</span>
	                    </a>
	                </div>
	            </div>
	        </div>
	    </div>
	</div>
	<!--회원가입 모달  -->
	<div class="modal fade" id="signupModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel">
	  <div class="modal-dialog" role="document">
	    <div class="modal-content">
	      <div class="modal-header">
	        <button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	        <h4 class="modal-title" id="myModalLabel">회원가입</h4>
	      </div>
	      <div class="modal-body">
	        <form id="signupForm">
	            <div class="form-group">
	                <label>이메일</label>
	                <div class="input-group">
	                    <input type="email" name="email" id="signupEmail" class="form-control" placeholder="이메일을 입력하세요">
	                    <span class="input-group-btn">
	                        <button class="btn btn-default" type="button" onclick="checkEmailDuplicate()">중복확인</button>
	                    </span>
	                </div>
	                <p id="emailMsg" class="help-block"></p>
	            </div>
	            <div class="form-group">
	                <label>비밀번호</label>
	                <input type="password" name="password" id="signupPw" class="form-control">
	            </div>
	            <div class="form-group">
	                <label>비밀번호 확인</label>
	                <input type="password" id="signupPwConfirm" class="form-control">
	                <p id="pwMsg" class="help-block"></p>
	            </div>
	            <div class="form-group">
	                <label>이름</label>
	                <input type="text" name="name" id="signupName" class="form-control">
	            </div>
	            <button type="submit" id="btnSignupSubmit" class="btn btn-primary btn-block" disabled>가입하기</button>
	        </form>
	      </div>
	    </div>
	  </div>
	</div>
	
</ul>
<script>
$(document).ready(function() {
	console.log("[네비게이션바] 적용 jsp");
	//주소창 자르기
	var loc = location.pathname.split("/")[2];
	console.log("loc => "+loc);
	// 해당 페이지에 맞는 네비게이션바 강조 옵션 적용
	if(loc.indexOf("board") > -1){
		$(".board").addClass("active");
	}else if(loc.indexOf("home") > -1){
		$(".home").addClass("active");
	}else if(loc.indexOf("test") > -1){
		$(".test").addClass("active");
	}else if(loc.indexOf("calcul") > -1){
		$(".calcul").addClass("active");
	}else if(loc.indexOf("calendar") > -1){
		$(".calendar").addClass("active");
	}
});
</script>
<script src="/resources/js/login.js"></script>
<script src="/resources/js/signUp.js"></script>