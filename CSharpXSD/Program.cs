using System;
using System.IO;
using System.Xml.Serialization;

namespace ConsoleApplication11
{
    class Program
    {
        static void Main(string[] args)
        {
            // ใบแล็บใช้ path แบบ Windows (D:\\EclipseWorkspace\\XMLSchema\\customer-jaxb.xml)
            // ที่นี่ให้ส่ง path เป็น argument หรือใช้ไฟล์ที่อยู่ในโฟลเดอร์ XMLSchema ข้าง ๆ
            string path = args.Length > 0
                ? args[0]
                : Path.Combine("..", "XMLSchema", "customer-jaxb.xml");

            XmlSerializer serializer = new XmlSerializer(typeof(customer));
            TextReader reader = new StreamReader(path);
            customer po = (customer)serializer.Deserialize(reader);

            Console.WriteLine(po.name);
            foreach (phoneNumber p in po.phonenumber)
            {
                Console.WriteLine(p.number);
            }

            // Console.Read();  // ใบแล็บใส่ไว้ให้หน้าต่างไม่ปิดเองใน Visual Studio
        }
    }
}
