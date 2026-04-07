EVPrime FRONTEND 
Acceptance criteria

HOME PAGE

Acc. criteria 1: Burger menu
GIVEN user is on the home page http://localhost:3000/
WHEN user clicks on the burger menu button
THEN all icons appear: Home, Events, Contact and Login

Acc. criteria 2: Arrow button
GIVEN user is on the home page and the burger menu is open
WHEN user clicks on the arrow button
THEN the burger menu closes and the icons are hidden

Acc. criteria 3: Home button
GIVEN user is on the home page and the burger menu is open
WHEN user clicks on the home icon
THEN user stays on the home page

Acc. criteria 4: Events button
GIVEN user is on the home page and the burger menu is open
WHEN user clicks on the events icon
THEN all events are displayed

Acc. criteria 5: Event card
GIVEN user is on the events page
WHEN user clicks on the event card
THEN event details are displayed

Acc. criteria 6: Back to events
GIVEN user is on event details page
WHEN user clicks on the back to events button
THEN user is redirected to events page

Acc. criteria 7: Contact button
GIVEN user is on the home page and the burger menu is open
WHEN user clicks on the contact icon
THEN contact form is displayed

Acc. criteria 8: Logout
GIVEN user is logged in
WHEN user clicks logout button
THEN login button is visible and Add Event button is not visible

CONTACT FORM

Acc. criteria 1: Send message
GIVEN user is on contact page
WHEN user enters values in all fields and clicks Send
Then Unexpected Application Error! 405 Method Not Allowed is displayed

Acc. criteria 2: Empty fields
GIVEN user is on contact page
WHEN user clicks Send without entering data
THEN error message appears

Acc. criteria 3: Empty name
GIVEN user is on contact page
WHEN user leaves name field empty and clicks Send
THEN error message appears

Acc. criteria 4: Empty email
GIVEN user is on contact page
WHEN user leaves email field empty and clicks Send
THEN error message appears

Acc. criteria 5: Empty message
GIVEN user is on contact page
WHEN user leaves message field empty and clicks Send
THEN error message appears

Acc. criteria 6: Invalid email (no @)
GIVEN user is on contact page
WHEN user enters invalid email without @
THEN validation message is displayed

Acc. criteria 7: Invalid email (@gmail.com)
GIVEN user is on contact page
WHEN user enters invalid email missing username
THEN validation message is displayed


LOGIN / CREATE USER

Acc. criteria 1: Successful login
GIVEN user is on login page
WHEN user enters valid email and password and clicks Go
THEN user is logged in

Acc. criteria 2: Create user
GIVEN user is on login page
WHEN user enters email and password and clicks create user
THEN new user is created

Acc. criteria 3: Existing email
GIVEN user already exists
WHEN user tries to create new user
THEN error message is displayed

Acc. criteria 4: Empty password login
GIVEN user is on login page
WHEN user leaves password empty
THEN authentication fails

Acc. criteria 5: Empty email login
GIVEN user is on login page
WHEN user leaves email empty
THEN authentication fails

Acc. criteria 6: Empty fields create user
GIVEN user is on create user page
WHEN user leaves all fields empty
THEN validation errors are displayed

Acc. criteria 7: Wrong password
GIVEN user is on login page
WHEN user enters wrong password
THEN authentication fails

Acc. criteria 8: Non existing email
GIVEN user is on login page
WHEN user enters non existing email
THEN authentication fails

Acc. criteria 9: Invalid email
GIVEN user is on login page
WHEN user enters email without @
THEN authentication fails

Acc. criteria 10: Short password
GIVEN user is on create user page
WHEN user enters short password
THEN validation error appears

Acc. criteria 11: Empty password
GIVEN user is on login page
WHEN user leaves password empty
THEN validation error appears

CREATE EVENT

Acc. criteria 1: Successful create
GIVEN user is logged in
WHEN user creates event with valid data
THEN user is redirected to events page

Acc. criteria 2: Missing event title
GIVEN user is logged in
WHEN user leaves event title field empty and submits the form
THEN Unexpected Application Error! 500 is displayed

Acc. criteria 3: Missing event image
GIVEN user is logged in
WHEN user leaves event image field empty and submits the form
THEN Unexpected Application Error! 500 is displayed

Acc. criteria 4: Missing event date
GIVEN user is logged in
WHEN user leaves event date field empty and submits the form
THEN Unexpected Application Error! 500 is displayed

Acc. criteria 5: Missing event locatio
GIVEN user is logged in
WHEN user leaves event location field empty and submits the form
THEN Unexpected Application Error! 500 is displayed

Acc. criteria 6: Missing event description
GIVEN user is logged in
WHEN user leaves event description field empty and submits the form
THEN Unexpected Application Error! 500 is displayed

Acc. criteria 7: Invalid image URL
GIVEN user is logged in
WHEN user enters invalid URL in event image field and submits the form
THEN Unexpected Application Error! 500 is displayed

Acc. criteria 8: Edit event
GIVEN user is logged in
WHEN user edits event title
THEN event is updated

Note: title is appended instead of replaced (BUG)

Acc. criteria 9: Delete event
GIVEN user is logged in
WHEN user deletes event
THEN event is removed

Acc. criteria 10: Cancel delete
GIVEN user is logged in
WHEN user cancels delete
THEN event is not deleted


EVENT PAGE

Acc. criteria 1: Event details
GIVEN user is not logged in
WHEN user opens event
THEN event details are displayed

Acc. criteria 2: Edit event
GIVEN user is logged in
WHEN user edits event
THEN changes are displayed

Acc. criteria 3: Delete event
GIVEN user is logged in
WHEN user deletes event
THEN event is removed

Acc. criteria 4: Cancel delete
GIVEN user is logged in
WHEN user cancels delete
THEN event remains

Acc. criteria 5: Not logged user
GIVEN user is not logged in
WHEN user opens event
THEN edit and delete buttons are not visible


LOGOUT

Acc. criteria 1: Logout
GIVEN user is logged in
WHEN user clicks logout
THEN login button is visible and Add Event button is not visible

Acc. criteria 2: Logged state
GIVEN user is logged in
WHEN user opens menu
THEN login button is hidden and logout button is visible

