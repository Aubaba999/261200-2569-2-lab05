# AI Log: Lab 05 Implement RPG Characters & Accessories

- **วิชา:** 261200 Object-Oriented Programming (lec05: Inheritance)
- **เครื่องมือ AI:** Claude (Anthropic)
- **วันที่ใช้งาน:** 5 ถึง 7 ธันวาคม 2026
- **จุดประสงค์:** ช่วยเขียนโค้ด Java จาก interface ที่ออกแบบไว้ใน Lab 04 (Character_3.pdf), อธิบายโค้ดและแนวคิด และช่วยตั้งค่าโปรเจกต์ใน IntelliJ

## บันทึกการใช้งาน

| # | วันที่ | สิ่งที่ถาม AI | สิ่งที่ AI ตอบหรือทำ |
| --- | --- | --- | --- |
| 1 | 5 ธ.ค. | ส่งโจทย์ Lab 05 และไฟล์ Character_3.pdf (งาน Lab 04) | เขียนโค้ด 18 ไฟล์: interface 7 ตัวตาม Lab 04, class `Stats`, abstract class `BaseCharacter`, `BaseSpellCaster`, `BaseAccessory` (เพื่อไม่ให้โค้ดซ้ำ), class ตัวละครและ accessory อย่างละ 3 ตัว และ `Lab05` ที่มี `main` จากนั้น compile และรันทดสอบ |
| 2 | 5 ธ.ค. | ขอโค้ดในแชตเพื่อก็อปไปวางเอง | ส่งโค้ดครบทุกไฟล์ในแชต |
| 3 | 5 ธ.ค. | ถามว่า class Base ไม่ได้วางแผนไว้ใน Lab 04 จะเป็นไรไหม | อธิบายว่า interface ยังตรงกับ Lab 04 และ Base class เป็นส่วนของการ implement เพื่อทำตามข้อ "avoid duplicate code" |
| 4 | 5 ธ.ค. | ถามโครงสร้างของ class | วาดไดอะแกรมแสดงว่า class ไหน extends ตัวไหน และ implements interface อะไร |
| 5 | 5 ธ.ค. | ถามว่า `BaseCharacter` implement มาจาก `Character` ใช่ไหม | ยืนยัน และอธิบายว่า class ลูกได้เมธอดทั้งหมดผ่าน `extends` |
| 6 | 5 ธ.ค. | ส่งรูปโปรเจกต์ IntelliJ ถามว่าใน `src` มี main ที่เดียวใช่ไหม | ยืนยัน แบ่งไฟล์เป็น interface, abstract class และ class และเตือนว่าโฟลเดอร์ `src` อยู่ใน `.idea` ผิดที่ |
| 7 | 5 ธ.ค. | ถามความต่างของ New Module กับ New File | อธิบาย และแนะนำให้ใช้ New → Java Class |
| 8 | 5 ธ.ค. | ถามว่าควรแยกโฟลเดอร์ตาม interface/class หรือ character/accessory | แนะนำให้แยกตาม character/accessory ถ้าจะแยก ทดสอบแล้วพบว่าต้องเพิ่ม `import character.Character;` เพราะชื่อชนกับ `java.lang.Character` |
| 9 | 5 ธ.ค. | ถามว่า package กับ folder เหมือนกันไหม | อธิบายความเหมือนและความต่าง |
| 10 | 5 ธ.ค. | ถามว่าไอคอน C เส้นประคือ abstract ใช่ไหม | ยืนยัน และอธิบายไอคอนอื่นใน IntelliJ |
| 11 | 5 ธ.ค. | ขอคำอธิบายโค้ดทุกไฟล์อย่างละเอียด | อธิบายทีละไฟล์ พร้อมพื้นฐานใหม่ เช่น constructor, `this`, `super`, `@Override`, `final`, `static` และ cast |
| 12 | 7 ธ.ค. | ขอลดโค้ดลง แต่ให้ยังตามโครงสร้าง Lab 04 | ลดเหลือ 16 ไฟล์ (249 บรรทัด) โดยเก็บ `BaseCharacter` ไว้ตัวเดียว, ให้ accessory implements interface ตรงๆ, เปลี่ยน `Stats` เป็น `record` และใช้ pattern matching `instanceof` จากนั้นรันทดสอบ |
| 13 | 7 ธ.ค. | ให้เปลี่ยนชื่อตัวละครเป็น Asta, Uno, Rill | แก้ชื่อใน `Lab05` แล้วรันทดสอบ |
| 14 | 7 ธ.ค. | ถามว่าโค้ดเวอร์ชันเก่ากับใหม่ต่างกันยังไง | เปรียบเทียบข้อดีข้อเสียของสองเวอร์ชัน |
| 15 | 7 ธ.ค. | ถามว่าช่วง "Everyone attacks" จำเป็นไหม | อธิบายว่าลบได้ แต่ช่วงนี้ใช้แสดงเรื่อง subtyping |
| 16 | 7 ธ.ค. | ถามว่ามีโค้ด dodge ของ WingedBoots ไหม | ชี้ส่วนที่เก็บค่า (`getDodgeChance`) และส่วนที่ใช้ค่า (`takeDamage`) |

## ส่วนที่ทำเอง

- ออกแบบ interface และ class ใน Lab 04 (Character_3.pdf) ซึ่งเป็นฐานของโค้ดนี้
- สร้างโปรเจกต์ใน IntelliJ จัดโฟลเดอร์ `src` สร้างไฟล์และวางโค้ดเอง
- ตั้งชื่อตัวละคร (Asta, Uno, Rill) และเลือกให้ลดโค้ดลงตามโครงสร้าง Lab 04
- เลือกเวอร์ชันโค้ดที่ส่ง: (กรอกเอง: เวอร์ชันเต็ม 18 ไฟล์ หรือเวอร์ชันย่อ 16 ไฟล์)

## ส่วนที่นำมาจาก AI

- โค้ด implementation ทั้งหมด ได้แก่ `Stats`, `BaseCharacter`, class ตัวละคร, class accessory และ `Lab05`
- แนวคิดการใช้ abstract class เพื่อไม่ให้โค้ดซ้ำ
- คำอธิบายแนวคิด Java เช่น package, access modifier, `record` และ pattern matching
