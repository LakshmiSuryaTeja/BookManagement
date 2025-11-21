@RestController
@RequestMapping("/api")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    //Get list of all books
    @GetMapping("/books")
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    //Get single book with its author name
    @GetMapping("/books/{id}")
    public ResponseEntity<?> getBookWithAuthor(@PathVariable Long id) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> response = new HashMap<>();
        response.put("bookName", book.get().getName());
        response.put("authorName", book.get().getAuthor().getTitle());

        return ResponseEntity.ok(response);
    }

    //Get author with list of books
    @GetMapping("/authors/{id}")
    public ResponseEntity<?> getAuthorWithBooks(@PathVariable Long id) {
        Optional<Author> author = authorRepository.findById(id);
        if (author.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(author.get());
    }
}