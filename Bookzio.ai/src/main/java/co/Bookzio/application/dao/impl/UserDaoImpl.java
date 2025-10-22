package co.Bookzio.application.dao.impl;

import co.Bookzio.application.dao.UserDao;
import co.Bookzio.application.entity.User;
import co.Bookzio.application.misc.UserFilter;
import co.Bookzio.application.repository.UserRepository;
import co.Bookzio.global.specifications.AbstractJpaSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class UserDaoImpl extends AbstractJpaSpecification<User> implements UserDao {
    private final UserRepository userRepository;

    @Override
    public void save(User user) {
        userRepository.save(user);
    }

    @Override
    public User get(Long id) {
        return userRepository.findById(id).orElse(null);
    }

//    @Override
//    public Page<User> search(UserFilter filter) {
//        Specification<User> specification = Specification.allOf(
//                likeMultiple(filter.getQuery(), false, User_)
//        )
//    }


}
