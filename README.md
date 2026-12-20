<div align="center">

# Programming Foundations

**Study exercises in C, Java and SQL, from my first year in Systems Analysis and Development.**

<img src="https://img.shields.io/badge/C-011356?style=flat-square&logo=c&logoColor=16E6FF" alt="C">
<img src="https://img.shields.io/badge/Java-011356?style=flat-square&logo=openjdk&logoColor=16E6FF" alt="Java">
<img src="https://img.shields.io/badge/MySQL-011356?style=flat-square&logo=mysql&logoColor=16E6FF" alt="MySQL">

</div>

## About

These are study exercises, written between August and October 2025. They used to live in nine separate repositories, and I brought them together here to keep them easy to find.

For finished projects, see [ÁreaPro](https://github.com/mateusprogrid/area-pro) and [PEX Meteors](https://github.com/mateusprogrid/pex-meteors-project-game).

## Contents

### C

| Folder | Topics |
| --- | --- |
| [`c/basics`](./c/basics) | Constants, input, operators, conditionals, loops, arrays and matrices |
| [`c/exercises`](./c/exercises) | Ten short problems, each with its statement in the file |
| [`c/programs`](./c/programs) | Grade average, number comparison and book registration |

### Java

| Folder | Topics |
| --- | --- |
| [`java/classes-and-attributes`](./java/classes-and-attributes) | Objects, attributes and methods |
| [`java/car-factory`](./java/car-factory) | Modeling a car as a class |
| [`java/student-grades`](./java/student-grades) | Constructor, encapsulation and the average of the two best grades |
| [`java/employee-registry`](./java/employee-registry) | Overloaded constructors, static counters and sequential IDs |

### SQL

| File | Topics |
| --- | --- |
| [`sql/customers.sql`](./sql/customers.sql) | Creating a MySQL table, inserting records and filtering with `WHERE` |

## Running the exercises

**C**, with GCC:

```bash
gcc c/exercises/ex1.c -o ex1
./ex1
```

**Java**, with a JDK:

```bash
javac -encoding UTF-8 -d out java/employee-registry/src/empresa/*.java
java -cp out empresa.GestaoEmpregados
```

**SQL**: open `sql/customers.sql` in MySQL Workbench. The script creates the `minha_loja` database and recreates the `clientes` table, so use a study environment.

Comments and program messages are in Portuguese.

---

<div align="center">

Built by **Mateus Melo** · [Portfolio](https://hub.mateusmelo.workers.dev/) · [LinkedIn](https://www.linkedin.com/in/mateus-melo-746818364/) · [GitHub](https://github.com/mateusprogrid)

</div>
