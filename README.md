# Overview
todoApp is built with  Kotlin and Jetpack Compose. 
    Create tasks, adding, marking as completed, and remove.

# Screenshots
<p>
    <img src="./screenshots/default.png"/>
    <img src="./screenshots/asrequirements.png"/>
</p>

# Concepts
# 1 Data class
kotlin: data class todoItem

# 2 State 
Line 46: input (text area receiving input from user)
Line 47: items (list display on the screen)

# 3 State hoisting
The screen can own 2 state: input and items. 
The UI Row Input receive data plus callbacks and changes
