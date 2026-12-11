package com.example.bottombar.screens

/*

                         backStack
this is when As the user navigates forward to new content, it is pushed on top of the stack. When they go back from that content,
it is popped off the stack and the previous content is displayed.

the back stack does not actually contain content. Instead, it contains references to content, known as keys(NavKey). Keys can be any type
but are usually simple, serializable data classes.
This means the last destination added is the first destination removed.


This represent the destination of the screens

@Serializable
data object Home : NavKey
It means that whenever we use Home, we are referring to the Home screen's navigation key.

@Serializable
data object Members : NavKey

@Serializable
data object Finance : NavKey

TODO: @Serializable it convert these navigation keys into a form that can be saved and restored.
we use data object to represent when the destination does not need data
we use data class for the destination that carries information



todo  val backStack = rememberNavBackStack(Home) this creates and remember BackStack  and the start of the backStack is at home destination
todo entryProvider it helps to know  which screen UI belongs to each navigation key. like Home key it's screen is Home()


*/