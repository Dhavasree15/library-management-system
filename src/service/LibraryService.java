package service;

import dao.BookDao;
import dao.Database;
import dao.MemberDao;
import model.Book;
import model.Member;

import java.util.List;

public class LibraryService {
    private static final int MAX_BOOKS_PER_MEMBER = 3;

    private final BookDao bookDao = new BookDao();
    private final MemberDao memberDao = new MemberDao();

    public LibraryService() {
        Database.init(); // make sure the tables exist
    }

    public void addBook(int id, String title, String author) {
        if (bookDao.findById(id) != null) {
            throw new IllegalArgumentException("Book id already exists.");
        }
        bookDao.add(new Book(id, title, author));
    }

    public void addMember(int id, String name) {
        if (memberDao.findById(id) != null) {
            throw new IllegalArgumentException("Member id already exists.");
        }
        memberDao.add(new Member(id, name));
    }

    public void issueBook(int bookId, int memberId) {
        Book book = bookDao.findById(bookId);
        Member member = memberDao.findById(memberId);

        if (book == null) throw new IllegalArgumentException("Book not found.");
        if (member == null) throw new IllegalArgumentException("Member not found.");
        if (book.isIssued()) throw new IllegalStateException("Book is already issued.");
        if (bookDao.countIssuedTo(memberId) >= MAX_BOOKS_PER_MEMBER) {
            throw new IllegalStateException("Member has reached the limit of "
                    + MAX_BOOKS_PER_MEMBER + " books.");
        }

        bookDao.setIssuedTo(bookId, memberId);
    }

    public void returnBook(int bookId, int memberId) {
        Book book = bookDao.findById(bookId);
        Member member = memberDao.findById(memberId);

        if (book == null) throw new IllegalArgumentException("Book not found.");
        if (member == null) throw new IllegalArgumentException("Member not found.");
        if (!Integer.valueOf(memberId).equals(book.getIssuedTo())) {
            throw new IllegalStateException("This member did not borrow this book.");
        }

        bookDao.setIssuedTo(bookId, null);
    }

    public List<Book> searchByTitle(String keyword) {
        return bookDao.searchByTitle(keyword);
    }

    public List<Book> getAllBooks() {
        return bookDao.findAll();
    }
}