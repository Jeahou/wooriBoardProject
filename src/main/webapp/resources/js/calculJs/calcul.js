/**
 * 
 */

function handleBtn(obj){
	
	//색상변환 100ms 0.1초 1000ms 1초
	const originalColor = obj.style.backgroundColor; 
    obj.style.backgroundColor = '#d3d3d3'; 
    setTimeout(() => {
        obj.style.backgroundColor = originalColor; 
    }, 100);
	
	const display = document.querySelector('#display');
    const val = obj.innerText;
    const type = obj.getAttribute('data-type'); 
    
    if(type === 'clear'){
		//del키 눌렀을때 백스페이스방식으로 구현
    	let currentVal = display.value;
    	
    	//자바 substring(0, length -1)과 같음 자바스크립트 slice는 length가 0이여도 무시하고 빈 문자열 반환
    	display.value = currentVal.slice(0, -1);
    	
    	if(display.value === "") display.value = "0";
    	
	}else if(type === 'operator'){
		//수식눌렀을때 
		const currentVal = display.value;
	    
	    const lastChar = currentVal.slice(-1); //마지막 글자 추출
	    const operators = ['+', '-', 'X'];
	    
	    //이부분 수정하면 음수 안할수있음
	    if (currentVal === '0') {
	        // 마이너스 연산자라면 음수 입력을 위해 허용할 수도 있음 (선택사항)
	        if (val === '-') display.value = val; 
	        return; // 그 외 연산자는 무시
	    }
	    
	    if (operators.includes(lastChar)) {
	        // 마지막 글자를 지우고 새로 누른 연산자로 교체
	    	if(currentVal.length !== 1) display.value = currentVal.slice(0, -1) + val;
	    }else if (lastChar === '.') {
	        // '5.' 뒤에 '+'가 오면 '5+'로 점을 지워버리거나 '5.0+'로 보정
	        display.value = currentVal.slice(0, -1) + val;
	    }else {
	        display.value += val;
	    }
	    
		
	}else if(type === 'point'){
		//소수점눌렀을때 만약 기존에 연산자가 없는데 소수점이 2번이상 들어가면 문제 발생
		const currentVal = display.value;
		// 마지막 글자 직접 추출
	    const lastChar = currentVal.slice(-1); 
	    // 연산자들(+, -, X, /)을 기준으로 문장을 쪼개서 배열로 만듦
	    const parts = currentVal.split(/[+\-X/]/);
	    // 배열의 가장 마지막 요소 ex - 3.5 + 7 이면 [3.5,7] --- 3 + 이면 ["3", ""]
	    const lastNumber = parts[parts.length - 1];

	    const operators = ['+', '-', 'X'];
	    
	    if (!lastNumber.includes('.') && lastNumber !== "" && !operators.includes(lastChar)) {
	        display.value += '.';
	    }
	    	    
	    
	}else if(type === 'calculate'){
		//계산완료 눌렀을때 후위표기법 알고리즘 사용 마지막에 연산자가 오면 지우기 
		//const는 재가공 불가 - new생성자 불가  final이라 생각 let은 재가공 가능
		let currentVal = display.value;
	    const lastChar = currentVal.slice(-1);
	    const operators = ['+', '-', 'X'];
	    
	    if (!currentVal || currentVal === '0' || currentVal === '-') {
	        return; 
	    }

	    if (operators.includes(lastChar)) currentVal = currentVal.slice(0, -1);
		
	    const tokens = tokenize(currentVal);
	    const postfixResult = toPostfix(tokens);
	    display.value = calPostfix(postfixResult);
		
	}else{
		if (display.value === '0') {
			display.value = val;
		}else {
			display.value += val;
		}
	}
}

//후열표기  12.5 + 3 * 4 + 5 ---> 12.5/3/4/*/+/5/+
function toPostfix(tokens){
	const priority = { '+' : 1, '-' : 1, 'X' : 2};
	const stack = [];
	const result = [];
	
	//[213, +, 213213, *, 2323] isNaN 숫자인지 아닌지 체크 not a number
	tokens.forEach(token => {
		if(!isNaN(token)){
			result.push(token);
		}else{
			//priority는 map형식 우선순위가 높은게 없을때까지 결과에 더해주기
			while(stack.length > 0 && priority[stack[stack.length-1]] >= priority[token]){
				result.push(stack.pop());
			}
			stack.push(token);
		}
	})
	while(stack.length > 0){
		result.push(stack.pop());
	}
	
	return result;
}

//후열표기 계산 12.5/3/4/*/+/5/+ 숫자를 스택에 넣고 연산자 나올때마다 제일 위 2개의 숫자 pop하고 연산 하고 다시 스택에 push 
function calPostfix(Array){
	const stack = [];
	
	Array.forEach(token => {
		if(!isNaN(token)){
			stack.push(Number(token));
		}else{
			const b = stack.pop();
			const a = stack.pop();
			
			switch (token) {
            case '+': stack.push(a + b); break;
            case '-': stack.push(a - b); break;
            case 'X': stack.push(a * b); break;
        }
			
		}
	});
	
	return stack[0];
	
}

//음수 배열처리
function tokenize(expression) {
	// \d 숫자 (\.\d)? 소숫점뒤에 덩이리가 있을 수도 있고 없을수도(?) | (or) \- 백슬래시 이유 대괄호 안에 -는 범위를 뜻하는 특수문자로 오해  /g global플래그 문자열 전체 
    const tokens = expression.match(/\d+(\.\d+)?|[+\-X/()]/g);
    const result = [];
    
    for (let i = 0; i < tokens.length; i++) {
        let token = tokens[i];
        
        if (token === '-') {
            // 1. 맨 앞이거나, 2. 바로 앞이 연산자 또는 열린 괄호 '(' 인 경우
            if (i === 0 || ['+', '-', 'X', '('].includes(tokens[i - 1])) {
                // 다음 토큰(숫자)과 합쳐서 하나의 음수로 만듦
                const nextNum = tokens[i + 1];
                result.push("-" + nextNum);
                i++; // 다음 토큰은 이미 썼으므로 건너뜀
                continue;
            }
        }
        result.push(token);
    }
    return result;
}