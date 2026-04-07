EVPrime Frontend
Test Analysis

HOME PAGE 
Burger menu 
User clicks on the burger menu and icons appear: Home, Events, Contact and Login.
User clicks on the arrow button – the burger menu closes and the icons are hidden.
User clicks on the Home button – the user is returned to the home page (EVPrime).
User clicks on the Events button – all events are displayed.
User clicks on an event card – the details of the event are shown: title, date, location, image and description.
User clicks on the Back to events button – the user returns to the events page.
User clicks on the Contact button – a window opens with the following fields: Name and surname, Email, Message, Send button

Contact
If the user clicks Send without entering any data, an error message appears: “Please fill out this field” for the Name and surname field.
If the user enters Name and surname,  Email field is empty, the same error message appears: “Please fill out this field”.
If the user enters Email, Name and surname field is empty, the same error message appears: “Please fill out this field”.
The Message field is also required. If it is empty, the error message “Please fill out this field” appears.

If the user fills in all fields (Name and surname, Email and Message) and clicks the Send button, the application shows the following error message:
“Unexpected Application Error!
405 Method Not Allowed”
“Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route.”
Instead of successfully sending the message, the system shows this error.

Login
On the login page there are the following fields and buttons: Email field, Password field, Go button and Create user button
The Create user button changes depending on whether the user wants to log in or create a new account.
If the user clicks the Go button while the fields are empty, an error message appears: “Authentication failed.”

Create new user
If the user enters an email, but the password field is empty, the following error message appears: “Invalid password. Must be at least 6 characters long. User signup failed due to validation errors.”
If the email field is empty, but the user enters a password, the following error message appears: “Invalid email. User signup failed due to validation errors.”
If the user tries to create a new account using an email that already exists, the system shows the following message: “Email exists already. User signup failed due to validation errors.”

Login with non-existing user
If the user tries to log in with an email and password that were not previously registered, the system shows the error message: “Authentication failed.”

Successful login
After the user creates an account and logs in successfully, a blue plus button appears on the page.
When the user hovers the mouse over the button, an option appears to create a new event.

If the user is not logged in, the user should not be able to create, edit or delete events.

Create Event
When the user clicks the Create Event button, a form opens with the following fields: Event Title, Event Image (URL – https://...), Event Date (dd.MM.YYYY),Event Location, Event Description

If the user tries to create an event while the fields are empty, the application shows the following error message: “Unexpected Application Error! 500”
“Hey developer 👋
You can provide a way better UX than this when your app throws errors by providing your own ErrorBoundary or errorElement prop on your route.”

Event actions
After an event is created, the event appears as a card on the Events page.
When the user clicks on the event image, additional options appear: Delete event, Edit event and Back to events

Delete event
If the user clicks Delete, a confirmation window appears with options Delete or No.
If the user clicks Delete, the event is removed from the events list.
If the user clicks No, the window closes and the event remains.

Edit event
If the user is logged in and clicks on an event, the Edit event option appears.
When the user clicks Edit event, the system opens the same page as Create Event, but with an Update Event button.
After the user clicks Update Event, the system returns to the event card and the changes are visible.

Events page
If there are no events created, the events page should show an empty state or no event cards.

Logout
If the user is logged in, a Logout button is visible on the page.
When the user clicks the Logout button, the user is logged out of the application.
After logging out:
the Create Event (plus) button is no longer visible
the user can only view events without editing or deleting



