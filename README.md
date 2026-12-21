# SOA

งานแล็บวิชา SOA แต่ละแล็บอยู่ในโฟลเดอร์ของตัวเอง (Maven project เปิดด้วย Eclipse ได้)

| แล็บ | โฟลเดอร์ | เรื่อง |
|---|---|---|
| Lab 1 | [Dom4j](Dom4j) | XML ด้วย Dom4j: สร้าง อ่าน ค้นหา (XPath) และแปลง BookStore เป็น XML |
| Lab 2 | [XMLSchema](XMLSchema), [CSharpXSD](CSharpXSD) | XML Schema ด้วย JAXB: Customer 1 คนมี PhoneNumber หลายเบอร์, สร้าง XML/XSD, อ่าน XML กลับเป็น object, ทดสอบกับ C# |

## เปิดใน Eclipse
File > Import > Maven > Existing Maven Projects แล้วเลือกโฟลเดอร์ของแล็บ (หรือโฟลเดอร์ SOA ทั้งหมด)

## Lab 2: ลำดับการรัน (ใน Eclipse กด Run As > Java Application)
ไฟล์ทั้งหมดจะถูกสร้างในโฟลเดอร์ `XMLSchema`

1. `Main` สร้าง `customer-jaxb.xml` (ข้อ 1.d, 3)
2. `MainXSD` สร้าง `customer.xsd` (ข้อ 4)
3. `JAXBGenerateObject` อ่าน XML กลับมาเป็น object แล้วพิมพ์ชื่อและเบอร์ (ข้อ 5)
4. `ValidateXML` (ตัวช่วย ไม่อยู่ในใบแล็บ) ตรวจ XML กับ XSD ในเครื่อง แทนเว็บ validator

## Lab 2 ข้อ 6: C# บน Mac
Developer Command Prompt และ `xsd.exe` มีแค่บน Windows (มากับ Visual Studio)
บน Mac ใช้ .NET SDK แทน: ติดตั้งจาก https://dotnet.microsoft.com/download หรือ `brew install --cask dotnet-sdk`

```
cd CSharpXSD
dotnet run
```

ผลที่ได้:
```
Jane Doe
12345
222
```

`CSharpXSD/customer.cs` คือคลาสแบบเดียวกับที่ `xsd /c customer.xsd /n:ConsoleApplication11` สร้างให้บน Windows
ถ้าทำบน Windows ตามใบแล็บ ให้เปิด Developer Command Prompt for VS แล้ว `cd` ไปที่โฟลเดอร์ `XMLSchema` และรัน `xsd /c customer.xsd /n:ConsoleApplication11`
