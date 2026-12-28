//------------------------------------------------------------------------------
// เทียบเท่าไฟล์ที่ได้จากคำสั่ง (บน Windows):
//   xsd /c customer.xsd /n:ConsoleApplication11
// ใช้ customer.xsd ที่สร้างจาก MainXSD.java ในโฟลเดอร์ XMLSchema
//------------------------------------------------------------------------------

using System.Xml.Serialization;

namespace ConsoleApplication11 {

    /// <remarks/>
    [System.SerializableAttribute()]
    [System.ComponentModel.DesignerCategoryAttribute("code")]
    [System.Xml.Serialization.XmlRootAttribute(Namespace="", IsNullable=false)]
    public partial class customer {

        private string nameField;

        private phoneNumber[] phonenumberField;

        /// <remarks/>
        [System.Xml.Serialization.XmlElementAttribute(Form=System.Xml.Schema.XmlSchemaForm.Unqualified)]
        public string name {
            get {
                return this.nameField;
            }
            set {
                this.nameField = value;
            }
        }

        /// <remarks/>
        [System.Xml.Serialization.XmlElementAttribute("phone-number", Form=System.Xml.Schema.XmlSchemaForm.Unqualified)]
        public phoneNumber[] phonenumber {
            get {
                return this.phonenumberField;
            }
            set {
                this.phonenumberField = value;
            }
        }
    }

    /// <remarks/>
    [System.SerializableAttribute()]
    [System.ComponentModel.DesignerCategoryAttribute("code")]
    public partial class phoneNumber {

        private string numberField;

        /// <remarks/>
        [System.Xml.Serialization.XmlElementAttribute(Form=System.Xml.Schema.XmlSchemaForm.Unqualified)]
        public string number {
            get {
                return this.numberField;
            }
            set {
                this.numberField = value;
            }
        }
    }
}
