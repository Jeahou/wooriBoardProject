/**
 * 
 */

function openSignupModal() {
    // 1. 클릭된 링크에서 포커스를 강제로 제거 (경고 해결의 핵심!)
    if (document.activeElement) {
        document.activeElement.blur();
    }

    // 2. 로그인 모달을 닫음
    $('#loginModal').modal('hide');

    // 3. 로그인 모달이 '완전히' 닫힌 직후(이벤트)에 회원가입 모달 열기
    // .one()을 사용하면 딱 한 번만 실행되고 이벤트가 해제됩니다.
    $('#loginModal').one('hidden.bs.modal', function () {
        $('#signupModal').modal('show');
    });
}

// 비밀번호 일치 실시간 검사
document.querySelector('#signupPwConfirm').addEventListener('keyup', function() {
    const p1 = document.querySelector('#signupPw').value;
    const p2 = this.value;
    const feedback = document.querySelector('#pwMsg');

    if (p1 === p2) {
        feedback.innerText = "비밀번호가 일치합니다.";
        feedback.className = "form-text text-success text-end";
    } else {
        feedback.innerText = "비밀번호가 일치하지 않습니다.";
        feedback.className = "form-text text-danger text-end";
    }
});


// 2. 이메일 중복 확인 (AJAX)
let isEmailChecked = false; // 중복 확인 통과 여부

async function checkEmailDuplicate() {
    const email = document.querySelector('#signupEmail').value;
    if(!email) return alert("이메일을 입력하세요.");
    
    const response = await fetch("/api/auth/check-email?email=" + email);
    const isDuplicate = await response.json();
    
    const msg = document.querySelector('#emailMsg'); 
    
    if (msg) {
        if (isDuplicate) {
            msg.innerText = "이미 사용 중인 이메일입니다.";
            msg.style.color = "red";
            isEmailChecked = false;
        } else {
            msg.innerText = "사용 가능한 이메일입니다.";
            msg.style.color = "green";
            isEmailChecked = true;
            
            // [수정] 버튼 ID도 'btnSignupSubmit'으로 변경!
            const btn = document.querySelector('#btnSignupSubmit');
            if (btn) btn.disabled = false; 
        }
    }
}

// 3. 회원가입 제출
document.querySelector('#signupForm').addEventListener('submit', async function(e) {
    e.preventDefault();
    
    if(!isEmailChecked) return alert("이메일 중복 확인을 해주세요.");
    
    // FormData를 활용해 데이터 수집
    const formData = new FormData(this);
    const data = Object.fromEntries(formData.entries());

    const response = await fetch("/api/auth/registerLocal", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });

    if (response.ok) {
        alert("가입을 축하합니다! 로그인해 주세요.");
        document.querySelector('#signupEmail').value = "";
        document.querySelector('#signupPw').value = "";
        document.querySelector('#signupPwConfirm').value = "";
        document.querySelector('#signupName').value = "";
        document.querySelector('#emailMsg').innerText = "";
        document.querySelector('#pwMsg').innerText = "";
        $('#signupModal').modal('hide'); // 모달 닫기
        $('#loginModal').modal('show');  // 로그인 모달로 바로 보내기
    } else {
        alert("가입 실패: " + await response.text());
    }
});