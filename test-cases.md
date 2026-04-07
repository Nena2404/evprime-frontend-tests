EVPrime FRONTEND test cases:

Home page 

Test case 1: burger menu button
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button
Expected result: all icons appear: Home, Events, Contact and Login.

Test case 2: arrow button click
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks on the arrow button 
Expected result: the burger menu closes and the icons are hidden.

Test case 3: Home button click
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks on the home icon
Expected result: user is on the home page http://localhost:3000/

Test case 4: Events button click 
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks on the events icon
Expected result: all events are displayed.

Test case 5: event card click 
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks on the events icon
- user clicks on the event card
Expected result: the details of the event are shown: title, date, location, image and description.

Test case 6: Back to events button
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks on the event icon
- user clicks on the event card
- user clicks on the back to events button
Expected result: the user returns to the events page.

Test case 7: Contact button
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks on the contact icon
Expected result: a window opens with the following fields: Name and surname, Email, Message, Send button

Test case 8: successful logout
Precondition: user is on the home page http://localhost:3000/and is logged in
- user clicks on burger menu button
- user clicks on logout button
Expected result: Login button is visible and Add Event button is not visible


Contact form

Test case 1: send message all fields value
Precondition: user is on the http://localhost:3000/contact page
- user enters value in the name and surname field
- user enters value in the email field
- user enters message value in the message field
- user clicks Send button
Expected result: Unexpected Application Error! 405 Method Not Allowed
💿 Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route.

Test case 2: all fields empty
Precondition: user is on the http://localhost:3000/contact page
- user leaves the name and surname field empty
- user leaves empty the email field
- user leaves empty message field
- user clicks Send button
Expected result: error message appears: Please fill out this field.

Test case 3: empty name and surname field
Precondition: user is on the http://localhost:3000/contact page
- user leaves empty name and surname field
- user enters value in the email field
- user enters message value in the message field
- user clicks Send button
Expected result: error message appears: Please fill out this field.

Test case 4: empty mail field
Precondition: user is on the http://localhost:3000/contact page
- user enters value in the name and surname field
- user leaves empty the email field
- user enters message in the message field
- user clicks Send button
Expected result: error message appears: Please fill out this field.

Test case 5: empty message field
Precondition: user is on the http://localhost:3000/contact page
- user enters value in the name and surname field
- user enters value in the email field
- user leaves the message field empty
- user clicks Send button
Expected result: error message appears: Please fill out this field.

Test case 6: invalid email without @
Precondition: user is on the http://localhost:3000/contact page
- user enters value in the name and surname field
- user enters invalid email value in the mail field
- user enters message value in the message field
- user clicks Send button
Expected result: Please include an '@' in the email address. 'mail.com' is missing an '@'.

Test case 7: invalid email missing username
Precondition: user is on the http://localhost:3000/contact page
- user enters value in the name and surname field
- user enters invalid email value in the mail field
- user enters message value in the message field
- user clicks Send button
Expected result: Please enter a part followed by '@'.'@gmail.com' is incomplete.

Note: Contact form is accessible for both logged in and not logged in users.


Login / Create user

Test case 1: successful login
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user enters email value in email field
- user enters password in password field
- user clicks go button
Expected result: user is logged in

Test case 2: successful create new user 
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user enters email value in email field
- user enters password in password field
- user clicks create user button
Expected result: new user is created

Test case 3: unsuccessful creating new user 
Precondition: user is already created
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user enters email value in email field
- user enters password in password field
- user clicks create user button
Expected result:  Email exists already. User signup failed due to validation errors.

Test case 4: unsuccessful login no password value
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user enters email value in email field
- user leaves password field empty
- user clicks go button
Expected result: Invalid email or password entered. Invalid credentials.

Test case 5: unsuccessful login no email value
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user leaves email field empty
- user enters password in password field
- user clicks go button
Expected result: Authentication failed.

Test case 6 : unsuccessful sign up (email already exists)
Precondition: user is already created
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user enters email value in email field
- user leaves password field empty
- user clicks create user button
Expected result: Email exists already. Invalid password. Must be at least 6 characters long. User signup failed due to validation errors.

Test case 7: empty fields create user
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user is on the create user window
- user leaves email field empty
- user leaves password field empty
- user clicks create user button
Expected result: Invalid email. Invalid password. Must be at least 6 characters long. User signup failed due to validation errors.

Test case 8: empty fields login
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user is on the login window
- user leaves email field empty
- user leaves password field empty
- user clicks go button
Expected result: Authentication failed. 

Test case 9: wrong password
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user is on the login window
- user enters email in email field
- user enters wrong password in password field
- user clicks go button
Expected result: Invalid email or password entered. Invalid credentials.

Test 10: non existing email login
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user is on the login window
- user enters non existing email in email field
- user enters password in password field
- user clicks go button
Expected result: Authentication failed.

Test case 11: invalid email (without @)
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user is on the login window
- user enters email without @ in email field
- user enters password in password field
- user clicks go button
Expected result: Authentication fails

Test case 12: short password
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user is on the login window
- user enters valid email in email field
- user enters short password in password field
- user clicks go button
Expected result: Invalid password. Must be at least 6 characters long. User signup failed due to validation errors.

Test case 13: empty password field 
Precondition: user is on the home page http://localhost:3000/
- user clicks on the burger menu button and the burger menu is open
- user clicks login button
- user is on the login window
- user enters valid email in email field
- user leaves empty password field
- user clicks go button
Expected result: Invalid password. Must be at least 6 characters long. User signup failed due to validation errors.


