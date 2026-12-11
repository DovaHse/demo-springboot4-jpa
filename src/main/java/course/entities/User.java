package course.entities;

import java.io.Serializable;
import java.util.Objects;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String getName;
    private String phone;
    private String password;

    public User(){

    }

    public User(Long id, String name, String getName, String phone, String password) {
        this.id = id;
        this.name = name;
        this.getName = getName;
        this.phone = phone;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGetName() {
        return getName;
    }

    public void setGetName(String getName) {
        this.getName = getName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User user)) return false;
        return Objects.equals(id, user.id) && Objects.equals(name, user.name) && Objects.equals(getName, user.getName) && Objects.equals(phone, user.phone) && Objects.equals(password, user.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, getName, phone, password);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id + ", name='" + name + '\'' + ", getName='" + getName + '\'' + ", phone='" + phone + '\'' + ", password='" + password + '\'' + '}';
    }
}
