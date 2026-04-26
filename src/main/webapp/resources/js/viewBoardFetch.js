/**
 * 
 */

document.addEventListener('DOMContentLoaded', () => {
	
	loadBoardList();
	
	
	//한가지 타겟으로 상세보기 
	document.addEventListener('click', (event) => {
		
		//타겟확인
		const link = event.target.closest('.board-link');
	
		if(link){
			event.preventDefault();
			
			const boardNumber = link.getAttribute('data-id');
			
			fn_viewBoard(boardNumber);
		}
	})
	
	
	/** 반복을 통해서 클릭이 발생했을때 상세보기 방식 메모리 사용 측에서 안좋음
	const boardLinks = document.querySelectorAll('.board-link');
	
	boardLinks.forEach(link => {
		link.addEventListener('click', async (event) => {
			const boardNumber = link.getAttribute('data-id');
			
			await fn_viewBoard(boardNumber);
		})
	})
	*/
});

async function fn_viewBoard(boardNumber){
	
	try{
		
		//method가 get일때는 두번째 인자 생략 가능
		const response = await fetch(`${contextPath}/board/api/viewBoard?boardNumber=${boardNumber}`);
		
		if(!response.ok){
			throw new Error(`서버응답애러 : ${response.status}`);
		}
		
		const res = await response.json();
		
		const html = `
		<div class="container mt-5 mb-5">
		    		<div class="row justify-content-center">
		    			<div class="col-md-10">
		                	<div class="card-body p-5">
		                		<div class="mb-3">
		    						<h4 style="display: inline-block; margin-right: 15px;">번호</h4>
		    						<h4 style="display: inline-block;">${res.boardNumber}</h4>
		    					</div>
							
		    					<div class="mb-3">
		    						<h4 style="display: inline-block; margin-right: 15px;">제목</h4>
		    						<h4 style="display: inline-block;">${res.title}</h4>
		    					</div>
							
		    					<div class="mb-3">
		    						<h4 style="display: inline-block; margin-right: 15px;">작성자</h4>
		    						<h4 style="display: inline-block;">${res.author}</h4>
		    					</div>

		    					<hr class="my-4">

		    					<div class="mb-5">
		                        	<h4>내용</h4>
		                        	<div class="p-4 border rounded bg-light" style= font-size: 1.2rem; white-space: pre-wrap;">
		                            ${res.content}
		                        </div>
		                    </div>
		                    
		                    <hr class="my-4">

		                    <div class="d-flex justify-content-center gap-3 pt-4 border-top">
								<button onclick="$('#boardContent').hide()" class="btn btn-primary px-5 py-2 fw-bold shadow-sm">닫기</button>
		                    </div>
		                </div>
		            </div>
		        </div>
		    </div>
		</div>`;
		
		const boardContent = document.querySelector('#boardContent');
		boardContent.innerHTML = html;
		
		//가려져 있는거 보여주기
		boardContent.style.display = 'block';
		
		//화면을 해당 위치로 부드럽게 자동 스크롤
		boardContent.scrollIntoView({ behavior : 'smooth'});
		
	}catch(error){
		console.error("상세보기 로드 실패", error);
		alert("게시글 불러오는 도중 오류가 발생");
	}
	
}

