package com.example.cureme.presentation.bottom_navigation.navigation

import com.example.cureme.presentation.root_navigation.Route

class Navigator(val state: NavigationState) {
    fun navigate(route: Route) {
        if (route in state.backStacks.keys) {
            state.topLevelRoute = route
        } else {
            state.backStacks[state.topLevelRoute]?.add(route)
        }
    }

    fun goBack() {
        val currentStack = state.backStacks[state.topLevelRoute] ?: error("Back stack for ${state.topLevelRoute} does not exist")
        val currentRoute = currentStack.last()

        if (currentRoute == state.topLevelRoute) {
            state.topLevelRoute = state.startRoute
        } else {
            currentStack.removeLastOrNull()
        }
    }
}