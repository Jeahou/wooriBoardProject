/**
 * 
 */

document.addEventListener('DOMContentLoaded', () => {
	
	const makeBoxInput = document.querySelector('#makeBoxInput');
	const btnBox = document.querySelector('#btnBox');
	const resultDiv = document.querySelector('#rDiv');
	
	btnBox.addEventListener('click', () => {
		
		const val = makeBoxInput.value;
		
		
		//자바스크립트에서는 ===을 쓰는것이 안정적
		if (val === "" || val === null) {
	        alert("숫자를 입력해주세요!"); // 경고창 띄우기
	        input.focus(); // 입력창으로 커서 이동 (사용자 편의성)
	        return; 
	    }
		
		//열은 4개로 고정
		const cols = 4;
		
		// val % 4 나온 숫자 + 1 만큼 세로, 생성 자바스크립트는 내림을 해줘야함 - X 
		// 4의 정수가 나오면 오히려 +1이 되어 쓸데없는 열하나더 생성 올림으로 변경
		const rows = Math.ceil(val / 4);
		
		let html = `<table border="1" style="border-collapse: collapse; width: 70%; text-align: center;">`;
	    
	    let currentNum = 1; // 채워질 숫자 카운트

	    for (let r = 0; r < rows; r++) {
	        html += "<tr>";
	        for (let c = 0; c < cols; c++) {
	            if (currentNum <= val) {
	                html += `<td style="width: 25%; padding: 15px;"> ${currentNum} </td>`;
	            } else {
	                html += `<td style="width: 25%; padding: 15px;"> X </td>`;
	            }
	            currentNum++;
	        }
	        html += "</tr>";
	    }
	    html += "</table>";
	    
	    resultDiv.innerHTML = html;
		
	})
	
});