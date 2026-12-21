package th.ac.ku.eng.kps.cpe.lab1.model;

import java.io.FileOutputStream;

import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

public class BookStore {

	private String isbn;
	private String title;
	private String author;
	private String catagory;
	private Integer year;
	private Byte edition;
	private Double price;

	public BookStore() {
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getCatagory() {
		return catagory;
	}

	public void setCatagory(String catagory) {
		this.catagory = catagory;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public Byte getEdition() {
		return edition;
	}

	public void setEdition(Byte edition) {
		this.edition = edition;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	/** แปลง object นี้ให้เป็นเอกสาร XML ตามรูปแบบ bookstore.xml */
	public Document toXml() {
		Document doc = DocumentHelper.createDocument();
		doc.addComment(" bookstore.xml ");
		Element bookstore = doc.addElement("bookstore");

		Element book = bookstore.addElement("book");
		book.addAttribute("ISBN", isbn);
		book.addElement("title").addText(title);
		book.addElement("author").addText(author);
		book.addElement("category").addText(catagory);
		book.addElement("year").addText(String.valueOf(year));
		book.addElement("edition").addText(String.valueOf(edition));
		book.addElement("price").addText(String.valueOf(price));
		return doc;
	}

	public static void main(String[] args) throws Exception {
		BookStore b = new BookStore();
		b.setIsbn("0123456001");
		b.setTitle("Java For Dummies");
		b.setAuthor("Tan Ah Teck");
		b.setCatagory("Programming");
		b.setYear(2009);
		b.setEdition((byte) 7);
		b.setPrice(19.99);

		Document doc = b.toXml();

		OutputFormat format = OutputFormat.createPrettyPrint();

		// แสดงผลทางหน้าจอ
		XMLWriter console = new XMLWriter(System.out, format);
		console.write(doc);
		console.flush();

		// บันทึกเป็นไฟล์ bookstore.xml
		FileOutputStream fos = new FileOutputStream("bookstore.xml");
		XMLWriter writer = new XMLWriter(fos, format);
		writer.write(doc);
		writer.flush();
		writer.close();
		fos.close();
	}
}
