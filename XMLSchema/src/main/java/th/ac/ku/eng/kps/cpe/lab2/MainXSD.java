package th.ac.ku.eng.kps.cpe.lab2;

import java.io.File;
import java.io.IOException;

import javax.xml.transform.Result;
import javax.xml.transform.stream.StreamResult;

import org.xml.sax.SAXException;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.SchemaOutputResolver;
import th.ac.ku.eng.kps.cpe.lab2.model.Customer;

// ข้อ 4: สร้างไฟล์ customer.xsd จากคลาส Customer
public class MainXSD {

	public static void main(String[] args) throws JAXBException, SAXException, IOException {

		JAXBContext jaxbContext = JAXBContext.newInstance(Customer.class);
		SchemaOutputResolver sor = new SchemaOutputResolver() {

			public Result createOutput(String namespaceURI, String suggestedFileName) throws IOException {
				File file = new File("customer.xsd");
				StreamResult result = new StreamResult(file);
				result.setSystemId(file.toURI().toURL().toString());
				return result;
			}

		};
		jaxbContext.generateSchema(sor);
		System.out.println("Created customer.xsd");
	}
}
