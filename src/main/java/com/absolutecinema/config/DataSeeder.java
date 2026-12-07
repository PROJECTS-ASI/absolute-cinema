package com.absolutecinema.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.absolutecinema.catalog.Movie;
import com.absolutecinema.catalog.MovieRepository;
import com.absolutecinema.catalog.Room;
import com.absolutecinema.catalog.RoomRepository;
import com.absolutecinema.catalog.Seat;
import com.absolutecinema.catalog.SeatRepository;

import jakarta.transaction.Transactional;

@Component
@Order(1)
public class DataSeeder implements CommandLineRunner {

    private static final int ROWS = 8;
    private static final int COLUMNS = 12;
    private static final String[] ROOMS = {
        "Sala 01", "Sala 02", "Sala 03", "Sala 04",
        "Sala 05", "Sala 06", "Sala 07", "Sala 08"
    };

    private final MovieRepository movieRepository;
    private final RoomRepository roomRepository;
    private final SeatRepository seatRepository;

    public DataSeeder(MovieRepository movieRepository, RoomRepository roomRepository,
                      SeatRepository seatRepository) {
        this.movieRepository = movieRepository;
        this.roomRepository = roomRepository;
        this.seatRepository = seatRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        seedMovies();
        seedRooms();
    }

    private void seedMovies() {
        movie("El origen",
              "Un ladrón especializado en infiltrarse en los sueños recibe la misión de implantar una idea en la mente de una persona.",
              148, "PG-13", "Ciencia ficción · Acción · Suspenso · Misterio", "Christopher Nolan",
              "Leonardo DiCaprio, Joseph Gordon-Levitt, Elliot Page, Tom Hardy, Ken Watanabe, Marion Cotillard, Cillian Murphy, Michael Caine",
              "/img/posters/origen.jpg");
        movie("Oppenheimer",
              "Narra la vida del físico J. Robert Oppenheimer y su participación en el desarrollo de la primera bomba atómica durante la Segunda Guerra Mundial.",
              180, "R", "Drama · Biografía · Historia · Suspenso", "Christopher Nolan",
              "Cillian Murphy, Emily Blunt, Robert Downey Jr., Matt Damon, Florence Pugh, Josh Hartnett, Rami Malek, Kenneth Branagh",
              "/img/posters/oppenheimer.jpg");
        movie("Duna: Parte tres",
              "Paul Atreides enfrenta las consecuencias de su gobierno como emperador mientras surgen conspiraciones y amenazas contra su poder.",
              150, "+15", "Ciencia ficción · Aventura · Acción · Fantasía", "Denis Villeneuve",
              "Timothée Chalamet, Zendaya, Rebecca Ferguson, Florence Pugh, Anya Taylor-Joy, Jason Momoa, Javier Bardem, Robert Pattinson",
              "/img/posters/dune.jpg");
        movie("Avengers: Doomsday",
              "Los héroes de distintos universos deberán unir fuerzas para enfrentar una amenaza que pone en peligro su existencia.",
              150, "PG-13", "Acción · Aventura · Ciencia ficción · Superhéroes", "Anthony Russo, Joe Russo",
              "Robert Downey Jr., Chris Evans, Chris Hemsworth, Pedro Pascal, Vanessa Kirby, Anthony Mackie, Paul Rudd, Florence Pugh",
              "/img/posters/avengers.jpg");
        movie("El gran truco",
              "Dos ilusionistas rivales llevan su competencia al extremo, obsesionándose con descubrir los secretos de los trucos del otro.",
              130, "PG-13", "Drama · Misterio · Suspenso · Ciencia ficción", "Christopher Nolan",
              "Hugh Jackman, Christian Bale, Michael Caine, Scarlett Johansson, Rebecca Hall, Piper Perabo, Andy Serkis, David Bowie",
              "/img/posters/truco.jpg");
        movie("Tenet",
              "Un agente secreto utiliza una tecnología que invierte el flujo del tiempo para evitar una catástrofe mundial.",
              150, "PG-13", "Acción · Ciencia ficción · Suspenso · Espionaje", "Christopher Nolan",
              "John David Washington, Robert Pattinson, Elizabeth Debicki, Kenneth Branagh, Dimple Kapadia, Michael Caine, Aaron Taylor-Johnson",
              "/img/posters/tenet.jpg");
        movie("La Odisea",
              "Odiseo emprende un peligroso viaje de regreso a Ítaca después de la guerra de Troya, enfrentándose a criaturas y fuerzas mitológicas.",
              172, "R", "Aventura · Acción · Fantasía", "Christopher Nolan",
              "Matt Damon, Tom Holland, Anne Hathaway, Robert Pattinson, Zendaya, Charlize Theron, Lupita Nyong'o, Jon Bernthal",
              "/img/posters/odisea.jpg");
        movie("Los infiltrados",
              "Un policía encubierto y un infiltrado de una organización criminal intentan descubrir sus respectivas identidades.",
              151, "R", "Crimen · Drama · Suspenso · Thriller policial", "Martin Scorsese",
              "Leonardo DiCaprio, Matt Damon, Jack Nicholson, Mark Wahlberg, Martin Sheen, Ray Winstone, Vera Farmiga, Alec Baldwin",
              "/img/posters/infiltrados.jpg");
    }

    private void movie(String title, String synopsis, int minutes, String rating,
                       String genre, String director, String castMembers, String posterUrl) {
        if (movieRepository.existsByTitle(title)) {
            return;
        }
        Movie m = new Movie();
        m.setTitle(title);
        m.setSynopsis(synopsis);
        m.setDurationMinutes(minutes);
        m.setRating(rating);
        m.setGenre(genre);
        m.setDirector(director);
        m.setCastMembers(castMembers);
        m.setPosterUrl(posterUrl);
        m.setActive(true);
        movieRepository.save(m);
    }

    private void seedRooms() {
        for (String name : ROOMS) {
            if (roomRepository.findByName(name).isPresent()) {
                continue;
            }
            Room room = new Room();
            room.setName(name);
            room.setRowCount(ROWS);
            room.setColumnCount(COLUMNS);
            room = roomRepository.save(room);

            List<Seat> seats = new ArrayList<>();
            for (int r = 0; r < ROWS; r++) {
                String label = String.valueOf((char) ('A' + r));
                for (int n = 1; n <= COLUMNS; n++) {
                    Seat seat = new Seat();
                    seat.setRoom(room);
                    seat.setRowLabel(label);
                    seat.setSeatNumber(n);
                    seats.add(seat);
                }
            }
            seatRepository.saveAll(seats);
        }
    }
}