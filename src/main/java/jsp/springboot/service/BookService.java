package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.springboot.dao.BookDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;

@Service
public class BookService {
	@Autowired
	private BookDao bookDao;
	
	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
		
		ResponseStructure<Book> response = new ResponseStructure();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book Record saved");
		response.setData(bookDao.saveBook(book));
		return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.CREATED);

}
	public ResponseEntity<ResponseStructure<List<Book>>> saveAllBooks(@RequestBody List<Book> books) {
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book Records saved");
		response.setData(bookDao.saveAll(books));
		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data Fetched succesfull");
			response.setData(bookDao.getAllBooks());
			return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Book>> getBookById(Integer id) {
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		 Book book = bookDao.getBookById(id);

		    if (book == null) {
		        throw new IdNotFoundException("Id is not present in the DB");
		    }
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data Fetched succesfull");
			response.setData(bookDao.getBookById(id));
			return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.OK);
		}
	 public ResponseEntity<ResponseStructure<Book>> updateBook(Book book) {
	        Book updated = bookDao.updateBook(book);
	        if (updated == null) {
	            throw new IdNotFoundException("Id is not present in the DB");
	        }

	        ResponseStructure<Book> response = new ResponseStructure<>();
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Book updated");
	        response.setData(updated);
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    }
	  public ResponseEntity<ResponseStructure<String>> deleteBook(Integer id) {
	        ResponseStructure<String> response = new ResponseStructure<>();
	        bookDao.deleteBook(id);
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Book deleted successfully");
	        response.setData("Deleted");
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    }
	  public ResponseEntity<ResponseStructure<List<Book>>> fetchbytitle( String title)
		{
			ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Data Fetched succesfull");
				response.setData(bookDao.fetchByTitle(title));
				return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
			}	
		

public ResponseEntity<ResponseStructure<List<Book>>> fetchbytitleAndAuthor(@PathVariable String title ,String author)
{
	ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
	
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Data Fetched succesfull");
		response.setData(bookDao.fetchByTitleAndAuthor(title, author));
		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}

public ResponseEntity<ResponseStructure<List<Book>>> fetchbyPrice( double price)
{
	ResponseStructure<List<Book>> response = new ResponseStructure();
	
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Data Fetched succesfull");
		response.setData(bookDao.fetchbyPrice(price));
		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
public ResponseEntity<ResponseStructure<List<Book>>> fetchbyPrices( Double startRange,Double endRange )
{
	ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
	
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Data Fetched succesfull");
		response.setData(bookDao.fetchByPrices(startRange, endRange));
		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}

public ResponseEntity<ResponseStructure<List<Book>>> fetchbyAvailability()
{
	ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
	 
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Data Fetched succesfull");
		response.setData(bookDao.fetchbyAvailability());
		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	 
}

	 public ResponseEntity<ResponseStructure<List<Book>>> fetchbyGenre(String genre )
		{
			ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
			
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Data Fetched succesfull");
				response.setData(bookDao.fetchbyGenre(genre));
				return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
			
	
		}
	 public ResponseEntity<ResponseStructure<List<Book>>> fetchbyYear( Integer PublishedYear )
		{
			ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
			
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Data Fetched succesfull");
				response.setData(bookDao.fetchbyYear(PublishedYear));
				return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
		}
	 public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(int pageNumber, int pageSize){
		 

			ResponseStructure<Page<Book>> response = new ResponseStructure<Page<Book>>();
			
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Data Fetched succesfull");
				response.setData(bookDao.getBookByPagination(pageNumber, pageSize));
				return new ResponseEntity<ResponseStructure<Page<Book>>>(response, HttpStatus.OK);
	 }
	 public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(String feild){
		 

			ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
			
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Data Fetched succesfull");
				response.setData(bookDao.getBookBySorting(feild));
				return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	 }
	 public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(int pageNumber, int pageSize,String feild){
		 

			ResponseStructure<Page<Book>> response = new ResponseStructure<Page<Book>>();
			
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Data Fetched succesfull");
				response.setData(bookDao.getBookByPaginationAndSorting(pageNumber, pageSize,feild));
				return new ResponseEntity<ResponseStructure<Page<Book>>>(response, HttpStatus.OK);
	 }
	 
}


		
	
	

