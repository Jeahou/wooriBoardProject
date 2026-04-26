package woo.edu.c.service;

import javax.annotation.Resource;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import woo.edu.c.dao.MemberDao;
import woo.edu.c.vo.MemberVo;
import woo.edu.c.vo.Role;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService{
	
	private final MemberDao memberDao;
	private final BCryptPasswordEncoder passwordEncoder;
	
	@Override
    // DB에 Insert나 Update가 일어나므로 트랜잭션 처리를 해주는 것이 안전합니다.
    @Transactional
	public MemberVo processSocialLogin(MemberVo user) throws Exception {
		
        // 1. 방금 수정한 이메일 기반 회원 조회
		MemberVo existingMember = memberDao.getMemberByEmail(user.getEmail());
		
		if (existingMember == null) {
            // 2. 신규 회원이면 가입 (Insert)
            // Mapper에 <selectKey>를 설정했기 때문에, insert 실행 직후 
            // user 객체 안의 memNumber 필드에 방금 생성된 시퀀스 번호가 자동으로 채워집니다!
			memberDao.register(user);
			return user;
		} else {
            // 3. 기존 회원이면 최신 정보로 갱신 (Update)
            // 사용자가 구글에서 이름을 바꿨을 수도 있으므로 덮어씌워 줍니다.
			//existingMember.updateProfile(user.getName());
		    //memberDao.updateMember(existingMember);
            
			return existingMember;
		}
	}

	@Override
	public MemberVo findMemberById(String email) throws Exception {
		// TODO Auto-generated method stub
		return memberDao.getMemberByEmail(email);
	}

	@Override
	@Transactional
	public void registerLocal(String email, String password, String name) throws Exception {
		// TODO Auto-generated method stub
		
		MemberVo existingMember = memberDao.getMemberByEmail(email);
        if (existingMember != null) {
            throw new RuntimeException("이미 사용 중인 이메일입니다.");
        }

        String encodedPassword = passwordEncoder.encode(password);
        
		MemberVo user = MemberVo.builder()
						.email(email)
						.name(name)
						.password(encodedPassword)
						.snsType("LOCAL")
						.role(Role.USER)
						.build();
		
		memberDao.registerLocal(user);
		
	}

	@Override
	public boolean checkId(String email) throws Exception {
		// TODO Auto-generated method stub
		MemberVo existingMember = memberDao.getMemberByEmail(email);
		if (existingMember == null) {
			return false;
		}else {
			return true;
		}
	}
}
