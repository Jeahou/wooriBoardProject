/**
 * 
 */

// board.js

// 페이지 로드 시 목록 불러오기
$(document).ready(function() {
    loadBoardList();
});

function loadBoardList() {
    // contextPath는 JSP에서 전역 변수로 넘겨줄 예정입니다.
    $.ajax({
        url: contextPath + "/board/api/boardList", 
        type: "GET",
        dataType: "json",
        success: function(data) {
            let html = "";
            if (data.length > 0) {
                $.each(data, function(index, board) {
                    html += `<tr class="text-start">
                                <td>${board.boardNumber}</td>
                                <td class="text-start">
                                    <a href="javascript:void(0);" 
                    					data-id="${board.boardNumber}" 
                    					class="board-link text-decoration-none text-dark fw-bold">
                                        	${board.title}
                                    </a>
                                </td>
                                <td>${board.author}</td>
                                <td>${board.regdate}</td>
                                <td>
                                    <button type="button" class="btn btn-danger btn-sm" onclick="fn_delete(${board.boardNumber})">
                                        <i class="bi bi-trash-fill"></i> 삭제
                                    </button>
                                </td>
                             </tr>`;
                });
            } else {
                html = "<tr><td colspan='5' class='text-center py-5 text-muted'>등록된 게시글이 없습니다.</td></tr>";
            }
            $("#boardListBody").html(html);
        }
    });
}

function fn_delete(boardNumber) {
	
    if (confirm("정말 삭제하시겠습니까?")) {
    	$.ajax({
    		url : contextPath + "/board/api/fakeDelete",
    		type : 'POST',
    		data : {boardNumber : boardNumber},
    		success : function(res) {
    			alert("삭제되었습니다.");
    		}
    	});
    }
}