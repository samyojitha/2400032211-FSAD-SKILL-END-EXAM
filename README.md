# 📄 Invoice Spring Boot Application
## Package: com.klef.fsad.exam | DB: fsadendexam

---

## ✅ Project Structure

```
src/main/java/com/klef/fsad/exam/
├── ExamApplication.java          ← Main class (Run this!)
├── model/
│   └── Invoice.java              ← Entity class
├── repository/
│   └── InvoiceRepository.java    ← JPA Repository
├── service/
│   └── InvoiceService.java       ← Business Logic
└── controller/
    └── InvoiceController.java    ← REST API Endpoints

src/main/resources/
└── application.properties        ← DB config (update password!)
```

---

## ⚙️ Setup Steps

### 1. Create MySQL Database
```sql
CREATE DATABASE fsadendexam;
```

### 2. Update application.properties
Change the password to YOUR MySQL password:
```
spring.datasource.password=YOUR_PASSWORD_HERE
```

### 3. Import in Eclipse
- File → Import → Existing Maven Projects
- Browse to this folder → Finish
- Right-click project → Maven → Update Project

### 4. Run the App
- Right-click `ExamApplication.java` → Run As → Java Application

---

## 🔥 Postman API Testing

### ➕ POST - Add Invoice
- **Method:** POST
- **URL:** `http://localhost:8080/api/invoices/add`
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
  "invoiceId": "INV001",
  "name": "Office Supplies",
  "date": "2024-05-02",
  "status": "PAID",
  "amount": 1500.00,
  "customerName": "John Doe",
  "description": "Monthly office supplies purchase"
}
```

---

### 📋 GET - All Invoices
- **Method:** GET
- **URL:** `http://localhost:8080/api/invoices/all`

---

### 🔍 GET - Invoice by ID
- **Method:** GET
- **URL:** `http://localhost:8080/api/invoices/INV001`

---

### 📊 GET - Invoices by Status
- **Method:** GET
- **URL:** `http://localhost:8080/api/invoices/status/PAID`

---

## 📦 Push to GitHub

```bash
git init
git add .
git commit -m "Invoice Spring Boot App - FSAD Exam"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/invoice-app.git
git push -u origin main
```

---

## ✅ Exam Checklist
- [x] Package: `com.klef.fsad.exam`
- [x] Database: `fsadendexam`
- [x] Invoice ID provided manually (NOT auto-generated)
- [x] Invoice ID is NOT NULL
- [x] POST - Add Invoice
- [x] GET - Retrieve Invoice(s)
- [x] Model, Repository, Service, Controller all created
- [x] application.properties configured
