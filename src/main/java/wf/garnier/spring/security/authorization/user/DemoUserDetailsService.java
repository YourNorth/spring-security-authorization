package wf.garnier.spring.security.authorization.user;


import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class DemoUserDetailsService implements UserDetailsService {

  private final Map<String, DemoUser> users;

  public DemoUserDetailsService(List<DemoUser> users) {
    this.users = users.stream().collect(Collectors.toMap(DemoUser::getUsername, Function.identity()));
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    var user = Optional.ofNullable(users.get(username));
    return user.orElseThrow(() -> new UsernameNotFoundException(username));
  }
}
