/**
 * 
 */

let currentYear = new Date().getFullYear();
let currentMonth = new Date().getMonth();
let globalScheduleList = [];

document.addEventListener('DOMContentLoaded', () => {
	
	renderCalendar(currentYear, currentMonth);
	
});


//화면에 달력을 표시 해주는 함수 
async function renderCalendar(year, month){
	
	const resultDiv = document.querySelector('#calendar-container');
	
	try{
		const response = await fetch(`${contextPath}/schedule/api/register?year=${year}&month=${month + 1}`);
		if(response.ok){
			globalScheduleList = await response.json();
			console.log(currentMonth);
		}
	} catch(e){
		console.error("일정 목록 로드 실패: ",e);
	}
	
	const firstDate = new Date(year, month, 1);
    const lastDate = new Date(year, month + 1, 0);
    const firstDayOfWeek = firstDate.getDay();
    const lastDay = lastDate.getDate();
    
    //month는 (0~11)로 들어옴
    const displayMonth = month + 1;
    
    let html = `<div style="display: flex; flex-direction: column; align-items: center; 
    				justify-content: center; width: 100%;">`;
    
    html +=`<h2>${year}</h2>
        	<h2 style="display: flex; align-items: center; gap: 20px;">
        		<button onclick="selectMonth('-')" 
                    style="background: none; border: none; cursor: pointer; font-size: 3.5rem;">
                    	&lt;
                </button>
        			${displayMonth}
        		<button onclick="selectMonth('+')" 
                    style="background: none; border: none; cursor: pointer; font-size: 3.5rem;">
                    	&gt;
                </button>
    		</h2>
    		<br>`;
    
    html += `<table style="border-collapse: collapse; width: 70%; margin: 20px auto; border: none;">
          		<thead style="background-color: #ffffff; border-bottom: 3px solid #ccc;"> 
          			<tr style="background-color: white;">
						<td style="width: 10%; padding: 15px;"> 일 </td>
						<td style="width: 10%; padding: 15px;"> 월 </td>
						<td style="width: 10%; padding: 15px;"> 화 </td>
						<td style="width: 10%; padding: 15px;"> 수 </td>
						<td style="width: 10%; padding: 15px;"> 목 </td>
						<td style="width: 10%; padding: 15px;"> 금 </td>
						<td style="width: 10%; padding: 15px;"> 토 </td>
		  			</tr>
		  		</thead>
		  		<tbody>
       `;

    let currentNum = 1;
    const cols = 7;
	const rows = 6;

    for (let r = 0; r < rows; r++) {
    	
    	const rowBgColor = (r % 2 === 0) ? "#f2f2f2" : "#ffffff"; 
        
        html += `<tr style="background-color: ${rowBgColor}; border-bottom: 1px solid #ddd;">`;
    	
        for (let c = 0; c < cols; c++) {
    		if((r == 0 && c < firstDayOfWeek) || currentNum > lastDay){
    			html += `<td style="width: 10%; padding: 15px;"></td>`;
    		}else {
    			const fullDate = `${year}-${String(displayMonth).padStart(2,'0')}-${String(currentNum).padStart(2,'0')}`;
    			
    			//db에서 스케줄 스캔하고 잇는지 확인
    			const hasSchedule = globalScheduleList.some(s => 
    									s && s.calDate && s.calDate.substring(0, 10) === fullDate);
    			
    			let bgStyle = "";
    			if (hasSchedule) {
                    bgStyle = "background-color: #d4edda;";
                } else if (c === 0) {
                    bgStyle = "background-color: #ffb3b3;"; 
                } else if (c === 6) {
                    bgStyle = "background-color: #a2d2ff;"; 
                }
    			
    			html += `<td data-toggle="modal" data-target="#scheduleModal" 
    						onclick="openModal('${fullDate}')" tabindex="0" data-date="${fullDate}"
    							style="${bgStyle} border: none; width: 10%; padding: 15px; text-align: left; cursor: pointer;">
    								${currentNum}
    							</td>`;
				currentNum++;
  
    		}
    	}
    	
    	html += "</tr>";
    	if (currentNum > lastDay) break;
    }
    html += "</table>";
    html += "</div>";
    resultDiv.innerHTML = html;
}

function selectMonth(val) {
    if (val === '+') {
        currentMonth++;
        if (currentMonth > 11) {
            currentMonth = 0;
            currentYear++;
        }
    } else if (val === '-') {
        currentMonth--;
        if (currentMonth < 0) {
            currentMonth = 11;
            currentYear--;
        }
    }
    renderCalendar(currentYear, currentMonth);
}


