package jsp.springboot.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.repository.BookRepository;
import jsp.springboot.service.BookService;
@RestController
@RequestMapping("library/book")
public class BookController {
	@Autowired
	private BookService bookService;
	// save single book record....
	@PostMapping
	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
		return bookService.saveBook(book);
		
		
	}
	// Save multiple book records....
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Book>>> saveAllBooks(@RequestBody List<Book> books) {
		
		return bookService.saveAllBooks(books);
	}
	
	@GetMapping
	//get all books records.....
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
		
			return bookService.getAllBooks();
		}
	
	@GetMapping("/{id}")
	// get book records based on id ....
	public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable Integer id) {
		return bookService.getBookById(id);
	}
	@PutMapping
    public ResponseEntity<ResponseStructure<Book>> updateBook(@RequestBody Book book) {
        return bookService.updateBook(book);
	}

	 @DeleteMapping("/{id}")
	    public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable Integer id) {
	        return bookService.deleteBook(id);
	    }
//	//1
	@GetMapping("/title/{title}")
	public ResponseEntity<ResponseStructure<List<Book>>> fetchbytitle(@PathVariable String title)
	{
		return bookService.fetchbytitle(title);	
	}
//	//2
	@GetMapping("/title/author/{title}/{author}")
	public ResponseEntity<ResponseStructure<List<Book>>> fetchbytitleAndAuthor(@PathVariable String title ,@PathVariable String author)
	{
	return bookService.fetchbytitleAndAuthor(title, author);	
	}
	//3
		@GetMapping("/price/{price}")
		public ResponseEntity<ResponseStructure<List<Book>>> fetchbyPrice(@PathVariable double price)
		{
		return bookService.fetchbyPrice(price);
		}
			
//		//4
			@GetMapping("/price-range/{startRange}/{endRange}")
			public ResponseEntity<ResponseStructure<List<Book>>> fetchbyPrices(@PathVariable Double startRange,@PathVariable Double endRange )
			{
				
				return bookService.fetchbyPrices(startRange, endRange);
	}
			@GetMapping("/query")
			public ResponseEntity<ResponseStructure<List<Book>>> fetchbyAvailability()
			{
				return bookService.fetchbyAvailability();
			}
			
			@GetMapping("/genre/{genre}")
			public ResponseEntity<ResponseStructure<List<Book>>> fetchbyGenre(@PathVariable  String genre )
			{
				return bookService.fetchbyGenre(genre);
			}
			@GetMapping("/publishedYear/{year}")
			public ResponseEntity<ResponseStructure<List<Book>>> fetchbyYear( @PathVariable("year") Integer publishedYear) {

			    return bookService.fetchbyYear(publishedYear);
			}


			@GetMapping("/page/{pageNumber}/{pageSize}")
			public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(@PathVariable  Integer pageNumber,  @PathVariable  Integer pageSize)
			{
			return bookService.getBookByPagination(pageNumber, pageSize);
			}
			@GetMapping("/sort/{feild}")
			public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(@PathVariable String feild){
				return bookService.getBookBySorting(feild);
			}
			@GetMapping("/page/sort/{pageNumber}/{pageSize}/{feild}")
			 public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(@PathVariable  Integer pageNumber,  @PathVariable  Integer pageSize,@PathVariable String feild)
			{
				return bookService.getBookByPaginationAndSorting(pageNumber,pageSize, feild);
}
}

