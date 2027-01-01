package dev.friedcheung.govservice.security;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;

@Mapper
public interface AppUserMapper {
  @Select("SELECT id, username, password_hash AS passwordHash, display_name AS displayName, role, created_at AS createdAt FROM app_user WHERE username = #{username}")
  AppUser findByUsername(String username);

  @Insert("INSERT INTO app_user(username, password_hash, display_name, role) VALUES(#{username}, #{passwordHash}, #{displayName}, 'APPLICANT')")
  int insert(AppUser user);
}
