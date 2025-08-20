package member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberDao {
	
	private  Connection  conn = null;
		
	public MemberDao() {
		conn = DBConn.getInstance();
		System.out.println("1:" + conn);
	}
	
	public int    idCount( String uid ) {
		int    cnt = 0;
		String sql = "";
		
		PreparedStatement  pstmt = null;
		try {
			sql   += "SELECT COUNT(*) as cntid FROM TUSER";
			sql   += " WHERE USERID = ?";
			System.out.println("2:" + conn);
			pstmt  = conn.prepareStatement(sql);
			pstmt.setString(1, uid);
			
			ResultSet rs = pstmt.executeQuery();
			if( rs.next() ) {
				cnt = rs.getInt("cntid"); // rs.getInt(1);
			} 
		} catch (SQLException e) {			
			e.printStackTrace();
		} finally {
			try {
				if( pstmt != null ) pstmt.close();
			} catch (SQLException e) {				
			}
		}		
		return cnt;
	}

	// 회원정보 조회
	public MemberVo getUser(String userid) {
		MemberVo  member = null;
		String  sql = "";
		PreparedStatement pstmt = null;
		try {
			sql    +=  "SELECT";
			sql    +=  "  USERID     ";
			sql    +=  "  , PASSWD   ";
			sql    +=  "  , USERNAME ";
			sql    +=  "  , EMAIL    ";
			sql    +=  "  , TO_CHAR(INDATE, 'YYYY-MM-DD HH24:MI:SS') INDATE ";
			sql    +=  "  , UPOINT    ";			
			sql    +=  "  FROM  TUSER ";
			sql    +=  "  WHERE USERID = ?"; 
			pstmt   =  conn.prepareStatement(sql);
			pstmt.setString(1, userid);
			
			ResultSet rs = pstmt.executeQuery();
			if( rs.next() ) {
				String ouserid   = rs.getString("userid");
				String passwd    = rs.getString("passwd");
				String username  = rs.getString("username");
				String email     = rs.getString("email");
				String joindate  = rs.getString("indate");
				int    upoint    = rs.getInt("upoint");
				
				member = new MemberVo(ouserid, passwd, username,
						email, joindate, upoint);						
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if(pstmt != null) pstmt.close();
			} catch (SQLException e) {			
			}
		}
		
		return    member;
	}

}









