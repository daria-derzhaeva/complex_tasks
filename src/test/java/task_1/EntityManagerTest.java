package task_1;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EntityManagerTest {
    @Test
    void testAddAndGetAll() {
        EntityManager<User> manager = new EntityManager<>();
        User user = new User("Bob", 21, true);
        manager.add(user);
        List<User> users = manager.getAll();
        assertEquals(1, users.size());
        assertEquals("Bob", users.get(0).getName());
    }

    @Test
    void testRemove() {
        EntityManager<User> manager = new EntityManager<>();
        User user = new User("Ivan", 26, true);
        manager.add(user);
        assertTrue(manager.remove(user));
        assertFalse(manager.remove(user));
    }

    @Test
    void testFilterByAge() {
        EntityManager<User> manager = new EntityManager<>();
        manager.add(new User("Daniil", 21, true));
        manager.add(new User("Daria", 30, false));
        manager.add(new User("Kris", 23, false));
        List<User> users = manager.filterByAge(20, 25);
        assertEquals(2, users.size());
        assertEquals("Daniil", users.get(0).getName());
        assertEquals("Kris", users.get(1).getName());
    }

    @Test
    void testFilterByName() {
        EntityManager<User> manager = new EntityManager<>();
        manager.add(new User("Leo", 20, true));
        manager.add(new User("leo", 21, false));
        List<User> users = manager.filterByName("Leo");
        assertEquals(2, users.size());
        assertEquals("Leo", users.get(0).getName());
    }

    @Test
    void testFilterByActivity() {
        EntityManager<User> manager = new EntityManager<>();
        manager.add(new User("Fox", 21, true));
        manager.add(new User("Dark", 20, false));
        List<User> result = manager.filterByActivity(true);
        assertEquals(1, result.size());
        assertEquals("Fox", result.get(0).getName());
    }
}
