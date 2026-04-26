/**
 * 
 */
document.addEventListener('DOMContentLoaded', () => {
	
	const token = localStorage.getItem("accessToken"); // 쿠키에 저장했다면 쿠키에서 읽어옴
    console.log(token);
    // 2. 토큰이 존재하면 글쓰기 버튼 영역을 보여줌
    if (token) {
        document.querySelector('#registerContent').style.display = "flex";
    }
	

	loadBoardList();
	
});

async function loadBoardList(){
	
	try{
		const response = await fetch(`${contextPath}/board/api/boardList`);
		
		if(!response.ok){
			throw new Error('서버응답애러 : ${response.status}');
		}
		
		const boardList = await response.json();
		
		let html = '';
		
		boardList.forEach(board => {
			html +=`<tr class="text-start">
				<td>
                    <input type="checkbox" class="form-check-input ckBox" id = "ckBox" value="${board.boardNumber}">
	            </td>
	            <td>${board.boardNumber}</td>
	            <td class="text-start">
	                <a href="javascript:void(0);" 
						data-id="${board.boardNumber}" 
						class="board-link text-decoration-none text-dark fw-bold">
	                    	${board.title}
	                </a>
	            </td>
	            <td>${board.author}</td>
	            <td>${board.regdate}<button type="button" class="btn btn-danger btn-sm" onclick="fn_delete(${board.boardNumber})">
	                    <i class="bi bi-trash-fill"></i> 삭제
	                </button></td>
	         </tr>`;
		});
		
		document.querySelector('#boardListBody').innerHTML = html;
		
		initCheckBoxEvent();
	
	}catch(e){
		console.error("리스트 로드 실패", e);
	}
	
}

function initCheckBoxEvent(){
	
	const checkAll = document.querySelector('#checkAll');
	const deleteBtn = document.querySelector('#btnDeleteSelected');
	const checkBoxs = document.querySelectorAll('.ckBox');
	
	checkAll.addEventListener('change', () => {
		checkBoxs.forEach(cb => {
			cb.checked = checkAll.checked;
		})
	});
	
	checkBoxs.forEach(cb => {
        cb.addEventListener('change', () => {
            // 현재 체크된 박스의 개수를 가져옴
            const checkedCount = document.querySelectorAll('.ckBox:checked').length;
            
            // 체크된 개수와 전체 개수가 같으면 전체선택 체크, 아니면 해제
            checkAll.checked = (checkedCount === checkBoxs.length);
        });
    });
	
	deleteBtn.onclick = async () => {
			const checkBoxs = document.querySelectorAll('.ckBox:checked');
			const selectedIds = Array.from(checkBoxs).map(cb => cb.value);
			
			if (selectedIds.length === 0) {
		        alert("삭제할 항목을 선택해주세요.");
		        return;
		    }
			
			if (!confirm(`${selectedIds.join(',')} 삭제하시겠습니까?`)) return;

		    try {
		        const response = await fetch(`${contextPath}/board/api/fakeDeleteList`, {
		            method: 'POST',
		            headers: {
		                'Content-Type': 'application/json', 
		            },
		            body: JSON.stringify(selectedIds) 
		        });

		        if (response.ok) {
		            alert(`${selectedIds.join(',')} 삭제되었습니다.`);
		            loadBoardList(); // 삭제 후 리스트 새로고침
		        } else {
		            alert("삭제 중 오류가 발생했습니다.");
		        }
		    } catch (e) {
		        console.error("삭제 요청 실패", e);
		    }
		
	}
	
	
}



//삭제 함수
async function fn_delete(boardNum){
	if(!confirm("정말 삭제하시겠습니까?")) return;
	
	try{
		
		const response = await fetch(`${contextPath}/board/api/fakeDelete`,{
			method: 'POST',
			headers: {
				'Content-Type': 'application/x-www-form-urlencoded',
			},
			body: new URLSearchParams({ boardNumber: boardNum }) 
		});
		
		if(!response.ok){
			throw new Error(`삭제 실패 : ${response.status}`);
		}
		
		const result = await response.text();
		
		alert("삭제 되었습니다.");
		
		await loadBoardList();
	
	}catch(e){
		console.error("삭제 중 오류발생",e);
	}
}

