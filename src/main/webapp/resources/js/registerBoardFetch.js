/* esversion: 8 */
/* global fetch */

// 글 등록 fetch api
document.addEventListener('DOMContentLoaded', () =>{
	
	const btnWriteForm = document.querySelector('#btnWriteForm');
	
	if(btnWriteForm){
		btnWriteForm.addEventListener('click', async () => {
			
			const boardContent = document.querySelector('#boardContent');
			
			if (boardContent.style.display === 'block' && boardContent.querySelector('#registerForm')) {
		        boardContent.innerHTML = '';
		        boardContent.style.display = 'none';
		        return;
		    }
            
            boardContent.innerHTML = '';
            boardContent.style.display = 'none';
             
            
            try{
            	
            	const response = await fetch(contextPath + "/board/api/register");
            	const res = await response.text();
            	
            	const html = `
					<div class="row justify-content-center">
					<div class="col-md-8">
						<div class="card shadow">
						<div class="card-body p-4">
                			<form id="registerForm">
                    
                    			<div class="mb-3">
                        			<label for="title" class="form-label fw-bold">제목</label>
                        			<input type="text" class="form-control" id="title" name="title" 
                               		placeholder="제목을 입력하세요">
								</div>
                    
                    			<hr style="margin: 5px 0 !important;">
                    
                    			<div class="mb-3">
                        			<label for="author" class="form-label fw-bold">작성자</label>
                        			<input type="text" class="form-control" id="author" name="author" 
                               		placeholder="작성자를 입력하세요">
                    			</div>

                    			<hr style="margin: 5px 0 !important;">
                    
                    			<div class="mb-4">
                        			<label for="content" class="form-label fw-bold">내용</label>
                        			<textarea class="form-control" id="content" name="content" 
                                  	rows="10" placeholder="내용을 입력해주세요"></textarea>
                    			</div>

                    			<hr style="margin: 5px 0 !important;">

                    			<div class="d-flex justify-content-between align-items-center mt-4">
                        			<button type="button" id="fn_submitBoard" class="btn btn-info px-5 shadow-sm fw-bold" ">
                            			<i class="bi bi-check-lg"></i> 작성
                        			</button>
                    			</div>
                		</form>
					</div>
				</div>
			</div>
		</div>
			`;
            	
            boardContent.innerHTML = html;
            boardContent.style.display = 'block';
            } catch(e) {
            	console.error(e);
            }
		});
	}
	//밖에다 안만들고 글쓰기 버튼을 생성하고 작성post하는 api
	document.addEventListener('click', async (event) => {
        // 클릭된 요소의 id가 'fn_submitBoard'인지 확인
        if (event.target.closest('#fn_submitBoard')) {
            
            const titleInput = document.querySelector('#title');
            const authorInput = document.querySelector('#author');
            const contentInput = document.querySelector('#content');
            
            const boardData = {
                title : titleInput.value,
                author : authorInput.value,
                content : contentInput.value
            };
            
            if (!boardData.title || !boardData.content || !boardData.author) {
            	await validateForm();
                return;
            }
            
            try {
                const response = await fetch(contextPath + '/board/api/register', {
                    method : 'POST',
                    headers: { 'Content-Type' : 'application/json' },
                    body: JSON.stringify(boardData)
                });
                
                if (response.ok) {
                    alert("등록되었습니다.");
                    
                    const boardContent = document.querySelector('#boardContent');
                    boardContent.innerHTML = '';
                    boardContent.style.display = 'none';
                    
                    await loadBoardList();
                } else {
                    alert("서버 오류: " + response.status); // status 오타 수정
                }
            } catch(error) {
                console.error("통신 실패: ", error);
            }
        }
    });
});


function validateForm() {
	// 각 입력값 가져오기 (공백 제거 포함)
		var title = document.querySelector("#title").value.trim();
		var author = document.querySelector("#author").value.trim();
		var content = document.querySelector("#content").value.trim();

		if (title == "") {
			alert("제목을 입력해 주세요.");
			document.getElementById("title").focus();
			return false;
		}

		if (author == "") {
			alert("작성자 이름을 입력해 주세요.");
			document.getElementById("author").focus();
			return false;
		}

		if (content == "") {
			alert("내용을 입력해 주세요.");
			document.getElementById("content").focus();
			return false;
		}	

		return true;
	}
