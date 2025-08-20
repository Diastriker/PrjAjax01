package member;

import java.text.MessageFormat;

public class MemberVo {
	// fields
	private String userid;
	private String passwd;
	private String username;
	private String email;
	private String joindate;
	private int    upoint;
	
	// Constructor
	public MemberVo() {}
	public MemberVo(String userid, String passwd, String username, 
			String email, String joindate, int upoint) {
		this.userid = userid;
		this.passwd = passwd;
		this.username = username;
		this.email = email;
		this.joindate = joindate;
		this.upoint = upoint;
	}
	
	// Getter / Setter
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public String getPasswd() {
		return passwd;
	}
	public void setPasswd(String passwd) {
		this.passwd = passwd;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getJoindate() {
		return joindate;
	}
	public void setJoindate(String joindate) {
		this.joindate = joindate;
	}
	public int getUpoint() {
		return upoint;
	}
	public void setUpoint(int upoint) {
		this.upoint = upoint;
	}
	
	//toString
	@Override
	public String toString() {
		return "MemberVo [userid=" + userid + ", passwd=" + passwd + ", username=" + username + ", email=" + email
				+ ", joindate=" + joindate + ", upoint=" + upoint + "]";
	}
	
	public String toJSON() {
		String  fmt   =  "{";
		fmt		     +=  "\"userid\"   : \"%s\",";
		fmt		     +=  "\"passwd\"   : \"%s\",";
        fmt          +=  "\"username\" : \"%s\",";
        fmt          +=  "\"email\"    : \"%s\",";
        fmt          +=  "\"joindate\" : \"%s\",";
        fmt          +=  "\"upoint\"   : %d";
        fmt          +=  "}";		
		String  json  =  String.format(fmt, 
			this.userid, this.passwd, this.username,
			this.email, this.joindate, this.upoint); 
		return  json;
	}
	
}














