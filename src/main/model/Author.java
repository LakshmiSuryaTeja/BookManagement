import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @OneToMany(mappedBy = "author"", cascade = CascadeType.ALL")
    private List<Book> books;
}