# reactShoppingCartPlayWright

Simple Playwright test suite on basic product addition to cart/update product quantity in-cart/product removal from cart/addition to checkout. Addition to checkout feature seems to be non-operational (button doesn't do anything on-click, tests throw errors on that).

#Tech Requirements:

 1.Java JDK 8 or higher 
 
 2.Apache Maven 
 
 3.IntelliJ IDEA (or another IDE that supports Java and Maven)

 4. JUnit5 5.1x
    
 5. Playwright 1.54

#Setup

1. Clone this repository into IntelliJ(or other IDE) workspace folder (or wherever the project can be launched by IDE)
2. Open the IDE and open the project folder
3. Navigate to the pom.xml file and install all required dependencies for the test run
4. Run the test suite on the IDE (or mvn test in-terminal)

## Test Case List

//single product addition to shopping cart test

1.	// Test 001 -> add single product ("Sony Lens") to cart test

//multiple products addition to shopping cart test

1.	// Test 001a -> add multiple products ("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50") to cart test

//shopping cart modal product quantity update test

1.	// Test 002 -> update product ("Sony Lens") quantity test

//shopping cart modal product(s) removal tests

1.	// Test 003 -> remove single product ("Sony Lens") from cart test
2.	// Test 003a -> remove multiple products ("Canon 1500D", "Canon EOS") from cart test

//add single/multiple product(s) to checkout tests

1.	// Test 004 -> add single product ("Sony Lens") to check out test (the addition to check out has failed, test has failed)
2.	// Test 004a -> add multiple products ("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50") to check out test (the addition to check out has failed, test has failed)

