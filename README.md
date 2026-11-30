# CMSC 230: the bank on the web, in a database

Monday's bank, its accounts now kept in a database through Spring Data JPA,
for Class 27. What to do with it is on the class's page on the course site,
under Wednesday, December 2.

- `src/main/java/bank/BankWeb.java` starts it: run it from the arrow beside
  `main`, then open <http://localhost:8080/> in a browser. Every SQL statement
  the program sends is printed in IntelliJ's console.
- `Account.java` is one row of the table, `AccountRepository.java` the
  interface Spring writes the database code for, `Bank.java` the rules and
  `BankController.java` the URLs. They are yours to change.
- `Crowd.java` is a client that sends 4,000 deposits at once; run it while
  `BankWeb` runs.
- `src/test/java/bank/BankTest.java` holds the tests; yours go there too.

The first run fetches Spring Boot, Hibernate and H2, so give IntelliJ a
minute. Commit and push before you leave, as with `cmsc-230-spring`.
