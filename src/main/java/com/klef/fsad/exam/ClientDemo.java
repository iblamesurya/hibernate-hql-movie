package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {
        try (SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory()) {
            int movieId = insertMovie(sessionFactory);
            updateMovieNameAndStatusById(sessionFactory, movieId, "Interstellar Re-Release", "BLOCKBUSTER");
            displayMovies(sessionFactory);
        }
    }

    private static int insertMovie(SessionFactory sessionFactory) {
        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            Movie movie = new Movie(
                    "Interstellar",
                    LocalDate.of(2014, 11, 7),
                    "AVAILABLE",
                    "Science Fiction",
                    "Christopher Nolan",
                    169,
                    8.7
            );

            session.persist(movie);
            transaction.commit();

            System.out.println("Movie inserted successfully with ID: " + movie.getId());
            return movie.getId();
        } catch (RuntimeException exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    private static void updateMovieNameAndStatusById(SessionFactory sessionFactory, int id,
                                                     String name, String status) {
        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            MutationQuery query = session.createMutationQuery(
                    "update Movie set name = ?1, status = ?2 where id = ?3"
            );
            query.setParameter(1, name);
            query.setParameter(2, status);
            query.setParameter(3, id);

            int rowsUpdated = query.executeUpdate();
            transaction.commit();

            System.out.println("Rows updated using HQL positional parameters: " + rowsUpdated);
        } catch (RuntimeException exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    private static void displayMovies(SessionFactory sessionFactory) {
        try (Session session = sessionFactory.openSession()) {
            List<Movie> movies = session
                    .createQuery("from Movie order by id", Movie.class)
                    .getResultList();

            System.out.println("Movie records in database:");
            movies.forEach(System.out::println);
        }
    }
}
