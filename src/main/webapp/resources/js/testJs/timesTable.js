/**
 * 
 */

document.addEventListener('DOMContentLoaded', () =>{
	
	const btnCalc = document.querySelector('#btnCalc');
	const danSelect = document.querySelector('#danSelect');
	const resultDiv = document.querySelector('#resultDiv');
	
	btnCalc.addEventListener('click', () => {
		
		const dan = danSelect.value;
		
		if(dan == ""){
			alert("선택해주세요");
			return;
		}
		
		let html = "";
		
		for(let i=1; i <=9; i++){
			html += `${dan} X ${i} = ${dan*i} <br>`;
		}
		
		resultDiv.innerHTML = html;
	})
});	
