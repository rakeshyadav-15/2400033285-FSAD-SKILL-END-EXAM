# HibernateSupplierProject

A Maven-based Hibernate project that demonstrates CRUD operations on a `Supplier` entity using Hibernate ORM and MySQL.

---

## Project Structure

```
HibernateSupplierProject/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/klef/fsad/exam/
        │       ├── Supplier.java       ← Entity class
        │       └── ClientDemo.java     ← Demo client (Insert + Update)
        └── resources/
            └── hibernate.cfg.xml       ← Hibernate configuration
```

---

## Entity: `Supplier`

| Column              | Java Field    | Type        | Notes                  |
|---------------------|---------------|-------------|------------------------|
| `supplier_id`       | `id`          | `int`       | Primary key, auto-gen  |
| `supplier_name`     | `name`        | `String`    | Required               |
| `supplier_description` | `description` | `String` |                        |
| `supplier_date`     | `date`        | `LocalDate` |                        |
| `supplier_status`   | `status`      | `String`    | Active / Inactive etc. |
| `supplier_email`    | `email`       | `String`    |                        |
| `supplier_phone`    | `phone`       | `String`    |                        |
| `supplier_location` | `location`    | `String`    |                        |

---

## Operations in `ClientDemo`

| # | Method | Description |
|---|--------|-------------|
| I | `insertSupplier()` | Inserts a new `Supplier` record and prints the auto-generated ID |
| II | `updateSupplier(id, newName, newStatus)` | Loads the supplier by ID and updates `name` and `status` |

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java | 11+     |
| Maven | 3.6+   |
| MySQL | 8.x    |

---

## Setup & Run

### 1. Create the Database

```sql
CREATE DATABASE IF NOT EXISTS fsadendexam;
```

> The `hibernate.cfg.xml` uses `createDatabaseIfNotExist=true`, so Hibernate will create it automatically if your MySQL user has the privilege.

### 2. Configure Database Credentials

Edit `src/main/resources/hibernate.cfg.xml`:

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">root</property>
```

Replace `root` / `root` with your actual MySQL username and password.

### 3. Build the Project

```bash
mvn clean package
```

### 4. Run the Demo

```bash
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

---

## Expected Console Output

```
=================================================
  Hibernate Supplier Demo – fsadendexam
=================================================

[Operation I] Inserting a new Supplier record...

-----------------------------------------------
  INSERT SUCCESSFUL
  New Supplier ID : 1
  Record          : Supplier { id=1, name='Tech Supplies Pvt Ltd', ... }
-----------------------------------------------

[Operation II] Updating Supplier with ID = 1...

Before Update: Supplier { id=1, name='Tech Supplies Pvt Ltd', status='Active', ... }
-----------------------------------------------
  UPDATE SUCCESSFUL
  After  Update : Supplier { id=1, name='Tech Supplies Global Ltd', status='Inactive', ... }
-----------------------------------------------

=================================================
  Demo Complete.
=================================================
```

---

## Key Hibernate Concepts Demonstrated

- **Session** – used to open a connection to the database
- **Transaction** – wraps each operation for atomicity
- **`session.save()`** – persists a transient object (INSERT)
- **`session.get()`** – loads a persistent object by primary key
- **Dirty checking** – Hibernate auto-detects field changes on a persistent object and issues an UPDATE on `commit()`
- **`@GeneratedValue(strategy = GenerationType.IDENTITY)`** – lets the database auto-increment the primary key

---

## Package

```
com.klef.fsad.exam
```