// 모달 함수 (전역에 있어야 onclick이 작동함)
//기존에 받아온 globalScheduleList에서 그 날의 일정만 받아오기
function openModal(date) {
      
	const parts = date.split("-");
	const formattedDate = `${parts[0]}년 ${parseInt(parts[1])}월 ${parseInt(parts[2])}일`;
	
	document.querySelector('#modalDateTitle').innerText = formattedDate;
    document.querySelector('#selectedDate').value = date;
    
    const tbody = document.querySelector('#existingSchedules');
    tbody.innerHTML = ""; // 기존에 적혀있던 테스트 데이터 지우기

    // 해당 날짜의 데이터만 필터링 
    const daySchedules = globalScheduleList.filter(s => 
        (s.calDate && s.calDate.substring(0, 10) === date));

    if (daySchedules.length > 0) {
        daySchedules.forEach(item => {
            const time = item.calDate.substring(11, 16); // HH:mm 추출
            const important = item.calReq === 'Y' ? '*' : '';
            const content = item.calContents ?? '내용없음';

            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td class="align-middle">${time}</td>
                <td class="align-middle text-truncate">${content}</td>
                <td class="align-middle text-center" style="color:red;">${important}</td>
                <td class="align-middle text-center">
                    <button type="button" class="btn btn-link" onclick="deleteSchedule(${item.calNo})" 
                				style="text-decoration: none;">&times;</button>
                </td>
            `;
            tbody.appendChild(tr);
        });
    } else {
        tbody.innerHTML = `<tr><td colspan="4" class="text-center" style="color:gray;">등록된 일정이 없습니다.</td></tr>`;
    }

}

// 저장 버튼 비동기 통신 패치로
async function saveSchedule(){
	
	//h로 시작해서 textContent 사용
	const dateInput = document.querySelector('#modalDateTitle').textContent;
	const timeInput = document.querySelector('#startTime');
 	const contentInput = document.querySelector('#scheduleContent');
	const reqInput = document.querySelector('#importantCheck');
	
	if (!timeInput.value) {
        alert("시간을 선택해 주세요!");
        timeInput.focus();
        return;
    }
	
	if (!contentInput.value.trim()) {
        alert("내용을 입력해 주세요!");
        contentInput.focus();
        return; 
    }
	
	const importantYn = reqInput.checked ? 'Y' : 'N';
	
	const scheduleData = {
		calDate : dateInput+ " " + timeInput.value,
		calReq : importantYn,
		calContents : contentInput.value
	};
	
	try{
		const response = await fetch(contextPath + '/schedule/api/register', {
			method : 'POST',
			headers : { 'Content-Type' : 'application/json'},
			body : JSON.stringify(scheduleData)
		});
		
		if(response.ok){
			alert("등록");
			
			//비우기
			document.querySelector('#startTime').value = "";
		    document.querySelector('#scheduleContent').value = "";
		    document.querySelector('#importantCheck').checked = false;
		    
		   
			$('#scheduleModal').modal('hide'); // 등록 후 모달 닫기
            renderCalendar(currentYear, currentMonth); // 달력 갱신
            
            setTimeout(() => {
                // textContent에서 가져올 때 생기는 줄바꿈과 공백을 완전히 제거
                const cleanDate = dateInput.replace(/\s/g, '').trim(); 
                
                // [중요] 속성 선택자로 찾기
                const targetCell = document.querySelector(`td[data-date="${cleanDate}"]`);
                
                if (targetCell) {
                    targetCell.focus();
                    // 확인을 위해 테두리 효과 주기
                    targetCell.style.outline = "3px solid #007bff";
                    setTimeout(() => targetCell.style.outline = "none", 2000);
                } else {
                    // 여전히 못 찾는다면 콘솔에서 형식을 비교해봐야 합니다.
                    console.log("찾으려는 날짜:", `"${cleanDate}"`);
                }
            }, 200);
            
		}else{
			alert("서버 오류: " + response.status);
		}
	}catch(error) {
        console.error("통신 실패: ", error);
    }
	
}

//소프트 삭제 버튼 함수
async function deleteSchedule(calNo){
	if(!confirm("정말 삭제하시겠습니까?")) return;
	
	try{
		const response = await fetch(`${contextPath}/schedule/api/fakeDelete`,{
			method: 'POST',
			headers: {
				'Content-Type': 'application/x-www-form-urlencoded',
			},
			body: new URLSearchParams({ calNo : calNo }) 
		});
		
		if(!response.ok){
			throw new Error(`삭제 실패 : ${response.status}`);
		}
		
		const result = await response.text();
		
		alert("삭제 되었습니다.");
		renderCalendar(currentYear, currentMonth); 
		
	}catch(e){
		console.error("삭제 중 오류발생",e);
	}
	
};

