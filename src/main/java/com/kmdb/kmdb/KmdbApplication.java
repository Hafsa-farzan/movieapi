package com.kmdb.kmdb;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import com.kmdb.kmdb.entities.Actor;
import com.kmdb.kmdb.entities.Genre;
import com.kmdb.kmdb.entities.Movie;
import com.kmdb.kmdb.repository.ActorRepository;
import com.kmdb.kmdb.repository.GenreRepository;
import com.kmdb.kmdb.repository.MovieRepository;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//Spring Boot scans the classpath for libraries and annotations.
@SpringBootApplication

public class KmdbApplication {
	public static void main(String[] args) {
		SpringApplication.run(KmdbApplication.class, args);
	}

	/*@Bean
    public CommandLineRunner insertData(MovieRepository movieRepository, GenreRepository genreRepository, ActorRepository actorRepository) {
        return args -> {
			//GENRES
			Genre genre1 = new Genre("Western");
			Genre genre2 = new Genre("Action");
			Genre genre3 = new Genre("Horror");
			Genre genre4 = new Genre("Science fiction");
			Genre genre5 = new Genre("Drama");
			Genre genre6 = new Genre("Thriller");
			Genre genre7 = new Genre("Comedy");
			genreRepository.save(genre1);
			genreRepository.save(genre2);
			genreRepository.save(genre3);
			genreRepository.save(genre4);
			genreRepository.save(genre5);
			genreRepository.save(genre6);
			genreRepository.save(genre7);
			//ACTORS
		Actor actor1 = new Actor("Samuel Colt", LocalDate.parse("1931-06-10"), new HashSet<>());
		Actor actor2 = new Actor("Victor Stanton", LocalDate.parse("1926-02-19"), new HashSet<>());
		Actor actor3 = new Actor("Leonardo Blake", LocalDate.parse("1944-09-01"), new HashSet<>());
		Actor actor4 = new Actor("Chris Grant", LocalDate.parse("1969-11-03"), new HashSet<>());
		Actor actor5 = new Actor("Julien Moreau", LocalDate.parse("1949-08-22"), new HashSet<>());
		Actor actor6 = new Actor("Marcus Hale", LocalDate.parse("1955-01-17"), new HashSet<>());
		Actor actor7 = new Actor("Ethan Parks", LocalDate.parse("1963-11-12"), new HashSet<>());
		Actor actor8 = new Actor("Norman Black", LocalDate.parse("1956-05-14"), new HashSet<>());
		Actor actor9 = new Actor("Leo Marsh", LocalDate.parse("1910-08-10"), new HashSet<>());
		Actor actor10 = new Actor("Daniel Cross", LocalDate.parse("1948-07-25"), new HashSet<>());
		Actor actor11 = new Actor("Graham Boyd", LocalDate.parse("1943-11-05"), new HashSet<>());
		Actor actor12 = new Actor("Logan Reeves", LocalDate.parse("1969-09-21"), new HashSet<>());
		Actor actor13 = new Actor("Eleanor Bright", LocalDate.parse("1987-06-30"), new HashSet<>());
		Actor actor14 = new Actor("Nathan Frost", LocalDate.parse("1977-03-15"), new HashSet<>());
		Actor actor15 = new Actor("Carlos Vega", LocalDate.parse("1970-01-28"), new HashSet<>());
		Actor actor16 = new Actor("Julian Hart", LocalDate.parse("1974-05-11"), new HashSet<>());
		Actor actor17 = new Actor("Ryder Knox", LocalDate.parse("1952-04-19"), new HashSet<>());
			actorRepository.save(actor1);
			actorRepository.save(actor2);
			actorRepository.save(actor3);
			actorRepository.save(actor4);
			actorRepository.save(actor5);
			actorRepository.save(actor6);
			actorRepository.save(actor7);
			actorRepository.save(actor8);
			actorRepository.save(actor9);
			actorRepository.save(actor10);
			actorRepository.save(actor11);
			actorRepository.save(actor12);
			actorRepository.save(actor13);
			actorRepository.save(actor14);
			actorRepository.save(actor15);
			actorRepository.save(actor16);
			actorRepository.save(actor17);
            //MOVIES
Movie movie1 = new Movie("Echoes of the West" , 1964, 132, new HashSet<>(Arrays.asList(actor1, actor2)), new HashSet<>(Arrays.asList(genre1)));
Movie movie2 = new Movie("Dust and Redemption" , 1993, 130, new HashSet<>(Arrays.asList(actor1)), new HashSet<>(Arrays.asList(genre1)));
Movie movie3 = new Movie("Shadows of Crime" , 1991, 145, new HashSet<>(Arrays.asList(actor3)), new HashSet<>(Arrays.asList(genre6)));
Movie movie4 = new Movie("Silent Guardian" , 1995, 110, new HashSet<>(Arrays.asList(actor5)), new HashSet<>(Arrays.asList(genre2, genre5)));
Movie movie5 = new Movie("Empire of Lies" , 2006, 176, new HashSet<>(Arrays.asList(actor6)), new HashSet<>(Arrays.asList(genre2, genre6)));
Movie movie6 = new Movie("Steelheart" , 2022, 92, new HashSet<>(Arrays.asList(actor7)), new HashSet<>(Arrays.asList(genre2, genre6)));
Movie movie7 = new Movie("Fogbound" , 2020, 110, new HashSet<>(Arrays.asList(actor8)), new HashSet<>(Arrays.asList(genre3, genre4)));
Movie movie8 = new Movie("The Forgotten Mirror" , 2024, 132, new HashSet<>(Arrays.asList(actor8)), new HashSet<>(Arrays.asList(genre3, genre4)));
Movie movie9 = new Movie("Ghost Ridge" , 1974, 105, new HashSet<>(Arrays.asList(actor1, actor9)), new HashSet<>(Arrays.asList(genre1, genre3)));
Movie movie10 = new Movie("Quake Valley" , 1991, 96, new HashSet<>(Arrays.asList(actor10, actor11)), new HashSet<>(Arrays.asList(genre3, genre7)));
Movie movie11 = new Movie("Prison Breakout" , 1980, 112, new HashSet<>(Arrays.asList(actor1, actor11)), new HashSet<>(Arrays.asList(genre6, genre2)));
Movie movie12 = new Movie("Dusk Reaper" , 2003, 131, new HashSet<>(Arrays.asList(actor12)), new HashSet<>(Arrays.asList(genre2, genre3)));
Movie movie13 = new Movie("Mutant Rise" , 2001, 104, new HashSet<>(Arrays.asList(actor12)), new HashSet<>(Arrays.asList(genre2, genre4)));
Movie movie14 = new Movie("Quantum Pulse" , 2006, 125, new HashSet<>(Arrays.asList(actor13)), new HashSet<>(Arrays.asList(genre2, genre4)));
Movie movie15 = new Movie("Agents of Time" , 2013, 106, new HashSet<>(Arrays.asList(actor4)), new HashSet<>(Arrays.asList(genre2, genre4, genre7)));
Movie movie16 = new Movie("Theory of Collapse" , 2023, 180, new HashSet<>(Arrays.asList(actor14)), new HashSet<>(Arrays.asList(genre5)));
Movie movie17 = new Movie("Steps to Tomorrow" , 2007, 117, new HashSet<>(Arrays.asList(actor4)), new HashSet<>(Arrays.asList(genre5)));
Movie movie18 = new Movie("Shattered Peace" , 2008, 122, new HashSet<>(Arrays.asList(actor15)), new HashSet<>(Arrays.asList(genre5, genre6)));
Movie movie19 = new Movie("The Composer’s Silence" , 2001, 150, new HashSet<>(Arrays.asList(actor16)), new HashSet<>(Arrays.asList(genre5)));
Movie movie20 = new Movie("Fast Lane Revenge" , 2006, 127, new HashSet<>(Arrays.asList(actor17)), new HashSet<>(Arrays.asList(genre5, genre6, genre7)));
Movie movie21 = new Movie("Crimson Horizon" , 1966, 120, new HashSet<>(Arrays.asList(actor2)), new HashSet<>(Arrays.asList(genre1)));
Movie movie22 = new Movie("Scarlet Vendetta" , 2011, 117, new HashSet<>(Arrays.asList(actor5)), new HashSet<>(Arrays.asList(genre2, genre5, genre6)));

			movieRepository.save(movie1);
			movieRepository.save(movie2);
			movieRepository.save(movie3);
			movieRepository.save(movie4);
			movieRepository.save(movie5);
			movieRepository.save(movie6);
			movieRepository.save(movie7);
			movieRepository.save(movie8);
			movieRepository.save(movie9);
			movieRepository.save(movie10);
			movieRepository.save(movie11);
			movieRepository.save(movie12);
			movieRepository.save(movie13);
			movieRepository.save(movie14);
			movieRepository.save(movie15);
			movieRepository.save(movie16);
			movieRepository.save(movie17);
			movieRepository.save(movie18);
			movieRepository.save(movie19);
			movieRepository.save(movie20);
			movieRepository.save(movie21);
			movieRepository.save(movie22);
        };
    }*/

}
