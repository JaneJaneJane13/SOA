package th.ac.ku.eng.kps.cpe.lab2.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

// ข้อ 2.a Customer 1 คน มี PhoneNumber ได้หลายเบอร์ (one-to-many)
@XmlRootElement
public class Customer {

	private String name;
	private List<PhoneNumber> phoneNumbers;

	// ข้อ 1.b constructor สร้าง List ของ PhoneNumber
	public Customer() {
		phoneNumbers = new ArrayList<PhoneNumber>();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@XmlElement(name = "phone-number")
	public List<PhoneNumber> getPhoneNumbers() {
		return phoneNumbers;
	}

	public void setPhoneNumbers(List<PhoneNumber> phoneNumbers) {
		this.phoneNumbers = phoneNumbers;
	}
}
