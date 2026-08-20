package hibernatecrudservice.services;

import hibernatecrudservice.DatabaseException;
import hibernatecrudservice.data.Ticket;
import jakarta.persistence.RollbackException;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class TicketCrudService implements ICrudService<Ticket, Long> {
    @Override
    public Long create(Ticket ticket) throws DatabaseException {
        validateTicket(ticket);

        try (Session session = HibernateUtil.getInstance().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(ticket);
            transaction.commit();
            return ticket.getId();
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        } catch (RollbackException e) {
            throw new DatabaseException("Transaction commit error: " + e.getMessage(), e);
        }
    }

    @Override
    public Ticket read(Long id) throws DatabaseException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            return session.find(Ticket.class, id);
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        }
    }

    public List<Ticket> findAll() throws DatabaseException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            Query<Ticket> query = session.createQuery("from ticket", Ticket.class);
            return query.list();
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        }
    }

    public List<Ticket> findByCreatedAt(LocalDate date) throws DatabaseException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            Query<Ticket> query = session.createQuery("from ticket where createdAt = :date", Ticket.class);
            query.setParameter("date", date);
            return query.list();
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        }
    }

    public List<Ticket> findByClientId(Long id) throws DatabaseException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            Query<Ticket> query = session.createQuery("from ticket where client.id = :id", Ticket.class);
            query.setParameter("id", id);
            return query.list();
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        }
    }

    public List<Ticket> findByFromPlanet(String id) throws DatabaseException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            Query<Ticket> query = session.createQuery("from ticket where fromPlanet.id = :id", Ticket.class);
            query.setParameter("id", id);
            return query.list();
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        }
    }

    public List<Ticket> findByToPlanet(String id) throws DatabaseException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            Query<Ticket> query = session.createQuery("from ticket where toPlanet.id = :id", Ticket.class);
            query.setParameter("id", id);
            return query.list();
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(Ticket ticket) throws DatabaseException {
        validateTicket(ticket);

        try (Session session = HibernateUtil.getInstance().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.merge(ticket);
            transaction.commit();
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        } catch (RollbackException e) {
            throw new DatabaseException("Transaction commit error: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Ticket ticket) throws DatabaseException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.remove(ticket);
            transaction.commit();
        } catch (HibernateException e) {
            throw new DatabaseException("Hibernate error: " + e.getMessage(), e);
        } catch (RollbackException e) {
            throw new DatabaseException("Transaction commit error: " + e.getMessage(), e);
        }
    }

    private void validateTicket(Ticket ticket) {
        if (ticket.getClient() == null || ticket.getFromPlanet() == null || ticket.getToPlanet() == null) {
            throw new IllegalArgumentException("Fields 'client', 'fromPlanet' or 'toPlanet' mustn't be null");
        }
    }
}
