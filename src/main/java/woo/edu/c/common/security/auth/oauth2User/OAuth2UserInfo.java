package woo.edu.c.common.security.auth.oauth2User;

public interface OAuth2UserInfo {
	
	public String getProviderId();
	public String getProvider();
	public String getEmail();
	public String getName();
	
}
