package be.ehb.sharehood.sharehood;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String address;
    private Integer age;
    private String email;
    private String password;

    public User() {

    }

    public User(String name, String address, Integer age, String email, String password) {
        this.name = name;
        this.address = address;
        this.age = age;
        this.email = email;
        this.password = password;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
