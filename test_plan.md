# Test Plan for Dire Dawa University Landing Page

## 1. Introduction
### 1.1 Purpose
The purpose of this test plan is to define the strategy, scope, resources, and schedule for testing the landing page of the Dire Dawa University (DDU) website. This plan identifies the items to be tested, the features to be verified, the testing tasks to be performed, and the personnel responsible for each task.

### 1.2 Scope
**In Scope:**
- **Landing Page (Home Page)**: Validation of UI elements, navigation, and basic functionality.
- **Functional Testing**: Verifying links, search functionality, and page load.
- **UI/UX Testing**: Verifying the presence and visibility of key elements (Logo, Menus, Footer).

**Out of Scope:**
- **Internal Portals**: Student Information System (SIS), Staff Portal, etc.
- **Backend Database**: Direct database verification.
- **Performance Testing**: Load and stress testing (unless specified later).
- **Security Testing**: Vulnerability scanning.

### 1.3 Objectives
- ensure the landing page loads correctly.
- Verify that all navigation links are functional.
- Validate that the search functionality works as expected.
- Ensure the page matches the visual design requirements (Title, Logo).

## 2. Test Strategy
### 2.1 Testing Type
- **Automated Testing**: Primary focus using Selenium WebDriver for regression and repetitive UI checks.
- **Manual Testing**: For visual inspection and exploratory testing of user experience.

### 2.2 Tools
- **Automation Tool**: Selenium WebDriver (Java)
- **Programming Language**: Java
- **IDE**: IntelliJ IDEA / VS Code
- **Browser**: Google Chrome (Primary), Firefox (Secondary)
- **Build Tool**: Maven

### 2.3 Test Deliverables
- Test Plan (This document)
- Test Scripts (Java Selenium code)
- Test Logs / Execution Reports
- Bug Reports (if defects are found)

## 3. Test Environment
### 3.1 Hardware
- Local Development Machine (Processor: i5/i7, RAM: 8GB+)

### 3.2 Software
- **OS**: Windows / Linux / macOS
- **Browser**: Google Chrome (Latest Version)
- **Dependencies**: Java JDK 17+, Maven 3.x, Selenium 4.27.0

## 4. Test Scenarios and Cases
The following high-level scenarios will be covered:

| Test Case ID | Test Scenario | Description | Expected Result |
| :--- | :--- | :--- | :--- |
| **TC_001** | Verify Page Title | Open the landing page and check the `test.pages.HomePage.getTitle()` | Title should contain "Dire Dawa University" |
| **TC_002** | Verify Home Link | Check if the 'Home' link/button is displayed | Home link is visible and clickable |
| **TC_003** | Verify Search Functionality | Enter a keyword in the search box and submit | Search results page should appear |
| **TC_004** | Verify Main Menu Navigation | Click on each main menu item (e.g., Academics, Research) | User should be navigated to the respective page |
| **TC_005** | Verify Footer Existence | Scroll to bottom and check for footer elements (Address, Copyright) | Footer information matches DDU details |
| **TC_006** | Verify Logo Visibility | Check if the university logo is present | Logo is displayed clearly |

## 5. Execution Plan
1.  **Setup**: Configure local environment and download dependencies via Maven.
2.  **Implementation**: Write Page Object classes for the landing page and Test classes.
3.  **Execution**: Run the tests using the `main` method or a Test Runner (e.g., TestNG/JUnit).
4.  **Reporting**: Analyze console output for Pass/Fail status.

## 6. Risks and Dependencies
- **Network Stability**: Tests depend on the live website (`www.ddu.edu.et`), so network issues may cause flakiness.
- **Website Changes**: If the university updates the UI, locators (IDs, XPaths) may break and need updating.
- **Browser Compatibility**: Issues might strictly appear on specific browser versions.

## 7. Approval
- **Prepared By**: User / QA Engineer
- **Date**: 2025-12-31
