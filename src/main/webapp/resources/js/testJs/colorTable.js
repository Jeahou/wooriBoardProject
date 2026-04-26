/**
 * 
 */

document.addEventListener('DOMContentLoaded', () => {
	
	const focusSelect = document.querySelector('#focusSelect');
	const colorSelect = document.querySelector('#colorSelect');
	const btn = document.querySelector('#btn');
	
	btn.addEventListener('click', () => {
		
		const focus = focusSelect.value;
		const color = colorSelect.value;
		
		if (!focus || !color) {
            alert("대상과 색상을 모두 선택해주세요!");
            return;
        }
		
		//이전에 있던것을 다시 돌리는 것
		const allBoxes = document.querySelectorAll('.col-3');
        allBoxes.forEach(box => {
            box.style.color = 'black';
        });

        if (focus === "0") {
            allBoxes.forEach(box => {
                box.style.color = color;
            });
        } else {
            const target = document.querySelector(`#${focus}`);
            if (target) {
                target.style.color = color;
            }
        }
		
	})
})