package ucr.ac.cr.creativeSpace.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ucr.ac.cr.creativeSpace.model.CreativeSpace;
import ucr.ac.cr.creativeSpace.model.DTO.ReservationDTO;
import ucr.ac.cr.creativeSpace.model.DTO.UserDTO;
import ucr.ac.cr.creativeSpace.model.Reservation;
import ucr.ac.cr.creativeSpace.repository.ReservationRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {
    @Autowired
    private ReservationRepository repo;
    @Autowired
    private UserService userSrv;
    @Autowired
    private CreativeSpaceService spaceSrv;

    public Reservation create(Reservation r) {
        UserDTO u = userSrv.findByIdUser(r.getUser().getId());
        CreativeSpace s = spaceSrv.get(r.getSpace().getId());
        if (u != null && s != null) {
            return repo.save(r);
        }
        return null;
    }

    public List<ReservationDTO> byUser(Integer id) {
        List<Reservation> list = repo.findByUserId(id);
        List<ReservationDTO> dtoList = new ArrayList<>();
        for (Reservation r : list) {
            dtoList.add(toDTO(r));
        }
        return dtoList;
    }

    public List<ReservationDTO> bySpace(Integer id) {
        List<Reservation> list = repo.findBySpaceId(id);
        List<ReservationDTO> dtoList = new ArrayList<>();
        for (Reservation r : list) {
            dtoList.add(toDTO(r));
        }
        return dtoList;
    }

    public ReservationDTO toDTO(Reservation r) {
        return new ReservationDTO(
                r.getId(),
                r.getSpace().getId(),
                r.getSpace().getName(),
                r.getUser().getEmail(),
                r.getUser().getName(),
                r.getDate(),
                r.getStatus()
        );
    }
}
