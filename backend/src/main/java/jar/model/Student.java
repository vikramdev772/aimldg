package jar.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    private String name;
    private String email;
    private String ipadd;

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public String getIp() {
        return this.ipadd;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String e) {
        this.email = e;
    }

    public void setIp(String i) {
        this.ipadd = i;
    }

}
