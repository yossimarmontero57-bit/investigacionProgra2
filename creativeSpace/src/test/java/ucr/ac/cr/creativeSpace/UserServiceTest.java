package ucr.ac.cr.creativeSpace;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ucr.ac.cr.creativeSpace.model.DTO.UserDTO;
import ucr.ac.cr.creativeSpace.model.User;
import ucr.ac.cr.creativeSpace.repository.UserRepository;
import ucr.ac.cr.creativeSpace.service.UserService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setup(){

        user = new User();

        user.setId(1);
        user.setName("Josimar");
        user.setEmail("joss@gmail.com");
        user.setPassword("123");
        user.setRol("ADMIN");
    }

    @Test
    void saveUser_WhenUserDoesNotExist_ReturnUserDTO(){

        when(userRepository.findById(1))
                .thenReturn(Optional.empty());

        when(userRepository.save(user))
                .thenReturn(user);

        UserDTO resultado = userService.saveUser(user);

        assertNotNull(resultado);
        assertEquals("Josimar", resultado.getName());

        verify(userRepository).findById(1);
        verify(userRepository).save(user);
    }

    @Test
    void saveUser_WhenUserAlreadyExists_ReturnNull(){

        when(userRepository.findById(1))
                .thenReturn(Optional.of(user));

        UserDTO resultado = userService.saveUser(user);

        assertNull(resultado);

        verify(userRepository).findById(1);

        verify(userRepository, never())
                .save(any(User.class));
    }

    @Test
    void saveUser_WhenRepositoryThrowsException_PropagateException(){

        when(userRepository.findById(1))
                .thenReturn(Optional.empty());

        when(userRepository.save(user))
                .thenThrow(new RuntimeException("Error al guardar usuario"));

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> userService.saveUser(user));

        assertEquals("Error al guardar usuario", exception.getMessage());
        verify(userRepository).findById(1);
        verify(userRepository).save(user);
    }

    @Test
    void deleteUser_VerifyRepositoryCall(){

        doNothing().when(userRepository)
                .deleteById(1);

        userService.deleteUser(1);

        verify(userRepository).deleteById(1);
    }

    @Test
    void getById_ReturnUserDTO(){

        when(userRepository.findById(1))
                .thenReturn(Optional.of(user));

        UserDTO resultado = userService.getById(1);

        assertNotNull(resultado);
        assertEquals("Josimar", resultado.getName());

        verify(userRepository).findById(1);
    }

    @Test
    void getById_WhenUserDoesNotExist_ReturnNull(){

        when(userRepository.findById(99))
                .thenReturn(Optional.empty());

        UserDTO resultado = userService.getById(99);

        assertNull(resultado);
        verify(userRepository).findById(99);
    }

    @Test
    void editUser_WhenUserExists_ReturnUpdatedUserDTO(){

        User userEdit = new User();
        userEdit.setName("Josimar Actualizado");
        userEdit.setEmail("joss.actualizado@gmail.com");
        userEdit.setPassword("456");
        userEdit.setRol("USER");

        when(userRepository.findById(1))
                .thenReturn(Optional.of(user));

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        UserDTO resultado = userService.editUser(1, userEdit);

        assertNotNull(resultado);
        assertEquals(1, resultado.getId());
        assertEquals("Josimar Actualizado", resultado.getName());
        assertEquals("joss.actualizado@gmail.com", resultado.getEmail());

        verify(userRepository).findById(1);
        verify(userRepository).save(userEdit);
    }
}
