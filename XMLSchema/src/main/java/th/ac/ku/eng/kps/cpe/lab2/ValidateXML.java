package th.ac.ku.eng.kps.cpe.lab2;

import java.io.File;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

// ตัวช่วย (ไม่อยู่ในใบแล็บ): ตรวจ customer-jaxb.xml กับ customer.xsd ในเครื่อง แทนเว็บ validator
public class ValidateXML {

	public static void main(String[] args) throws Exception {
		SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
		Schema schema = factory.newSchema(new File("customer.xsd"));
		Validator validator = schema.newValidator();
		validator.validate(new StreamSource(new File("customer-jaxb.xml")));
		System.out.println("customer-jaxb.xml is valid against customer.xsd");
	}
}
