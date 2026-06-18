package ucr.ac.cr.creativeSpace.model.DTO;

public class UserDTO {
    private Integer id;
    private String name;
    private String email;

    public UserDTO(Integer id, String name, String email) {//DTO significa que aqui solo van datos que se van a mostrar.
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public UserDTO(){

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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
}
