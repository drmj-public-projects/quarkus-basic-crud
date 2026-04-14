package repository;

import domain.User;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserRepository implements PanacheRepository<User> {

    public void create(User user) {
        persist(user);
    }

    public List<User> findAllUsers() {
        return listAll();
    }

    public User findById(UUID id) {
        return find("id", id).firstResult();
    }

    public User update(User user) {
        return getEntityManager().merge(user);
    }

    public void delete(User user) {
        delete(user);
    }

    public void deleteHard(UUID id) {
        delete("id", id);
    }
}
