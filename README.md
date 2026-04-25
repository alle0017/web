# ISSUE MANAGER

write here issue you encounter while working, so that they are tracked and can
be fixed

##OPEN

### issue: tokenService.validateRequest() not working
- **assignee**: Andrea
- **date**: 23/05
- **description**: When autenticating in login, if right credentials are inserted sometimes AuthFilter autenticates correctly and sometimes not
- **steps to reproduce**: Open the application, insert right credentials, Login page is again displayed because validateRequest() returns false in AuthFilter (switch case in getIDStringFormUID() goes to default case, token is 2008f70c18a-48a9-4b60-a070-2b6fa8f5885e).
- **severity**: bug