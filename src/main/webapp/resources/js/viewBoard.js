/**
 * 
 */

//글쓰기 창 띄우기 api
$(document).ready(function(){
	
	$('#btnWriteForm').on('click', function(){
		if ($('#boardContent').is(':visible') && $('#boardContent').children().length > 0) {
			$('#boardContent').fadeOut(300).empty();
            return;
        }
		$.ajax({
			url : contextPath + "/board/api/register",
			type : "GET",
			success : function(res){
				let html = "";
				html +=`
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
				$('#boardContent').html(html);
				//사라지고 보여주기 위해 사용해야함
				$('#boardContent').show();
			}
		});
	});
});

//등록 api
function fn_submitBoard(){
	console.log("함수 진입 성공!");
	// 1. 유효성 검사 (제목, 작성자 등 비어있는지 확인)
    if (!validateForm()) return;
    
    let data = {
    		title : $("#title").val(),
    		author : $("#author").val(),
    		content : $("#content").val()
    };
	
	
	$.ajax({
		url : contextPath + "/board/api/register",
		type : 'POST',
		contentType : 'application/json',
		data : JSON.stringify(data),
		success : function(res) {
			alert("등록되었습니다.");
			$('#boardContent').fadeOut(300).empty();
			location.reload();
		}
	})
}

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

/*글상세보기 ajax get*/
function fn_viewBoard(boardNumber){
	$.ajax({
		url : contextPath + "/board/api/viewBoard",
		type : 'GET',
		data : {boardNumber : boardNumber},
		success : function(res){
			let html = "";
			html +=
				`<div class="container mt-5 mb-5">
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
			
		$('#boardContent').html(html);
		$('#boardContent').show();
			
		}
	});
}
