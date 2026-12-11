package com.example.bottombar.screens

/*
back stack is like a container that hold the  the screens like the login, home, profile, settings screens that the
the user has visited


When the user opens the app, the NavController pushes the first destination to the top of the back stack.
when calling NavController.navigate() it pushes the given destination to the top of the stack.


                                        popBackStack()
when click back in android mobile app normally the app return to the previous screen this is called back navigation
navController.popBackStack() this removes the current screen from the back stack and return to the previous
destination when one exists


                                        popUpTo()
after successfully login we don't want the user to return to the login screen but we instead the starting point should be
in the home screen and not login screen
to archive this we use popUpTo

navController.navigate("home"){
    popUpTo("login"){
    inclusive = true
    }
}
this first navigate to home screen and then it remove (login screen) destination from the back stack

the inclusive = true also removes the login itself






    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    currentBackStackEntryAsState() - this help the app to know which screen is currently opened
    example when the user click on the dashboard the current destination will be on the dashboard
    and the currentBackStackEntryAsState() will observe that state
    It watches the navigation controller and tells Compose when the current screen changes.
















*/