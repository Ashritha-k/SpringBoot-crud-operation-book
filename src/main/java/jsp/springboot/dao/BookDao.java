package jsp.springboot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.repository.BookRepository;

@Repository
public class BookDao {
	@Autowired
	private BookRepository bookRepository;
	
	public Book saveBook(Book book)
	{
		return bookRepository.save(book);
	}
	 public List<Book> saveAll(List<Book> books) {
	        return bookRepository.saveAll(books);
	    }
	 public List<Book> getAllBooks(){
		 List<Book> books = bookRepository.findAll();
			if (books.isEmpty())
				{
				throw new  NoRecordAvailableException("No records present in DB");
			}
			else return bookRepository.findAll();
	 }
	 public Book getBookById(Integer id) {
	
			Optional<Book> opt = bookRepository.findById(id);
			if (opt.isPresent()) {
				return opt.get();
			}
			else return null;
	 } 
	 public Book updateBook(Book book) {
	        if (book.getId() == null) {
	            throw new IdNotFoundException("Id must be provided");
	        }
	        Optional<Book> opt = bookRepository.findById(book.getId());
	        if (opt.isPresent()) {
	            return bookRepository.save(book);
	        }
	        throw new IdNotFoundException("Id not found");
	    }
	 public void deleteBook(Integer id) {
	        Optional<Book> opt = bookRepository.findById(id);
	        if (opt.isPresent()) {
	            bookRepository.deleteById(id);
	        } else {
	            throw new IdNotFoundException("Id not found");
	        }
	    }

	   public List<Book> fetchByTitle(String title)
	   {
		   List<Book> books = bookRepository.findByTitle(title);
		   if (books.isEmpty())
			{
				throw new  NoRecordAvailableException("No records present in DB");
		} 
		   else   return books;
	   }
	   public List<Book> fetchByTitleAndAuthor(String title,String author)
	   {
		   List<Book> books = bookRepository.findByTitleAndAuthor(title, author);
			if (books.isEmpty())
				{
				throw new  NoRecordAvailableException("No records present in DB");
			} else 
				return books;
			
	   }
	   public List<Book> fetchbyPrice(Double price){
		   List<Book> books = bookRepository.findByPriceGreaterThan(price);
			if (books.isEmpty())
				{
				throw new  NoRecordAvailableException("No records present in DB");
			} else return books;
	   }

public List<Book> fetchByPrices(double startRange, double endRange)
{
	List<Book> books = bookRepository.findByPriceBetween(startRange,endRange);
	if (books.isEmpty())
		{
		throw new  NoRecordAvailableException("No records present in DB");
	} else return books;
	
}

public List<Book>  fetchbyAvailability()
{
	List<Book> books = bookRepository.getByAvilability();
	if (books.isEmpty())
		{
		throw new  NoRecordAvailableException("No records present in DB");
	} else return books;
	 
}
public List<Book>fetchbyGenre(String genre)
{
	List<Book> books = bookRepository.getByGenere(genre);
	if (books.isEmpty())
		{
		throw new  NoRecordAvailableException("No records present in DB");
	} else return books;
}
public List<Book> fetchbyYear( Integer PublishedYear )
{
	List<Book> books = bookRepository.getByPublishedYear(PublishedYear);
	if (books.isEmpty())
		{
		throw new  NoRecordAvailableException("No records present in DB");
	} else return books;
	
}

public Page<Book> getBookByPagination(int PageNumber, int pageSize)
{
	Page<Book> page =bookRepository.findAll(PageRequest.of(PageNumber, pageSize));
	if(page.isEmpty())
	{
		throw  new NoRecordAvailableException("No record Present in the Database");
		
	}
	else return page;
	
}
public List<Book> getBookBySorting(String field){
	
	List<Book> books =bookRepository.findAll(Sort.by(field).ascending());
	if(books.isEmpty())
	{
		throw new NoRecordAvailableException("No Record Avilable in the Database");
		
	}
	else return books;
	
}
public Page<Book> getBookByPaginationAndSorting(int pN,int pS,String field){
	
 Page<Book> pages= bookRepository.findAll(PageRequest.of(pN, pS, Sort.by(field).descending() ));
 if(pages.isEmpty())
 {
	 throw  new NoRecordAvailableException("No Record Avilable in the Database");
 }
 else return pages;
}
}
