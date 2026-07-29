package jar.dto;

public class ResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String ip;

    public ResponseDTO() {}

    public ResponseDTO(Long id, String name, String email, String ip) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.ip = ip;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }
}