# Employee Leave Management System

A Java-based command-line application for managing employee leave in a company. This system supports hiring employees, creating teams, applying for various types of leave, and includes undo/redo functionality.

## Features

- **Employee Management**: Hire employees with specified annual leave entitlements
- **Team Management**: Create teams with designated heads and add members
- **Leave Management**: Apply for different types of leave (Annual Leave, Block Leave, Sick Leave)
- **Acting Head Assignment**: Automatically handle team head absences by assigning acting heads
- **Undo/Redo**: Full undo/redo support for most operations
- **Date Management**: Track and advance system date

## Project Structure

```
src/
├── Main.java                           # Application entry point
├── Company.java                        # Singleton class managing employees and teams
├── Employee.java                       # Employee model with leave tracking
├── Team.java                           # Team model with acting head support
├── Leave.java                          # Leave record model
├── Day.java                            # Date utility class
├── SystemDate.java                     # Singleton for system date
├── Command.java                        # Command interface
├── RecordedCommand.java                # Abstract class for undoable commands
├── Validator.java                      # Input validation utilities
│
├── Commands/
│   ├── CmdHire.java                    # Hire employee command
│   ├── CmdListEmployees.java           # List all employees
│   ├── CmdsetupTeam.java               # Create a new team
│   ├── CmdAddTeamMember.java           # Add member to team
│   ├── CmdListTeams.java               # List all teams
│   ├── CmdListTeamMembers.java         # List team members
│   ├── CmdListAllRoles.java            # List employee roles
│   ├── CmdApplyLeave.java              # Apply for leave
│   ├── CmdListLeaves.java              # List leave records
│   └── CmdStartNewDay.java             # Advance system date
│
├── Exceptions/
│   ├── CompanyException.java           # Base exception class
│   ├── EmployeeNotFoundException.java
│   ├── EmployeeAlreadyExistsException.java
│   ├── EmployeeAlreadyJoinedTheTeamException.java
│   ├── TeamNotFoundException.java
│   ├── TeamAlreadyExistsException.java
│   ├── InvalidAnnualLeaveException.java
│   ├── ExInsufficientArguments.java
│   └── UnknownCommandException.java
│
└── Test Data/
    ├── data1.txt                       # Basic test scenario
    ├── data2.txt                       # Undo/Redo test scenario
    ├── data3.txt                       # Error handling test
    └── data4.txt                       # Comprehensive test
```

## Commands

All commands are read from a text file with pipe (`|`) delimited arguments.

### System Commands

| Command | Format | Description |
|---------|--------|-------------|
| startNewDay | `startNewDay\|DD-MMM-YYYY` | Set or advance the system date |
| undo | `undo` | Undo the last undoable operation |
| redo | `redo` | Redo the last undone operation |

### Employee Commands

| Command | Format | Description |
|---------|--------|-------------|
| hire | `hire\|name\|annualLeaves` | Hire a new employee (annual leaves: 0-300) |
| listEmployees | `listEmployees` | List all employees |
| listAllRoles | `listAllRoles\|employeeName` | List all team roles for an employee |

### Team Commands

| Command | Format | Description |
|---------|--------|-------------|
| setupTeam | `setupTeam\|teamName\|headName` | Create a team with specified head |
| addTeamMember | `addTeamMember\|teamName\|memberName` | Add an employee to a team |
| listTeams | `listTeams` | List all teams |
| listTeamMembers | `listTeamMembers` | List members of all teams |

### Leave Commands

| Command | Format | Description |
|---------|--------|-------------|
| applyLeave | `applyLeave\|employeeName\|leaveType\|startDate\|endDate[|teamName\|actingHead]...` | Apply for leave |
| listLeaves | `listLeaves` | List all leave records |
| listLeaves | `listLeaves\|employeeName` | List leave records for specific employee |

### Leave Types

- **AL** (Annual Leave): For leaves less than 7 days
- **BL** (Block Leave): For leaves of 7 days or more (counts against annual leave)
- **SL** (Sick Leave): Up to 135 days per year

## How to Run

### Compile

```bash
cd src
javac Main.java
```

### Run

```bash
java Main
```

When prompted, enter the path to a command file (e.g., `data1.txt`).

### Example Session

```
Please input the file pathname: data1.txt

> startNewDay|01-Jan-2025

> hire|Bob|30
Done.

> hire|John|30
Done.

> setupTeam|Production Team|Bob
Done.

> listTeams
Team Name                     Leader    Setup Date   
Production Team               Bob       1-Jan-2025   
```

## Business Rules

1. **Annual Leave Entitlement**: Employees can have 0-300 days of annual leave
2. **Block Leave Requirement**: Employees must take at least one block leave (7+ days) per year
3. **Non-Block Leave Limit**: If block leave hasn't been taken, employees can only use annual leave up to (balance - 7) days
4. **Leave Overlap**: Leave periods cannot overlap with existing leaves
5. **Acting Head**: When a team head takes leave, an acting head must be assigned from team members
6. **Sick Leave Limit**: Maximum 135 sick leave days per year

## Design Patterns Used

- **Singleton Pattern**: `Company` and `SystemDate` classes
- **Command Pattern**: All operations are encapsulated as command objects
- **Undo/Redo Pattern**: `RecordedCommand` abstract class manages command history

## Test Data Files

The project includes several test data files:

- `data1.txt` - Basic operations and leave applications
- `data2.txt` - Tests undo/redo functionality
- `data3.txt` - Tests error handling and edge cases
- `data4.txt` - Comprehensive test covering all features

## Date Format

All dates use the format: `DD-MMM-YYYY` (e.g., `01-Jan-2025`, `15-Mar-2025`)

## Error Handling

The system provides informative error messages for:
- Employee not found
- Employee already exists
- Team not found
- Team already exists
- Employee already in team
- Invalid annual leave amount
- Insufficient arguments
- Leave overlap
- Insufficient leave balance

## Contributing

Feel free to fork this project and submit pull requests for improvements.

This project is for educational purposes.
