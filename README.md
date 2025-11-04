# TimeSync

***TimeSync*** is an application to help you manage your time. Whether you need a timer to keep you 
*motivated* during a study session, or want a structured workout routine with breaks interspersed 
throughout the activities, ***TimeSync*** is the app for you! With fully customizable timers that flow seamlessly from one to the next, ***TimeSync*** puts you in control of your schedule. Adjust timer lengths and names to fit your needs and keep yourself *on track!* 

## User Stories

As a user, I want to be able to add a timer to my session and specify the timer's length and name.

As a user, I want to be able to view a list of the timers in my session.

As a user, I want to be able to clear all of the timers in my session at once.

As a user, I want to be able to view the total length of my session.

As a user, I want to be able to select a timer in my session and edit its length and name, or delete it.

As a user, when I select the quit option from the application menu, I want to have the option to save my session or not.

As a user, when I start the application, I want to have the option to either load my saved session or create a new one.

## Instructions for End User

- You can add a Timer to the Session by clicking the *New Timer* button, filling out the new desired *Name* and *Time,* and then clicking on the *Add timer to session* button.

- You can generate the first required action related to the user story "adding multiple Timers to Session" by clicking on the *Clear All Timers* button in the main menu.

- You can generate the second required action related to the user story "adding multiple Timers to Session" by selecting a Timer in the list, clicking the *Edit Timer* button, filling out the new desired *Name* and *Time,* and then clicking on the *Apply Changes* button.

- You can locate my visual component by running the app. The splash screen that displays before the menu loads is my visual component.

- You can save the state of my application by exiting the app, and clicking the *Yes* button when prompted with the question *Would you like to save your Session?*

- You can reload the state of my application by clicking the *Yes* button when prompted with the question *Would you like to load your saved Session?* upon running the app.

## Phase 4 : Task 2

Mon Mar 24 17:51:39 PDT 2025

Timer (One) added to session.

Mon Mar 24 17:51:46 PDT 2025

Timer (Two) added to session.

Mon Mar 24 17:51:48 PDT 2025

Timer (One) removed from session.

Mon Mar 24 17:51:56 PDT 2025

Timer (Two) name set to Three

Mon Mar 24 17:51:56 PDT 2025

Timer (Three) length set to 10 seconds.

Mon Mar 24 17:51:58 PDT 2025

All timers cleared from session.

Mon Mar 24 17:52:05 PDT 2025

Timer (New Timer) added to session.

Mon Mar 24 17:52:11 PDT 2025

Timer (Next Timer) added to session.

## Phase 4 : Task 3

If I had more time to work on the project, I would change the structure of my GUI. As is, my GUI classes are quite separate, because for each action, I created an entirely separate frame that would pop up and then close when the action was complete. This is reflected in my UML diagram because my GUI classes aren't very related to each other. Instead, I would have designed it to be more similar to the AlarmSystem app we looked at in class, where each section of the GUI is its own class, but the main GUI frame has associations to all of the other elements of the GUI. In that way, the design would more properly reflect what the app actually is; a main frame that contains and "owns" all of the different components.