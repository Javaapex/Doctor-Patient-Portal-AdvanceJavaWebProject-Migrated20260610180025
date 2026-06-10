**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminLoginServlet` | `doPost` method | Successful login for admin user |
| `AdminLoginServlet` | `doPost` method | Failed login for non-admin user |
| `AdminLogoutServlet` | `doGet` method | Successful logout |
| `Appointment` | Constructor | No errors |
| `Appointment` | Setter/Getter methods | Correct values |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Login API | Successful login for admin user | 200 OK with admin session |
| Login API | Failed login for non-admin user | 401 Unauthorized |
| Logout API | Successful logout | 302 Redirect to login page |

#### Regression Suite

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Login/Logout cycle | Successful login and logout | No errors |
| Appointment creation | Successful appointment creation | Correct values stored |
| Appointment retrieval | Successful appointment retrieval | Correct values retrieved |

### Manual Test Cases

#### Top User Flows

| Test Case | Description | Steps | Expected Result |
| --- | --- | --- | --- |
| Admin Login | Successful login for admin user | 1. Navigate to login page <br> 2. Enter admin credentials <br> 3. Click login button | Successful login and admin dashboard |
| Admin Logout | Successful logout | 1. Navigate to admin dashboard <br> 2. Click logout button | Successful logout and login page |
| Appointment Creation | Successful appointment creation | 1. Navigate to appointment page <br> 2. Enter appointment details <br> 3. Click create button | Successful appointment creation and confirmation message |
| Appointment Retrieval | Successful appointment retrieval | 1. Navigate to appointment page <br> 2. Select appointment to retrieve <br> 3. Click retrieve button | Successful appointment retrieval and details displayed |

### Version-Migration Focus

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Dependency version changes | Successful build and deployment | No errors |
| Runtime version changes | Successful execution | No errors |
| Database schema changes | Successful data retrieval and storage | No errors |
| Security vulnerabilities | No security breaches | No errors |