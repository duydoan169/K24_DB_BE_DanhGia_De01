package vn.rikkei.cinemabox.showtime;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import vn.rikkei.cinemabox.common.ResourceNotFoundException;

@Service
public class ShowtimeService {
    private final ShowtimeRepository showtimeRepository;

    public ShowtimeService(ShowtimeRepository showtimeRepository) {
        this.showtimeRepository = showtimeRepository;
    }

    @Transactional(readOnly = true)
    public ShowtimeResponse getById(Long id) {
        Showtime showtime = showtimeRepository.getShowtimeById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay tai nguyen"));

        ShowtimeResponse response = new ShowtimeResponse();
        response.setId(showtime.getId());
        response.setMovieTitle(showtime.getMovie().getTitle());
        response.setRoomName(showtime.getRoom().getName());
        response.setStartTime(showtime.getStartTime());
        response.setPrice(showtime.getPrice());
        response.setAvailableSeats(showtime.getAvailableSeats());

        return response;
    }
}
