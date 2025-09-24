# Student Fee Invoice Generator (Java)

A console-based Java program that generates a student fee invoice. The program takes student details, two course entries (CRN and credit hours), calculates tuition, applies fixed fees, and prints a formatted invoice.

## How it works:
- Prompts for:
  - Student ID
  - Student name
  - Two courses in the format `CRN/creditHours`
- Parses CRNs and credit hours with `String.split("/")`.
- Uses constants:
  - Credit hour cost = `$120.25`
  - Health & ID fees = `$35.00`
- Calculates:
    total = (creditHours1 + creditHours2) * creditHourCost + healthAndIdFees
- Prints a formatted invoice with CRNs, fees per class, fees, and total.

## Example session:
Enter Student ID: 12345
Enter Full Name: Jane Doe
Enter credit hours for the first class (like 5665/3): 5665/3
Enter credit hours for the second class (like 5666/4): 5666/4

Thank you!
Fee invoice prepared for: Jane Doe
SIMPLE COLLEGE
ORLANDO, FL, 10101

Fee Invoice Prepared for:
[Jane Doe][12345]
1 Credit Hour = $120.25
CRN CREDIT HOURS
5665 3 $ 360.75
5666 4 $ 481.0
Health and ID Fees $35.0

Total Payments $876.75

## Build & Run:

### Prerequisites:
- Java Development Kit (JDK 8 or higher)
- Works on Windows, macOS, Linux (terminal)

### Files:
- `feeGenerator.java` (main program)

### Compile & Run:
```bash
javac feeGenerator.java
java feeGenerator


### Notes & Limitations:

- Only supports two classes (hardcoded). Could be extended to more courses.

- Input format must be strictly CRN/creditHours (e.g., 5665/3). No validation for malformed input.

- Student info is not stored; program exits after one invoice.

### Possible Enhancements:

- Accept a variable number of courses (loop until user is done).

- Add input validation for CRNs and credit hours.

- Improve invoice formatting with alignment/spacing.

- Export the invoice to a file (e.g., .txt or .pdf).

## Skill Highlights  

**Skills:**  
- Practiced **Java Scanner I/O** for user input.  
- Used **string parsing (`split`) and type conversion** (`Integer.parseInt`).  
- Implemented **constants and arithmetic** for fee calculation.  
- Produced a **formatted invoice output** with course and payment details.  

**Tech:** Java, JDK, CLI I/O, String parsing, arithmetic operations.  
