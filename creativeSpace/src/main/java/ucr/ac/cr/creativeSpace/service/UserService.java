package ucr.ac.cr.creativeSpace.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ucr.ac.cr.creativeSpace.model.DTO.UserDTO;
import ucr.ac.cr.creativeSpace.model.User;
import ucr.ac.cr.creativeSpace.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserDTO saveUser(User user){
        if (user.getId() != null && this.userRepository.findById(user.getId()).isPresent())
        {
            return null;
        }
        return this.convertUserDTO(this.userRepository.save(user));
    }

    public List<UserDTO> findAll()
    {
        return this.convertListDTO(this.userRepository.findAll());
    }

    public UserDTO findByIdUser(Integer id)
    {
        Optional<User> optional= this.userRepository.findById(id);
        if (optional.isPresent())
        {
            return this.convertUserDTO(optional.get());
        }
        return null;
    }

    public UserDTO getById(Integer id)
    {
        return this.userRepository.findById(id)
                .map(this::convertUserDTO)
                .orElse(null);
    }
    public void deleteUser(Integer id)
    {
        this.userRepository.deleteById(id);
    }

    public UserDTO editUser(Integer id, User userEdit)
    {
        Optional<User> userOp=this.userRepository.findById(id);
        if (userOp.isPresent())
        {
            userEdit.setId(id);
            return this.convertUserDTO(this.userRepository.save(userEdit));
        }
        return null;
    }
    //convert DTO
    public UserDTO convertUserDTO(User user)
    {
        UserDTO dto=new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setName(user.getName());
        return dto;
    }

    public List<UserDTO> convertListDTO(List<User> listUser)
    {
        List<UserDTO> listDTO=new ArrayList<>();
        for (User user: listUser)
        {
            listDTO.add(this.convertUserDTO(user));
        }
        return listDTO;
    }



    public List<UserDTO> findByName(String name)
    {
        return this.convertListDTO(this.userRepository.findByName(name));
    }

    public List<User> findAllByOrderByNameAsc()
    {
        return this.userRepository.findAllByOrderByNameAsc();
    }

    public List<User> buscarRol(String rol)
    {
        return this.userRepository.buscarRol(rol);
    }

    public User findByEmailAndPassword(String email, String password)
    {
        return this.userRepository.findByEmailAndPassword(email, password);
    }



    public User login(String email, String password)
    {
        return this.userRepository.login(email, password);
    }



}
