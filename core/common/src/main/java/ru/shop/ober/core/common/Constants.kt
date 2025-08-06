package ru.shop.ober.core.common

object Constants {
    const val BASE_URL = "https://api.ober.ru/"
    const val DATABASE_NAME = "ober_database"
    const val PREFERENCES_NAME = "ober_preferences"
    
    // Navigation
    const val HOME_GRAPH = "home_graph"
    const val CATALOG_GRAPH = "catalog_graph"
    const val FAVORITES_GRAPH = "favorites_graph"
    const val CART_GRAPH = "cart_graph"
    const val AUTH_GRAPH = "auth_graph"
    
    // Timeouts
    const val NETWORK_TIMEOUT = 30L
    const val CONNECT_TIMEOUT = 10L
} 