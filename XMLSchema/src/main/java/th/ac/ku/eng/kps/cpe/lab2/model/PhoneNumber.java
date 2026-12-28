package th.ac.ku.eng.kps.cpe.lab2.model;

public class PhoneNumber {

	private String number;

	// ข้อ 1.c.ii constructor ไม่รับพารามิเตอร์ (JAXB ต้องใช้ตอน unmarshal)
	public PhoneNumber() {
	}

	// ข้อ 1.c.i constructor รับพารามิเตอร์ 1 ตัว
	public PhoneNumber(String number) {
		this.number = number;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}
}
