# 1.4-Testing

## 📄Exercises Level 1 and 2 of Sprint1 Task 4

### S1_T4_L1_Ex1: Sprint1 Task4 Level1 Exercice1 :
This exercise requires implementing a Java class to manage a collection of books in a library, 
followed by developing a comprehensive set of JUnit tests to verify its functionality.

**I. Java Class Requirements**

The core task is to create a class (e.g., Library) that handles a dynamic collection of books, focusing on the following capabilities:
  * Add Books: Allow adding new books to the collection.
  * Retrieve All: Provide a method to get the complete list of books.
  * Get by Position: Allow retrieving the title of a book based on its index (position) in the collection.
  * Insert at Position: Allow adding a book at a specific index.
  * Remove by Title: Implement logic to delete a book based on its title.
    
**II. JUnit Testing Requirements**

The tests must ensure the class behaves correctly under various conditions, covering:
  * Initialization: Verify the book list is not null immediately after object creation.
  * Size Confirmation: Confirm the list size is as expected after adding/removing books.
  * Content and Position: Assert that a specific book is present at its correct expected position.
  * Uniqueness: Verify that the list does not contain duplicate book titles.
  * Retrieval Integrity: Check that retrieving a book title by its position works correctly.
  * Insertion Effect: Confirm that adding a book correctly modifies the list (e.g., shifts other books).
  * Deletion Effect: Verify that removing a book decreases the list size.
  * Sorting Integrity: Ensure the list remains alphabetically sorted (by title) after additions or removals,
    implying the underlying collection or methods must maintain this order.

### S1_T4_L1_Ex2: Sprint1 Task4 Level1 Exercice2 :
This exercise has two main components:

**I. Java Class Requirements**
  
  * Create a Java class named CalculoDni to calculate the Spanish DNI (National Identity Document) letter.
  * This class must include a method that accepts the DNI number (the 8 digits) as a parameter and returns the corresponding correct letter.

**II. JUnit Testing Requirements**
  * Develop a JUnit test suite that is parameterized (using an appropriate data source) to verify the functionality of CalculoDni.
  * The test must receive an extensive data set, specifically 10 predefined DNI numbers and their expected letters, and validate the calculation's accuracy for all inputs.

### S1_T4_L1_Ex3: Sprint1 Task4 Level1 Exercice3 :
This exercise requires two steps:

**I. Java Class Requirements**
  
  * Create a Java class with a method designed to intentionally throw an ArrayIndexOutOfBoundsException.

**II. JUnit Testing Requirements**

  * Write a JUnit test to confirm the correct behavior of the method by using assertions to verify that
    the ArrayIndexOutOfBoundsException is thrown when the method is executed.

### S1_T4_L2: Sprint1 Task4 Level2:

Create the Java classes and/or the tests that prove them to demonstrate the following using AssertJ:

### Exercise 1
  * An assertion that demonstrates the value of two integer objects is equal
  * Another assertion that indicates their value is not equal.

### Exercise 2
  * An assertion that demonstrates an object reference is the same as another
  * Another assertion that indicates the references are different.

###Exercise 3
  * An assertion that indicates two arrays of integers are identical
    (i.e., contain the same elements in the same order).

### Exercise 4

**I. Java Class Requirements**

  * Create an ArrayList containing objects of several different types (you must create these objects as well).
  * Write an assertion to verify the order of the objects in the ArrayList as they were inserted.

**II. AssertJ Testing Requirements**

  * Verify that the previous list contains the objects in any order.
  * Verify that, in the previous list, one of the objects has been added only once.
  * Leave one of the elements unadded, and verify that the list does not contain this last element.

### Exercise 5
  * Create a Map and verify that it contains one of the keys you add to it.

### Exercise 6

**I. Java Class Requirements**

  * Provoke an ArrayIndexOutOfBoundsException in any class.
  
**II. AssertJ Testing Requirements**

* Create an assertion that validates that the exception is thrown when appropriate.

### Exercise 7
  * Create an empty Optional object.
  * Write the correct assertion to verify that it is indeed empty.

## 💻Technologies Used
* Java JDK 21.0.6.

## 📋Requirements
* IntelliJ

## 🛠️Installation
Clone this repository : -> [[git clone]https://github.com/FedEx8525/1.4-Testing.git

## ▶️Execution 
* Run the program in IntelliJ

## 🤝Contributions
* Review the exercises
