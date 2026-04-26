/**
 * 
 */

document.addEventListener("DOMContentLoaded", function() {
    // 1. URL에서 토큰 추출
    const urlParams = new URLSearchParams(window.location.search);
    const token = urlParams.get('token');

    if (token) {
        localStorage.setItem("accessToken", token);
        //이거 없으면 http://localhost:8080/?token=eyJhbGciOiJIUzI1Ni...식으로 주소창에 남게됨
        //window.location.origin -> localhost:8080 / window.location.pathname -> /board/home
        const cleanUrl = window.location.origin + window.location.pathname;
        //replaceState 페이지가 새로고침 되지 않은채로 브라우저 상단의 주소창 텍스트만 바뀜 뒤로가기 눌러도 토큰 url로 가지 않음
        window.history.replaceState({}, document.title, cleanUrl);
    }

    // 2. 로그인 상태 체크
    checkLoginStatus();
});

// 로그인 상태 체크 및 UI 변경
async function checkLoginStatus() {
	    const accessToken = localStorage.getItem("accessToken");
	    const authGuest = document.getElementById("auth-guest");
	    const authUser = document.getElementById("auth-user");
	    
	    // [추가] 토큰이 없으면 아예 fetch를 하지 않고 바로 Guest UI를 보여주고 종료!
	    if (!accessToken || accessToken === "null") {
	        console.log("로그인 정보 없음: GUEST 모드로 표시");
	        showGuestUI(authGuest, authUser);
	        return; // 여기서 함수 종료! 서버에 안 물어봄.
	    }
    
    	 // 로그인 상태라면 정보를 가져옴
    	const userData = await fetchUserInfo(accessToken);
        
        if (userData) {
            authGuest.style.display = "none";
            authUser.style.display = "flex";
            document.getElementById("user-name-display").innerText = userData.email.split('@')[0];
        } else {
            // 토큰이 유효하지 않은 경우 처리
            showGuestUI(authGuest, authUser);
        }
}

// 유저 정보 요청 (fetch 사용)
async function fetchUserInfo(token) {
    try {
        // 현재 JSP 환경이므로 contextPath가 있다면 앞에 붙여주는 것이 안전합니다.
        // 예: "/c/api/user/info" 
        const response = await fetch("/api/user/info", {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token,
                "Content-Type": "application/json"
            }
        });

        if (!response.ok) throw new Error("인증 실패");
        
        const userData = await response.json(); 
        console.log("실제 받은 유저 데이터:", userData); // 데이터가 찍히는지 확인
        return userData;
    } catch (error) {
        console.error("유저 정보를 가져오는데 실패했습니다:", error);
        return null;
    }
}

function showGuestUI(guestEl, userEl) {
    guestEl.style.display = "block";
    userEl.style.display = "none";
}

// 로그아웃 처리
function handleLogout() {
    if(confirm("로그아웃 하시겠습니까?")) {
        localStorage.removeItem("accessToken");
        location.href = window.location.origin + "/logout";
    }
}


//회원가입
document.querySelector('#loginForm').addEventListener("submit", async function(e){
	e.preventDefault();
	
	const email = this.userId.value;
	const password = this.userPw.value;
	
	if (!email || !password) {
        alert("아이디와 비밀번호를 모두 입력해주세요!");
        return;
    }
	
	try {
        const response = await fetch("/api/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json"},
            body: JSON.stringify({ email, password })
        });
        
        if(response.ok){
            const data = await response.json();
            localStorage.setItem("accessToken", data.accessToken);
            alert("로그인 성공!");
            location.href = "/board/home";
        } else {
            // 2. [개선] 서버가 보내준 에러 메시지 띄우기
            // 401 에러 등이 났을 때 서버의 대답(예: "존재하지 않는 계정입니다")을 읽어옵니다.
            const errorMsg = await response.text(); 
            alert(errorMsg || "아이디 또는 비밀번호를 확인해주세요.");
        }
    } catch (error) {
        console.error("네트워크 에러:", error);
        alert("서버와 통신 중 오류가 발생했습니다.");
    }
	
})


//email중복 체크 
async function checkEmailDuplicate() {
    const email = document.querySelector('#email').value;
    const response = await fetch(`/api/auth/check-email?email=${email}`);
    const isDuplicate = await response.json();

    if (isDuplicate) {
        alert("이미 사용 중인 이메일입니다.");
        // 가입 버튼 비활성화 등의 처리
    } else {
        alert("사용 가능한 이메일입니다.");
    }
}