Create event

Test case 1: successful create event
Precondition: user is logged in
- user is on the http://localhost:3000/events page
- user clicks create event button
- user is on the http://localhost:3000/events/new page
- user enters event title, event image, event date, event location and event description value
- user clicks create event button
Expected result: user is redirected to the http://localhost:3000/events page

Test case 2: unsuccessful create event no event title value
Precondition: user is logged in
- user is on the http://localhost:3000/events page
- user clicks create event button
- user is on the http://localhost:3000/events/new page
- user leaves event title field empty
- user enters event image, event date, event location and event description value
- user clicks create event button
Expected result: Error message appears: Unexpected Application Error! 500
💿 Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route.

Test case 3: unsuccessful create event no event image value
Precondition: user is logged in
- user is on the http://localhost:3000/events page
- user clicks create event button
- user is on the http://localhost:3000/events/new page
- user leaves event image field empty
- user enters event title, event date, event location and event description value
- user clicks create event button
Expected result: Unexpected Application Error! 500
💿 Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route.

Test case 4: unsuccessful create event no event date value
Precondition: user is logged in
- user is on the http://localhost:3000/events page
- user clicks create event button
- user is on the http://localhost:3000/events/new page
- user leaves event date field empty
- user enters event title, event image, event location and event description value
- user clicks create event button
Expected result: Unexpected Application Error! 500
💿 Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route. 

Test case 5: unsuccessful create event no event location value
Precondition: user is logged in
- user is on the http://localhost:3000/events page
- user clicks create event button
- user is on the http://localhost:3000/events/new page
- user leaves event location field empty
- user enters event title, event image, event date and event description value
- user clicks create event button
Expected result: Unexpected Application Error! 500
💿 Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route.

Test case 6: unsuccessful create event no event description value
Precondition: user is logged in
- user is on the http://localhost:3000/events page
- user clicks create event button
- user is on the http://localhost:3000/events/new page
- user leaves event description field empty
- user enters event title, event image, event date and event location value
- user clicks create event button
Expected result: Unexpected Application Error! 500
💿 Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route.

Test case 7: unsuccessful create event invalid URL image
Precondition: user is logged in
- user is on the http://localhost:3000/events page
- user clicks create event button
- user is on the http://localhost:3000/events/new page
- user enters invalid URL in event image field
- user enters event title, event date, event location and event description value
- user clicks create event button
Expected result: Unexpected Application Error! 500
💿 Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route.

Test case 8: edit event
Precondition: user is logged in
- user opens event details page
- user clicks edit button
- user changes event title
- user clicks update event button
Expected result: event is updated with new title

Note: the new title is appended to the old one (BUG)

Test case 9: delete event
Precondition: user is logged in
- user opens event details page
- user clicks delete button
- user confirms delete
Expected result: event is removed from events list

Test case 10: cancel delete event
Precondition: user is logged in
- user opens event details page
- user clicks delete button
- user clicks cancel
Expected result: event is not deleted


Event page

Test case 1: event page displayed
Precondition: user is on the http://localhost:3000/events page
- user is not logged in
- user clicks on event card
- user is redirected to http://localhost:3000/events/f1c27a0a-0b7a-460d-a2fb-4084dc6ecd74 page
- user clicks back to events button 
Expected result: user is redirected to http://localhost:3000/events page

Test case 2: edit event 
Precondition: user is on the http://localhost:3000/events page
- user is logged in
- user clicks on event card
- user is redirected to http://localhost:3000/events/f1c27a0a-0b7a-460d-a2fb-4084dc6ecd74 page
- user clicks on edit event button
- user is redirected to http://localhost:3000/events/f1c27a0a-0b7a-460d-a2fb-4084dc6ecd74/edit page
- user clicks update event button
Expected result: user is redirected to http://localhost:3000/events/f1c27a0a-0b7a-460d-a2fb-4084dc6ecd74 page and changes are displayed

Test case 3: successful delete event
Precondition: user is on the http://localhost:3000/events page
- user is logged in
- user clicks on event card
- user is redirected to http://localhost:3000/events/f1c27a0a-0b7a-460d-a2fb-4084dc6ecd74 page
- user clicks on delete event button
- a window is displayed with delete button and no button
- user clicks delete button
- user is redirected to http://localhost:3000/events page
Expected result: the event is no longer visible

Test case 4: unsuccessful delete event
Precondition: user is on the http://localhost:3000/events page
- user is logged in
- user clicks on event card
- user is redirected to http://localhost:3000/events/273e3968-ba78-46f1-810a-ae290dec21bb page
- user clicks on delete event button
- a window is displayed with delete button and no button
- user clicks no button
Expected result: user is on http://localhost:3000/events/273e3968-ba78-46f1-810a-ae290dec21bb page and the event is still visible

Test case 5: not logged user 
Precondition: user is on the http://localhost:3000/events page
- user is not logged in
- user clicks on event card
Expected result:
- Edit button is not visible
- Delete button is not visible


Logout

Test case 1: successful log out
Precondition: user must be logged in
- user clicks logout button in the burger menu 
- user is logged out successfully
Expected result: user no longer sees the plus button for creating events

Test case 2: login button not visible when user is logged in
Precondition: user is logged in
- user clicks on the burger menu button and the burger menu is open
Expected result: login button is not visible and logout button is displayed

